package dev.aaronhowser.mods.excessive_utilities.block_entity

import com.mojang.authlib.GameProfile
import dev.aaronhowser.mods.aaron.block_entity.SyncingBlockEntity
import dev.aaronhowser.mods.aaron.container.ContainerContainer
import dev.aaronhowser.mods.aaron.container.ExtractOnlyInvWrapper
import dev.aaronhowser.mods.aaron.container.ImprovedSimpleContainer
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isBlock
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.loadEnergy
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.saveEnergy
import dev.aaronhowser.mods.aaron.misc.ItemCatcher
import dev.aaronhowser.mods.excessive_utilities.block.EnderQuarryBlock
import dev.aaronhowser.mods.excessive_utilities.block_entity.base.EnderQuarryUpgradeType
import dev.aaronhowser.mods.excessive_utilities.block_entity.base.MachineWithBuffer
import dev.aaronhowser.mods.excessive_utilities.config.ServerConfig
import dev.aaronhowser.mods.excessive_utilities.datagen.tag.ModBlockTagsProvider
import dev.aaronhowser.mods.excessive_utilities.registry.ModBlockEntityTypes
import dev.aaronhowser.mods.excessive_utilities.registry.ModBlocks
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.HolderLookup
import net.minecraft.core.registries.Registries
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.LongArrayTag
import net.minecraft.server.level.ServerLevel
import net.minecraft.tags.BlockTags
import net.minecraft.util.Mth
import net.minecraft.util.StringRepresentable
import net.minecraft.world.ContainerHelper
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.enchantment.Enchantments
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.FenceBlock
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.storage.loot.LootParams
import net.minecraft.world.level.storage.loot.parameters.LootContextParams
import net.neoforged.neoforge.capabilities.Capabilities
import net.neoforged.neoforge.common.util.FakePlayer
import net.neoforged.neoforge.common.util.FakePlayerFactory
import net.neoforged.neoforge.energy.EnergyStorage
import net.neoforged.neoforge.energy.IEnergyStorage
import net.neoforged.neoforge.items.IItemHandler
import java.lang.ref.WeakReference
import java.util.*

