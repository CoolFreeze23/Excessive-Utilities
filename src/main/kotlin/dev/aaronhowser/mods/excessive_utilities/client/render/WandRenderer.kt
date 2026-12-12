package dev.aaronhowser.mods.excessive_utilities.client.render

import com.mojang.blaze3d.vertex.PoseStack
import dev.aaronhowser.mods.aaron.client.AaronClientUtil
import dev.aaronhowser.mods.aaron.client.render.AaronRenderUtil
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isItem
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.toVec3
import dev.aaronhowser.mods.excessive_utilities.item.BuildersWandItem
import dev.aaronhowser.mods.excessive_utilities.item.DestructionWandItem
import dev.aaronhowser.mods.excessive_utilities.registry.ModDataComponents
import dev.aaronhowser.mods.excessive_utilities.registry.ModItems
import net.minecraft.client.renderer.MultiBufferSource
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.InteractionHand
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level
import net.minecraft.world.phys.Vec3
import net.neoforged.neoforge.client.event.RenderHighlightEvent
import java.util.function.Predicate

object WandRenderer {

	fun renderTargetBlocks(event: RenderHighlightEvent.Block) {
		val player = AaronClientUtil.localPlayer ?: return

		val builderWand = getHeldWand(player, isBuilder = true)
		val destructionWand = getHeldWand(player, isBuilder = false)

		if (builderWand == null && destructionWand == null) return

		val level = player.level()
		val hit = event.target
		val pos = hit.blockPos
		val face = hit.direction

		val poseStack = event.poseStack
		val bufferSource = event.multiBufferSource
		val cameraPos = event.camera.position

		if (builderWand != null) {
			val hand = if (builderWand == player.mainHandItem) InteractionHand.MAIN_HAND else InteractionHand.OFF_HAND
			val success = renderBuilderWand(level, pos, face, hit.location, hand, builderWand, player, poseStack, bufferSource, cameraPos)
			if (success) event.isCanceled = true
		}

		if (destructionWand != null) {
			val success = renderDestructionWand(level, pos, face, destructionWand, player, poseStack, bufferSource, cameraPos)
			if (success) event.isCanceled = true
		}

	}

	private fun renderBuilderWand(
		level: Level,
		targetPos: BlockPos,
		targetFace: Direction,
		hitLocation: Vec3,
		hand: InteractionHand,
		wandStack: ItemStack,
		player: Player,
		poseStack: PoseStack,
		bufferSource: MultiBufferSource,
		cameraPos: Vec3
	): Boolean {
		if (!player.mayBuild() || !level.mayInteract(player, targetPos)) return false

		val targetState = level.getBlockState(targetPos)
		if (targetState.isAir) return false

		val targetBlock = targetState.block
		val sampleStack = BuildersWandItem.findMatchingSampleStack(player, targetBlock)
		if (sampleStack.isEmpty) return false

		val amountInInventory = BuildersWandItem.countMatchingBlocks(player, targetBlock)
		val maxAmount = wandStack.getOrDefault(ModDataComponents.AMOUNT_BLOCKS, 0)
		val amountCanPlace = minOf(maxAmount, amountInInventory)
		if (amountCanPlace <= 0) return false

		val positions = BuildersWandItem.getPositions(
			level,
			targetPos,
			targetState,
			targetFace,
			maxAmount
		)

		var renderedCount = 0
		for (pos in positions) {
			if (renderedCount >= amountCanPlace) break
			if (!BuildersWandItem.canPreviewPlace(level, player, hand, sampleStack, targetBlock, pos, targetPos, targetFace, hitLocation)) {
				continue
			}

			val offset = cameraPos.vectorTo(pos.toVec3())

			AaronRenderUtil.renderCubeWireframeThroughWalls(
				poseStack,
				offset.x, offset.y, offset.z,
				offset.x + 1, offset.y + 1, offset.z + 1,
				color = 0xCCFFFFFF.toInt()
			)
			renderedCount++
		}

		return renderedCount > 0
	}

	private fun renderDestructionWand(
		level: Level,
		targetPos: BlockPos,
		targetFace: Direction,
		wandStack: ItemStack,
		player: Player,
		poseStack: PoseStack,
		bufferSource: MultiBufferSource,
		cameraPos: Vec3
	): Boolean {
		if (!level.mayInteract(player, targetPos)) return false
		if (level.getBlockEntity(targetPos) != null) return false

		val targetState = level.getBlockState(targetPos)
		if (targetState.isAir) return false
		if (targetState.getDestroySpeed(level, targetPos) < 0f && !player.isCreative) return false
		if (!player.hasInfiniteMaterials() &&
			targetState.requiresCorrectToolForDrops() &&
			!player.mainHandItem.isCorrectToolForDrops(targetState)
		) return false

		val amount = wandStack.getOrDefault(ModDataComponents.AMOUNT_BLOCKS, 0)
		if (amount <= 0) return false

		val positions = DestructionWandItem.getPositions(
			level,
			targetPos,
			targetState.block,
			if (player.isSecondaryUseActive) null else targetFace,
			amount
		)

		var renderedAny = false
		for (pos in positions) {
			if (!level.mayInteract(player, pos)) continue
			if (level.getBlockEntity(pos) != null) continue

			val stateThere = level.getBlockState(pos)
			if (stateThere.isAir) continue
			if (stateThere.getDestroySpeed(level, pos) < 0f && !player.isCreative) continue
			if (!player.hasInfiniteMaterials() &&
				stateThere.requiresCorrectToolForDrops() &&
				!player.mainHandItem.isCorrectToolForDrops(stateThere)
			) continue
			if (!player.isCreative && !stateThere.canHarvestBlock(level, pos, player)) continue

			val offset = cameraPos.vectorTo(pos.toVec3())

			AaronRenderUtil.renderCubeWireframeThroughWalls(
				poseStack,
				offset.x, offset.y, offset.z,
				offset.x + 1, offset.y + 1, offset.z + 1,
				color = 0xCCFF8080.toInt()
			)
			renderedAny = true
		}

		return renderedAny
	}

	private fun getHeldWand(player: Player, isBuilder: Boolean): ItemStack? {
		val predicate = if (isBuilder) {
			Predicate<ItemStack> { it.isItem(ModItems.BUILDERS_WAND) || it.isItem(ModItems.CREATIVE_BUILDERS_WAND) }
		} else {
			Predicate<ItemStack> { it.isItem(ModItems.DESTRUCTION_WAND) || it.isItem(ModItems.CREATIVE_DESTRUCTION_WAND) }
		}

		val mainHand = player.mainHandItem
		if (predicate.test(mainHand)) {
			return mainHand
		}

		val offHand = player.offhandItem
		if (predicate.test(offHand)) {
			return offHand
		}

		return null
	}

}
