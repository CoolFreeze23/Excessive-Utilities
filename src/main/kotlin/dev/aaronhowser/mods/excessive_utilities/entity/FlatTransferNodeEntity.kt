package dev.aaronhowser.mods.excessive_utilities.entity

import dev.aaronhowser.mods.aaron.misc.AaronExtensions.getDefaultInstance
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isItem
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isServerSide
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.toVec3
import dev.aaronhowser.mods.excessive_utilities.config.ServerConfig
import dev.aaronhowser.mods.excessive_utilities.datagen.tag.ModItemTagsProvider
import dev.aaronhowser.mods.excessive_utilities.item.FluidFilterItem
import dev.aaronhowser.mods.excessive_utilities.item.ItemFilterItem
import dev.aaronhowser.mods.excessive_utilities.menu.flat_transfer_node.FlatTransferNodeMenu
import dev.aaronhowser.mods.excessive_utilities.registry.ModDataComponents
import dev.aaronhowser.mods.excessive_utilities.registry.ModEntityTypes
import dev.aaronhowser.mods.excessive_utilities.registry.ModItems
import net.minecraft.commands.arguments.EntityAnchorArgument
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.syncher.EntityDataAccessor
import net.minecraft.network.syncher.EntityDataSerializers
import net.minecraft.network.syncher.SynchedEntityData
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.*
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.EntityType
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.AbstractContainerMenu
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.phys.AABB
import net.neoforged.neoforge.capabilities.Capabilities
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent
import net.neoforged.neoforge.fluids.FluidStack
import net.neoforged.neoforge.fluids.SimpleFluidContent
import net.neoforged.neoforge.fluids.capability.IFluidHandler
import net.neoforged.neoforge.items.IItemHandler
import net.neoforged.neoforge.items.ItemHandlerHelper