//TODO:
// Block States for inactive, active, and finished
// Make sure it works while the markers are unloaded, and make it load the chunk the target is in
class EnderQuarryBlockEntity(
	pos: BlockPos,
	state: BlockState
) : SyncingBlockEntity(ModBlockEntityTypes.ENDER_QUARRY.get(), pos, state), ContainerContainer, MachineWithBuffer {

	override val syncImmediately: Boolean = true

	private val energyStorage: EnergyStorage = object : EnergyStorage(1_000_000) {
		override fun receiveEnergy(toReceive: Int, simulate: Boolean): Int {
			val received = super.receiveEnergy(toReceive, simulate)
			if (!simulate && received > 0) setChanged()
			return received
		}

		override fun extractEnergy(toExtract: Int, simulate: Boolean): Int {
			val extracted = super.extractEnergy(toExtract, simulate)
			if (!simulate && extracted > 0) setChanged()
			return extracted
		}
	}
	private val bufferContainer: ImprovedSimpleContainer = ImprovedSimpleContainer(this, 27)
	private val bufferItemHandler: ExtractOnlyInvWrapper = ExtractOnlyInvWrapper(bufferContainer)

	fun getStoredEnergy(): Int = energyStorage.energyStored
	fun getMaxEnergy(): Int = energyStorage.maxEnergyStored
	fun getBufferedItemCount(): Int = bufferContainer.items.sumOf { it.count }
	fun isOutputStalled(): Boolean = !bufferContainer.isEmpty

	var lastStatusReason: StatusReason = StatusReason.NO_BOUNDARY
		private set

	fun getStatusSummary(): String = when (lastStatusReason) {
		StatusReason.ACTIVE -> "Active"
		StatusReason.STALLED_OUTPUT -> "Stalled (Output Full)"
		StatusReason.FINISHED -> "Finished"
		StatusReason.REDSTONE_PAUSED -> "Paused (Redstone Signal)"
		StatusReason.LOW_ENERGY -> "Idle (Not Enough Energy)"
		StatusReason.NO_BOUNDARY -> "Idle (No Boundary Set)"
	}

	enum class StatusReason(val id: String) {
		ACTIVE("active"),
		STALLED_OUTPUT("stalled_output"),
		FINISHED("finished"),
		REDSTONE_PAUSED("redstone_paused"),
		LOW_ENERGY("low_energy"),
		NO_BOUNDARY("no_boundary")
	}

	override fun getContainers(): List<ImprovedSimpleContainer> = listOf(bufferContainer)

	override fun clearContent() {
		super.clearContent()
		energyStorage.extractEnergy(energyStorage.energyStored, false)
	}

	private var fakePlayer: WeakReference<FakePlayer>? = null
	private var fakePlayerUuid = UUID.randomUUID()

	private val upgradePositions: MutableSet<BlockPos> = mutableSetOf()
	fun addUpgrade(upgradeBe: EnderQuarryUpgradeBlockEntity): Boolean {
		if (upgradeBe.blockPos in upgradePositions) return true

		val currentUpgrades = getUpgrades()
		val newUpgradeType = upgradeBe.upgradeType
		for (upgrade in currentUpgrades) {
			if (upgrade == newUpgradeType) return false
			if (upgrade in newUpgradeType.getIncompatibleUpgrades()) return false
		}

		upgradePositions.add(upgradeBe.blockPos)
		setChanged()
		return true
	}

	var boundaryType: BoundaryType? = null
		private set(value) {
			if (field == value) return

			field = value
			setChanged()
		}

	/**
	 * The exclusive minimum position of the mining area.
	 */
	var minBoundary: BlockPos? = null
		private set

	/**
	 * The exclusive maximum position of the mining area.
	 */
	var maxBoundary: BlockPos? = null
		private set

	/**
	 * The current target position that the Quarry is trying to mine.
	 * It will always stay less than the max boundary and more than the min boundary.
	 */
	var targetPos: BlockPos? = null
		private set(value) {
			if (field == value) return

			field = value
			setChanged()
		}

	fun getUpgrades(removeInvalid: Boolean = true): Set<EnderQuarryUpgradeType> {
		val level = level ?: return emptySet()
		if (upgradePositions.isEmpty()) return emptySet()
		val upgrades = mutableSetOf<EnderQuarryUpgradeType>()

		val iterator = upgradePositions.iterator()
		while (iterator.hasNext()) {
			val pos = iterator.next()
			if (!level.isLoaded(pos)) continue

			val be = level.getBlockEntity(pos)
			if (be is EnderQuarryUpgradeBlockEntity && be.getQuarryPos() == blockPos) {
				upgrades.add(be.upgradeType)
			} else if (removeInvalid) {
				iterator.remove()
				setChanged()
			}
		}

		return upgrades
	}

	private fun serverTick(level: ServerLevel) {
		if (fakePlayer?.get() == null) {
			initFakePlayer()
		}

		pushOutItems(level, bufferContainer, bufferItemHandler)
		if (!bufferContainer.isEmpty) {
			updateStatus(level, StatusReason.STALLED_OUTPUT)
			return
		}

		progressMine(level)
	}

	private fun updateStatus(level: ServerLevel, reason: StatusReason) {
		lastStatusReason = reason
		val visualState = when (reason) {
			StatusReason.ACTIVE -> EnderQuarryBlock.QuarryState.ACTIVE
			StatusReason.STALLED_OUTPUT -> EnderQuarryBlock.QuarryState.STALLED
			StatusReason.FINISHED -> EnderQuarryBlock.QuarryState.FINISHED
			else -> EnderQuarryBlock.QuarryState.IDLE
		}

		if (blockState.getValue(EnderQuarryBlock.STATE) != visualState) {
			level.setBlockAndUpdate(blockPos, blockState.setValue(EnderQuarryBlock.STATE, visualState))
		}
	}

	override fun collectReceivingItemHandlers(level: ServerLevel): Collection<IItemHandler> {
		return Direction.entries
			.mapNotNull {
				level.getCapability(
					Capabilities.ItemHandler.BLOCK,
					blockPos.relative(it),
					it.opposite
				)
			}
	}

	private var progressThroughBlock = 0.0
	private var feProgress = 0.0
	private var targetScansRemainingThisTick = 0

	private fun progressMine(level: ServerLevel) {
		if (level.hasNeighborSignal(blockPos)) {
			updateStatus(level, StatusReason.REDSTONE_PAUSED)
			return
		}

		targetScansRemainingThisTick = MAX_SCANS_PER_TICK

		if (confirmTarget(level) == null) {
			if (minBoundary != null && maxBoundary != null) {
				updateStatus(level, StatusReason.FINISHED)
			} else {
				updateStatus(level, StatusReason.NO_BOUNDARY)
			}
			return
		}

		val upgrades = getUpgrades()
		val worldHole = EnderQuarryUpgradeType.WORLD_HOLE in upgrades
		var fePerBlock = ServerConfig.CONFIG.enderQuarryFePerBlock.get()
		for (upgrade in upgrades) {
			fePerBlock *= upgrade.feMultiplierGetter.asDouble
		}

		if (energyStorage.energyStored < fePerBlock) {
			updateStatus(level, StatusReason.LOW_ENERGY)
			return
		}

		var blocksPerTick = ServerConfig.CONFIG.enderQuarryBlocksPerTick.get()

		when {
			EnderQuarryUpgradeType.SPEED_ONE in upgrades -> blocksPerTick *= ServerConfig.CONFIG.eqSpeedOneSpeedMultiplier.get()
			EnderQuarryUpgradeType.SPEED_TWO in upgrades -> blocksPerTick *= ServerConfig.CONFIG.eqSpeedTwoSpeedMultiplier.get()
			EnderQuarryUpgradeType.SPEED_THREE in upgrades -> blocksPerTick *= ServerConfig.CONFIG.eqSpeedThreeSpeedMultiplier.get()
		}

		progressThroughBlock = minOf(progressThroughBlock, 1.0) + blocksPerTick

		while (progressThroughBlock >= 1.0 && targetPos != null) {
			if (energyStorage.energyStored < fePerBlock) {
				updateStatus(level, StatusReason.LOW_ENERGY)
				return
			}

			if (!bufferContainer.isEmpty) {
				pushOutItems(level, bufferContainer, bufferItemHandler)
				if (!bufferContainer.isEmpty) {
					updateStatus(level, StatusReason.STALLED_OUTPUT)
					return
				}
			}

			val target = getMineableTarget(level, worldHole)
			if (target == null) {
				progressThroughBlock = minOf(progressThroughBlock, maxOf(1.0, blocksPerTick))
				break
			}

			if (!actuallyMineBlock(level, target, upgrades)) {
				break
			}

			progressThroughBlock -= 1.0

			feProgress += fePerBlock
			val feToExtract = Mth.floor(feProgress)
			if (feToExtract > 0) {
				energyStorage.extractEnergy(feToExtract, false)
				feProgress -= feToExtract
			}

			advanceTargetPos(level, worldHole = worldHole)
		}

		pushOutItems(level, bufferContainer, bufferItemHandler)
		val reason = when {
			!bufferContainer.isEmpty -> StatusReason.STALLED_OUTPUT
			targetPos == null -> StatusReason.FINISHED
			else -> StatusReason.ACTIVE
		}
		updateStatus(level, reason)
	}

	private fun confirmTarget(level: ServerLevel): BlockPos? {
		if (targetPos == null) {
			if (!checkBoundaries(level)) {
				trySetBoundaries(level)
			}
		}

		return targetPos
	}

	private fun getMineableTarget(level: ServerLevel, worldHole: Boolean): BlockPos? {
		val target = targetPos ?: return null
		if (canMineBlock(level, target, worldHole)) return target

		if (!advanceTargetPos(level, worldHole = worldHole)) return null
		return targetPos
	}

	private fun actuallyMineBlock(level: ServerLevel, target: BlockPos, upgrades: Set<EnderQuarryUpgradeType>): Boolean {
		val hasWorldHoleUpgrade = EnderQuarryUpgradeType.WORLD_HOLE in upgrades
		val targetState = level.getBlockState(target)
		val discardDrops = hasWorldHoleUpgrade
				&& ServerConfig.CONFIG.eqWorldHoleIgnoresBlacklist.get()
				&& targetState.isBlock(ModBlockTagsProvider.ENDER_QUARRY_BLACKLIST)

		val naturalDrops = if (discardDrops) emptyList() else gatherDrops(level, target, upgrades)
		var replaced = false
		val otherDrops = ItemCatcher.catchStacksDuring {
			val replacementState = if (hasWorldHoleUpgrade) {
				Blocks.AIR.defaultBlockState()
			} else {
				ServerConfig.CONFIG.enderQuarryReplacementBlock.defaultBlockState()
			}

			replaced = level.setBlock(target, replacementState, Block.UPDATE_CLIENTS or Block.UPDATE_KNOWN_SHAPE)
		}

		if (!replaced) return false
		if (discardDrops) return true

		val allDrops = naturalDrops + otherDrops

		for (drop in allDrops) {
			val remainder = bufferContainer.addItem(drop)
			if (!remainder.isEmpty) Block.popResource(level, blockPos, remainder)
		}

		return true
	}

	private var cachedToolsInitialized = false
	private var cachedToolSilkTouch = false
	private var cachedToolFortuneLevel = 0
	private var cachedPickaxe: ItemStack = ItemStack.EMPTY
	private var cachedShovel: ItemStack = ItemStack.EMPTY
	private var cachedAxe: ItemStack = ItemStack.EMPTY

	private fun updateCachedToolsIfNeeded(level: ServerLevel, upgrades: Set<EnderQuarryUpgradeType>) {
		val hasSilkTouch = EnderQuarryUpgradeType.SILK_TOUCH in upgrades
		val fortuneLevel = if (hasSilkTouch) {
			0
		} else {
			when {
				EnderQuarryUpgradeType.FORTUNE_THREE in upgrades -> 3
				EnderQuarryUpgradeType.FORTUNE_TWO in upgrades -> 2
				EnderQuarryUpgradeType.FORTUNE_ONE in upgrades -> 1
				else -> 0
			}
		}

		if (cachedToolsInitialized
			&& cachedToolSilkTouch == hasSilkTouch
			&& cachedToolFortuneLevel == fortuneLevel
		) {
			return
		}

		val enchantmentRegistry = level.registryAccess().registryOrThrow(Registries.ENCHANTMENT)

		val pickaxe = Items.NETHERITE_PICKAXE.defaultInstance
		val shovel = Items.NETHERITE_SHOVEL.defaultInstance
		val axe = Items.NETHERITE_AXE.defaultInstance

		if (hasSilkTouch) {
			val silkTouchHolder = enchantmentRegistry.getHolderOrThrow(Enchantments.SILK_TOUCH)
			pickaxe.enchant(silkTouchHolder, 1)
			shovel.enchant(silkTouchHolder, 1)
			axe.enchant(silkTouchHolder, 1)
		} else if (fortuneLevel > 0) {
			val fortuneHolder = enchantmentRegistry.getHolderOrThrow(Enchantments.FORTUNE)
			pickaxe.enchant(fortuneHolder, fortuneLevel)
			shovel.enchant(fortuneHolder, fortuneLevel)
			axe.enchant(fortuneHolder, fortuneLevel)
		}

		cachedPickaxe = pickaxe
		cachedShovel = shovel
		cachedAxe = axe
		cachedToolSilkTouch = hasSilkTouch
		cachedToolFortuneLevel = fortuneLevel
		cachedToolsInitialized = true
	}

	private fun gatherDrops(level: ServerLevel, target: BlockPos, upgrades: Set<EnderQuarryUpgradeType>): List<ItemStack> {
		updateCachedToolsIfNeeded(level, upgrades)

		val targetState = level.getBlockState(target)

		val tool = if (!targetState.requiresCorrectToolForDrops()) {
			cachedPickaxe
		} else if (cachedShovel.isCorrectToolForDrops(targetState)) {
			cachedShovel
		} else if (cachedAxe.isCorrectToolForDrops(targetState)) {
			cachedAxe
		} else {
			cachedPickaxe
		}

		// Loot hooks can mutate the tool stack.
		val lootParams = LootParams.Builder(level)
			.withParameter(LootContextParams.ORIGIN, target.center)
			.withParameter(LootContextParams.TOOL, tool.copy())
			.withParameter(LootContextParams.BLOCK_STATE, targetState)
			.withOptionalParameter(LootContextParams.THIS_ENTITY, fakePlayer?.get())
			.withOptionalParameter(LootContextParams.BLOCK_ENTITY, level.getBlockEntity(target))

		return targetState.getDrops(lootParams)
	}

	/**
	 * @return true if the Quarry should try to mine the block, false if it should skip it and move on to the next one
	 */
	private fun canMineBlock(level: ServerLevel, target: BlockPos, hasWorldHoleUpgrade: Boolean): Boolean {
		val state = level.getBlockState(target)
		val ignoresBlacklist = hasWorldHoleUpgrade
				&& ServerConfig.CONFIG.eqWorldHoleIgnoresBlacklist.get()

		if (state.isAir
			|| (!hasWorldHoleUpgrade && state == ServerConfig.CONFIG.enderQuarryReplacementBlock.defaultBlockState())
			|| state.isBlock(ModBlockTagsProvider.ENDER_QUARRY_WORLD_HOLE_BLACKLIST)
			|| (!ignoresBlacklist && state.isBlock(ModBlockTagsProvider.ENDER_QUARRY_BLACKLIST))
		) return false

		val unbreakable = state.getDestroySpeed(level, target) < 0
		if (unbreakable) return false

		val fakePlayer = fakePlayer?.get() ?: return false
		return level.mayInteract(fakePlayer, target)
	}

	// Start at minBoundary +1 to X and Z
	// Go +X until maxBoundary - 1
	// +Z, go back to minBoundary + 1 X
	// Repeat until maxBoundary - 1 Z, then +X until maxBoundary - 1 X
	// Then go down one Y and repeat the whole process until minBuildHeight is reached
	private fun advanceTargetPos(
		level: ServerLevel,
		includeCurrent: Boolean = false,
		worldHole: Boolean = EnderQuarryUpgradeType.WORLD_HOLE in getUpgrades()
	): Boolean {
		val pos = targetPos?.mutable() ?: return false
		val min = minBoundary ?: return false
		val max = maxBoundary ?: return false
		val firstX = min.x + 1
		val firstZ = min.z + 1
		if (firstX >= max.x || firstZ >= max.z) {
			targetPos = null
			return false
		}
		var examineThis = includeCurrent
		while (true) {
			if (!examineThis) {
				when {
					pos.x < max.x - 1 -> pos.move(Direction.EAST)
					pos.z < max.z - 1 -> pos.set(firstX, pos.y, pos.z + 1)
					pos.y > level.minBuildHeight -> pos.set(firstX, pos.y - 1, firstZ)
					else -> {
						targetPos = null
						return false
					}
				}
			}
			examineThis = false
			if (targetScansRemainingThisTick <= 0) {
				// Preserve the first unchecked position across ticks.
				targetPos = pos.immutable()
				return false
			}
			targetScansRemainingThisTick--
			if (canMineBlock(level, pos, worldHole)) {
				targetPos = pos.immutable()
				return true
			}
		}
	}

	private fun checkBoundaries(level: ServerLevel): Boolean {
		val type = boundaryType ?: return false

		return when (type) {
			BoundaryType.FENCE -> checkFenceBoundary(level)
			BoundaryType.MARKER -> checkMarkerBoundary(level)
		}
	}

	private fun checkMarkerBoundary(level: ServerLevel): Boolean {
		val min = minBoundary ?: return false
		val max = maxBoundary ?: return false
		val y = blockPos.y

		val corners = listOf(
			BlockPos(min.x, y, min.z),
			BlockPos(min.x, y, max.z),
			BlockPos(max.x, y, min.z),
			BlockPos(max.x, y, max.z)
		)

		var markers = 0

		for (corner in corners) {
			val cornerState = level.getBlockState(corner)
			if (cornerState.isBlock(ModBlocks.ENDER_MARKER)) {
				markers++
			}
		}

		return markers >= 3
	}

	private fun checkFenceBoundary(level: ServerLevel): Boolean {
		val min = minBoundary ?: return false
		val max = maxBoundary ?: return false
		val y = blockPos.y

		val mutablePos = BlockPos.MutableBlockPos()

		for (x in min.x..max.x) {
			mutablePos.set(x, y, min.z)
			val minState = level.getBlockState(mutablePos)
			if (!minState.isBlock(BlockTags.FENCES)) return false

			mutablePos.set(x, y, max.z)
			val maxState = level.getBlockState(mutablePos)
			if (!maxState.isBlock(BlockTags.FENCES)) return false
		}

		for (z in min.z..max.z) {
			mutablePos.set(min.x, y, z)
			val minState = level.getBlockState(mutablePos)
			if (!minState.isBlock(BlockTags.FENCES)) return false

			mutablePos.set(max.x, y, z)
			val maxState = level.getBlockState(mutablePos)
			if (!maxState.isBlock(BlockTags.FENCES)) return false
		}

		return true
	}

	fun trySetBoundaries(level: ServerLevel) {
		if (fakePlayer?.get() == null) initFakePlayer()
		if (targetScansRemainingThisTick <= 0) {
			targetScansRemainingThisTick = MAX_SCANS_PER_TICK
		}

		val horizontals = Direction.Plane.HORIZONTAL

		for (dir in horizontals) {
			val posThere = worldPosition.relative(dir)
			val stateThere = level.getBlockState(posThere)

			if (stateThere.isBlock(BlockTags.FENCES)) {
				val success = trySetBoundariesFromFences(level, posThere)
				if (success) return
			}

			if (stateThere.isBlock(ModBlocks.ENDER_MARKER)) {
				val success = trySetBoundariesFromMarkers(level, posThere)
				if (success) return
			}
		}

		minBoundary = null
		maxBoundary = null
		targetPos = null
		boundaryType = null

		setChanged()
	}

	private fun trySetBoundariesFromFences(level: ServerLevel, fencePos: BlockPos): Boolean {
		val firstFenceState = level.getBlockState(fencePos)
		if (!firstFenceState.isBlock(BlockTags.FENCES)) return false

		fun isValidFence(level: Level, checkedPos: BlockPos): Boolean {
			val state = level.getBlockState(checkedPos)
			if (!state.isBlock(BlockTags.FENCES)) return false

			val hasProperties = state.hasProperty(FenceBlock.NORTH)
					&& state.hasProperty(FenceBlock.EAST)
					&& state.hasProperty(FenceBlock.SOUTH)
					&& state.hasProperty(FenceBlock.WEST)

			if (!hasProperties) return false

			val adjacentFences = Direction.Plane.HORIZONTAL
				.count { dir ->
					val stateThere = level.getBlockState(checkedPos.relative(dir))
					stateThere.isBlock(BlockTags.FENCES)
				}

			return adjacentFences == 2
		}

		val dirToProperty = mapOf(
			Direction.NORTH to FenceBlock.NORTH,
			Direction.EAST to FenceBlock.EAST,
			Direction.SOUTH to FenceBlock.SOUTH,
			Direction.WEST to FenceBlock.WEST
		)

		val firstDirection = dirToProperty
			.entries
			.firstOrNull { (_, property) -> firstFenceState.getValue(property) }
			?.key
			?: return false

		var currentDirection = firstDirection
		var amountTurns = 0

		val corners = mutableListOf(fencePos)

		val currentPos = fencePos.mutable()
		var iterations = 0

		val maxFences = ServerConfig.CONFIG.enderQuarryFencePerimeterLimit.get()

		while (iterations < maxFences) {
			iterations++

			currentPos.move(currentDirection)
			val currentState = level.getBlockState(currentPos)

			if (!isValidFence(level, currentPos)) return false

			val property = dirToProperty[currentDirection] ?: return false
			val canKeepGoing = currentState.getValue(property)

			if (!canKeepGoing) {
				val nextDirection = dirToProperty
					.entries
					.firstOrNull { (dir, property) ->
						dir != currentDirection.opposite && currentState.getValue(property)
					}
					?.key
					?: return false

				currentDirection = nextDirection
				amountTurns++

				if (amountTurns > 4) return false

				corners.add(currentPos.immutable())
			}

			if (currentPos == fencePos) break
		}

		if (corners.size < 4) return false

		val minX = corners.minOf(BlockPos::getX)
		val minZ = corners.minOf(BlockPos::getZ)
		val maxX = corners.maxOf(BlockPos::getX)
		val maxZ = corners.maxOf(BlockPos::getZ)

		if (minX == maxX || minZ == maxZ) return false
		if (minX + 1 == maxX || minZ + 1 == maxZ) return false

		val y = blockPos.y

		val min = BlockPos(minX, y, minZ)
		val max = BlockPos(maxX, y, maxZ)

		minBoundary = min
		maxBoundary = max

		targetPos = min.offset(1, 0, 1)
		advanceTargetPos(level, includeCurrent = true)

		boundaryType = BoundaryType.FENCE

		return true
	}

	private fun trySetBoundariesFromMarkers(level: ServerLevel, markerPos: BlockPos): Boolean {
		val firstMarkerState = level.getBlockState(markerPos)
		if (!firstMarkerState.isBlock(ModBlocks.ENDER_MARKER)) return false

		val markers = mutableSetOf(markerPos)
		val searchDistance = ServerConfig.CONFIG.enderQuarryMarkerSearchDistance.get()

		// Skip this one, because that's where the quarry is
		val directionToQuarry = Direction.fromDelta(
			blockPos.x - markerPos.x,
			0,
			blockPos.z - markerPos.z
		) ?: return false

		val directions = Direction.Plane.HORIZONTAL.toMutableSet()
		directions.remove(directionToQuarry)

		val checkPos = markerPos.mutable()

		for (i in 1..searchDistance) {
			val directionIterator = directions.iterator()

			while (directionIterator.hasNext()) {
				val dir = directionIterator.next()
				checkPos.set(markerPos).move(dir, i)

				val checkState = level.getBlockState(checkPos)
				if (checkState.isBlock(ModBlocks.ENDER_MARKER)) {
					markers.add(checkPos.immutable())
					directionIterator.remove()
				}
			}

			if (directions.isEmpty()) break
		}

		if (markers.size < 3) return false

		val minX = markers.minOf(BlockPos::getX)
		val minZ = markers.minOf(BlockPos::getZ)
		val maxX = markers.maxOf(BlockPos::getX)
		val maxZ = markers.maxOf(BlockPos::getZ)

		if (minX == maxX || minZ == maxZ) return false
		if (minX + 1 == maxX || minZ + 1 == maxZ) return false

		val y = blockPos.y

		val min = BlockPos(minX, y, minZ)
		val max = BlockPos(maxX, y, maxZ)

		minBoundary = min
		maxBoundary = max

		targetPos = min.offset(1, 0, 1)

		advanceTargetPos(level, includeCurrent = true)
		boundaryType = BoundaryType.MARKER

		return true
	}

	private fun initFakePlayer() {
		val level = level as? ServerLevel ?: return

		val gameProfile = GameProfile(fakePlayerUuid, "EU_EnderQuarry")
		val fakePlayer = FakePlayerFactory.get(level, gameProfile)

		fakePlayer.isSilent = true
		fakePlayer.setPos(blockPos.bottomCenter)
		fakePlayer.setOnGround(true)

		this.fakePlayer = WeakReference(fakePlayer)
		setChanged()
	}

	override fun saveAdditional(tag: CompoundTag, registries: HolderLookup.Provider) {
		super.saveAdditional(tag, registries)

		ContainerHelper.saveAllItems(tag, bufferContainer.items, registries)

		tag.saveEnergy(STORED_ENERGY_NBT, energyStorage, registries)

		val min = minBoundary
		val max = maxBoundary

		if (min != null && max != null) {
			tag.putLong(MIN_BOUNDARY_NBT, min.asLong())
			tag.putLong(MAX_BOUNDARY_NBT, max.asLong())
		}

		val target = targetPos
		if (target != null) {
			tag.putLong(TARGET_POS_NBT, target.asLong())
		}

		val bType = boundaryType
		if (bType != null) {
			tag.putString(BOUNDARY_TYPE_NBT, bType.id)
		}

		val upgradePositionLongs = upgradePositions.map(BlockPos::asLong).toLongArray()
		tag.put(UPGRADE_POSITIONS_NBT, LongArrayTag(upgradePositionLongs))
		tag.putUUID(FAKE_PLAYER_UUID_NBT, fakePlayerUuid)
	}

	override fun loadAdditional(tag: CompoundTag, registries: HolderLookup.Provider) {
		super.loadAdditional(tag, registries)

		ContainerHelper.loadAllItems(tag, bufferContainer.items, registries)

		tag.loadEnergy(STORED_ENERGY_NBT, energyStorage, registries)

		if (tag.contains(MIN_BOUNDARY_NBT) && tag.contains(MAX_BOUNDARY_NBT)) {
			minBoundary = BlockPos.of(tag.getLong(MIN_BOUNDARY_NBT))
			maxBoundary = BlockPos.of(tag.getLong(MAX_BOUNDARY_NBT))
		}

		if (tag.contains(TARGET_POS_NBT)) {
			targetPos = BlockPos.of(tag.getLong(TARGET_POS_NBT))
		} else {
			targetPos = null
		}

		if (tag.contains(BOUNDARY_TYPE_NBT)) {
			val bTypeString = tag.getString(BOUNDARY_TYPE_NBT)
			boundaryType = BoundaryType.entries.firstOrNull { it.id == bTypeString }
		}

		val upgradePositionsTag = tag.getLongArray(UPGRADE_POSITIONS_NBT)
		upgradePositions.clear()
		for (posLong in upgradePositionsTag) {
			upgradePositions.add(BlockPos.of(posLong))
		}

		if (tag.hasUUID(FAKE_PLAYER_UUID_NBT)) {
			fakePlayerUuid = tag.getUUID(FAKE_PLAYER_UUID_NBT)
		}

		cachedToolsInitialized = false
	}

	companion object {
		const val MIN_BOUNDARY_NBT = "MinBoundary"
		const val MAX_BOUNDARY_NBT = "MaxBoundary"
		const val TARGET_POS_NBT = "TargetPos"
		const val STORED_ENERGY_NBT = "StoredEnergy"
		const val BOUNDARY_TYPE_NBT = "BoundaryType"
		const val UPGRADE_POSITIONS_NBT = "UpgradePositions"
		const val FAKE_PLAYER_UUID_NBT = "FakePlayerUuid"

		const val MAX_SCANS_PER_TICK = 4096

		fun tick(
			level: Level,
			blockPos: BlockPos,
			blockState: BlockState,
			blockEntity: EnderQuarryBlockEntity
		) {
			if (level is ServerLevel) {
				blockEntity.serverTick(level)
			}
		}

		fun getEnergyCapability(quarry: EnderQuarryBlockEntity, direction: Direction?): IEnergyStorage {
			return quarry.energyStorage
		}
	}

	enum class BoundaryType(val id: String) : StringRepresentable {
		FENCE("fence"),
		MARKER("marker")
		;

		override fun getSerializedName(): String = id
	}

}