class FlatTransferNodeEntity(
	entityType: EntityType<*>,
	level: Level
) : Entity(entityType, level), MenuProvider {

	var isItemNode: Boolean
		get() = entityData.get(IS_ITEM_NODE_DATA)
		private set(value) = entityData.set(IS_ITEM_NODE_DATA, value)

	var aiming: Direction
		get() = entityData.get(AIMING_DATA)
		private set(value) {
			entityData.set(AIMING_DATA, value)

			val lookTowards = eyePosition.add(
				value.stepX.toDouble(),
				value.stepY.toDouble(),
				value.stepZ.toDouble()
			)

			lookAt(EntityAnchorArgument.Anchor.EYES, lookTowards)
		}

	private val container: SimpleContainer = FlatTransferNodeContainer()

	val originItemHandler: IItemHandler?
		get() = level()
			.getCapability(
				Capabilities.ItemHandler.BLOCK,
				blockPosition(),
				aiming
			)
	val targetItemHandler: IItemHandler?
		get() = level()
			.getCapability(
				Capabilities.ItemHandler.BLOCK,
				blockPosition().relative(aiming),
				aiming.opposite
			)

	val originFluidHandler: IFluidHandler?
		get() = level().getCapability(
			Capabilities.FluidHandler.BLOCK,
			blockPosition(),
			aiming
		)
	val targetFluidHandler: IFluidHandler?
		get() = level().getCapability(
			Capabilities.FluidHandler.BLOCK,
			blockPosition().relative(aiming),
			aiming.opposite
		)

	override fun tick() {
		super.tick()

		val level = level()
		if (level is ServerLevel) {
			if (tryBreak(level)) {
				discard()
				return
			}

			if (isItemNode) {
				transferItem(level)
			} else {
				transferFluid(level)
			}
		}
	}

	private fun tryBreak(level: ServerLevel): Boolean {
		val shouldBreak = if (isItemNode) {
			originItemHandler == null
		} else {
			originFluidHandler == null
		}

		return shouldBreak
	}

	fun getAsItemStack(): ItemStack {
		val item = if (isItemNode) {
			ModItems.FLAT_TRANSFER_NODE_ITEMS
		} else {
			ModItems.FLAT_TRANSFER_NODE_FLUIDS
		}

		return item.getDefaultInstance().also { stack ->
			if (!pendingFluid.isEmpty) stack.set(ModDataComponents.TANK, SimpleFluidContent.copyOf(pendingFluid))
		}
	}

	override fun remove(reason: RemovalReason) {
		if (level().isServerSide && (reason == RemovalReason.DISCARDED || reason == RemovalReason.KILLED)) {
			val pos = position()
				.add(0.0, 0.5, 0.0)
				.add(direction.step().toVec3())

			Containers.dropContents(level(), pos.x, pos.y, pos.z, container)
			Containers.dropItemStack(level(), pos.x, pos.y, pos.z, getAsItemStack())
		}

		super.remove(reason)
	}

	private var pendingFluid = FluidStack.EMPTY

	internal fun restoreFluid(stack: ItemStack) {
		if (!isItemNode) pendingFluid = stack.get(ModDataComponents.TANK)?.copy() ?: FluidStack.EMPTY
	}

	private fun passesItemFilter(stack: ItemStack): Boolean {
		val filterStack = container.getItem(0)
		if (!filterStack.isItem(ModItems.ITEM_FILTER)) return true

		return ItemFilterItem.passesFilter(filterStack, stack)
	}

	private fun passesFluidFilter(stack: FluidStack): Boolean {
		val filterStack = container.getItem(0)
		if (!filterStack.isItem(ModItems.FLUID_FILTER)) return true

		return FluidFilterItem.passesFilter(filterStack, stack)
	}

	private fun transferFluid(level: ServerLevel) {
		val source = originFluidHandler ?: return
		val target = targetFluidHandler ?: return

		var amountToMove = ServerConfig.CONFIG.flatFluidTransferNodeSpeed.get()
		if (amountToMove <= 0) return
		if (!pendingFluid.isEmpty) {
			// A filter can be changed while the destination is full or the node is carried.
			if (!passesFluidFilter(pendingFluid)) return
			val offer = pendingFluid.copyWithAmount(minOf(amountToMove, pendingFluid.amount))
			val accepted = target.fill(offer, IFluidHandler.FluidAction.EXECUTE).coerceIn(0, offer.amount)
			pendingFluid.shrink(accepted)
			amountToMove -= accepted
			if (!pendingFluid.isEmpty || amountToMove <= 0) return
		}

		for (i in 0 until source.tanks) {
			val fluidToMove = source.getFluidInTank(i).copy()
			if (fluidToMove.isEmpty || !passesFluidFilter(fluidToMove)) continue

			val request = fluidToMove.copyWithAmount(minOf(fluidToMove.amount, amountToMove))

			val simFill = target.fill(request, IFluidHandler.FluidAction.SIMULATE).coerceAtMost(request.amount)
			if (simFill <= 0) continue

			val simDrain = source.drain(request.copyWithAmount(simFill), IFluidHandler.FluidAction.SIMULATE)
			if (simDrain.isEmpty || !FluidStack.isSameFluidSameComponents(request, simDrain)) continue

			val requested = minOf(simFill, simDrain.amount)
			val drained = source.drain(request.copyWithAmount(requested), IFluidHandler.FluidAction.EXECUTE)
			if (drained.isEmpty) continue

			// The live tank can differ from the simulation. Refund unexpected contents.
			val filled = if (FluidStack.isSameFluidSameComponents(request, drained)) {
				val offer = if (drained.amount > requested) drained.copyWithAmount(requested) else drained
				target.fill(offer, IFluidHandler.FluidAction.EXECUTE).coerceIn(0, offer.amount)
			} else 0
			if (filled < drained.amount) {
				val remainder = drained.copyWithAmount(drained.amount - filled)
				val returned = source.fill(remainder, IFluidHandler.FluidAction.EXECUTE).coerceIn(0, remainder.amount)
				// A drain-only tank may refuse the refund. Retain it before taking any more.
				if (returned < remainder.amount) {
					pendingFluid = remainder.copyWithAmount(remainder.amount - returned)
					return
				}
			}

			amountToMove -= filled
			if (amountToMove <= 0) return
		}
	}

	private fun transferItem(level: ServerLevel) {
		val source = originItemHandler ?: return
		val target = targetItemHandler ?: return

		var amountToMove = ServerConfig.CONFIG.flatItemTransferNodeSpeed.get()

		for (i in 0 until source.slots) {
			val simPull = source.extractItem(i, amountToMove, true)
			if (simPull.isEmpty || !passesItemFilter(simPull)) continue

			val stackToMove = simPull.copy()

			val simulatedResult = ItemHandlerHelper.insertItemStacked(target, stackToMove, true)
			val amountAccepted = stackToMove.count - simulatedResult.count

			if (amountAccepted > 0) {
				val extracted = source.extractItem(i, amountAccepted, false)
				if (extracted.isEmpty) continue

				val extractedCount = extracted.count
				val remainder = ItemHandlerHelper.insertItemStacked(target, extracted, false)
				val amountInserted = extractedCount - remainder.count

				if (!remainder.isEmpty) {
					source.insertItem(i, remainder, false)
				}

				amountToMove -= amountInserted
				if (amountToMove <= 0) return
			}
		}
	}

	override fun defineSynchedData(builder: SynchedEntityData.Builder) {
		builder.define(IS_ITEM_NODE_DATA, true)
		builder.define(AIMING_DATA, Direction.NORTH)
	}

	override fun addAdditionalSaveData(compound: CompoundTag) {
		compound.putBoolean(IS_ITEM_NODE_TAG, isItemNode)
		if (!pendingFluid.isEmpty) compound.put(PENDING_FLUID_TAG, pendingFluid.save(registryAccess()))
		compound.putString(AIMING_TAG, aiming.serializedName)
		ContainerHelper.saveAllItems(compound, container.items, registryAccess())
	}

	override fun readAdditionalSaveData(compound: CompoundTag) {
		isItemNode = compound.getBoolean(IS_ITEM_NODE_TAG)
		pendingFluid = FluidStack.parseOptional(registryAccess(), compound.getCompound(PENDING_FLUID_TAG))
		val directionString = compound.getString(AIMING_TAG)
		aiming = Direction.byName(directionString) ?: Direction.NORTH
		container.clearContent()
		ContainerHelper.loadAllItems(compound, container.items, registryAccess())
	}

	override fun createMenu(containerId: Int, playerInventory: Inventory, player: Player): AbstractContainerMenu {
		return FlatTransferNodeMenu(containerId, playerInventory, container, this)
	}

	companion object {
		val IS_ITEM_NODE_DATA: EntityDataAccessor<Boolean> =
			SynchedEntityData.defineId(FlatTransferNodeEntity::class.java, EntityDataSerializers.BOOLEAN)
		val AIMING_DATA: EntityDataAccessor<Direction> =
			SynchedEntityData.defineId(FlatTransferNodeEntity::class.java, EntityDataSerializers.DIRECTION)

		private const val PENDING_FLUID_TAG = "PendingFluid"
		const val IS_ITEM_NODE_TAG = "IsItemNode"
		const val AIMING_TAG = "Aiming"

		fun isValidFilter(isItemNode: Boolean, stack: ItemStack): Boolean {
			return if (isItemNode) {
				stack.isItem(ModItems.ITEM_FILTER)
			} else {
				stack.isItem(ModItems.FLUID_FILTER)
			}
		}

		fun getNodeAt(level: Level, blockPos: BlockPos, direction: Direction): FlatTransferNodeEntity? {
			return level.getEntitiesOfClass(
				FlatTransferNodeEntity::class.java,
				AABB(blockPos)
			).firstOrNull { it.aiming == direction }
		}

		@Suppress("FoldInitializerAndIfToElvis")
		fun place(
			level: ServerLevel,
			blockPos: BlockPos,
			direction: Direction,
			isItemNode: Boolean = true
		): FlatTransferNodeEntity? {
			if (getNodeAt(level, blockPos, direction) != null) return null

			if (isItemNode) {
				val itemHandlerThere = level.getCapability(Capabilities.ItemHandler.BLOCK, blockPos, direction)
				if (itemHandlerThere == null) return null
			} else {
				val fluidHandlerThere = level.getCapability(Capabilities.FluidHandler.BLOCK, blockPos, direction)
				if (fluidHandlerThere == null) return null
			}

			val node = FlatTransferNodeEntity(ModEntityTypes.FLAT_TRANSFER_NODE.get(), level)

			node.setPos(blockPos.bottomCenter)
			node.isItemNode = isItemNode
			node.aiming = direction

			level.addFreshEntity(node)
			return node
		}

		fun handleRightClickBlock(event: PlayerInteractEvent.RightClickBlock) {
			val player = event.entity
			if (player.isSecondaryUseActive) return
			if (!player.isHolding { it.isItem(ModItemTagsProvider.INTERACT_WITH_FLAT_TRANSFER_NODES) }) return

			val level = event.level
			val blockPos = event.pos
			val direction = event.face ?: return

			val node = getNodeAt(level, blockPos, direction) ?: return

			player.openMenu(node) { it.writeInt(node.id) }

			player.swing(player.usedItemHand, true)

			event.cancellationResult = InteractionResult.CONSUME
			event.isCanceled = true
		}

		fun handleLeftClickBlock(event: PlayerInteractEvent.LeftClickBlock) {
			val player = event.entity
			if (!player.isHolding { it.isItem(ModItemTagsProvider.INTERACT_WITH_FLAT_TRANSFER_NODES) }) return

			val level = event.level
			val blockPos = event.pos
			val direction = event.face ?: return

			val node = getNodeAt(level, blockPos, direction) ?: return

			node.kill()
			event.isCanceled = true
		}
	}

	private inner class FlatTransferNodeContainer : SimpleContainer(1) {

		override fun canAddItem(stack: ItemStack): Boolean {
			if (!super.canAddItem(stack)) return false
			return canPlaceItem(0, stack)
		}

		override fun canPlaceItem(slot: Int, stack: ItemStack): Boolean {
			return isValidFilter(isItemNode, stack)
		}

	}

}