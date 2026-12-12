package dev.aaronhowser.mods.excessive_utilities.menu.item_transfer_node

import dev.aaronhowser.mods.aaron.menu.MenuWithInventory
import dev.aaronhowser.mods.aaron.menu.components.ContainerSlot
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isItem
import dev.aaronhowser.mods.excessive_utilities.block_entity.base.TransferNodeBlockEntity
import dev.aaronhowser.mods.excessive_utilities.block_entity.transfer_node.ItemTransferNodeBlockEntity
import dev.aaronhowser.mods.excessive_utilities.datagen.tag.ModItemTagsProvider
import dev.aaronhowser.mods.excessive_utilities.item.EnderFrequencyItem
import dev.aaronhowser.mods.excessive_utilities.menu.base.TransferNodeUpgradeSlot
import dev.aaronhowser.mods.excessive_utilities.registry.ModItems
import dev.aaronhowser.mods.excessive_utilities.registry.ModMenuTypes
import net.minecraft.world.Container
import net.minecraft.world.SimpleContainer
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.inventory.ContainerData
import net.minecraft.world.inventory.SimpleContainerData
import net.minecraft.world.item.ItemStack

class ItemTransferNodeMenu(
	containerId: Int,
	playerInventory: Inventory,
	val upgradesContainer: Container,
	val bufferContainer: Container,
	val filterContainer: Container,
	val containerData: ContainerData
) : MenuWithInventory(ModMenuTypes.ITEM_TRANSFER_NODE.get(), containerId, playerInventory) {

	constructor(containerId: Int, playerInventory: Inventory) :
			this(
				containerId,
				playerInventory,
				object : SimpleContainer(TransferNodeBlockEntity.UPGRADE_CONTAINER_SIZE) {
					override fun canPlaceItem(slot: Int, stack: ItemStack): Boolean {
						if (!stack.isItem(ModItemTagsProvider.TRANSFER_NODE_UPGRADES)
							&& !stack.isItem(ModItemTagsProvider.RETRIEVAL_NODE_UPGRADES)
						) {
							return false
						}

						if (stack.item is EnderFrequencyItem) {
							return items.none { it.item is EnderFrequencyItem }
						}

						if (stack.isItem(ModItems.DEPTH_FIRST_SEARCH_UPGRADE)
							|| stack.isItem(ModItems.BREADTH_FIRST_SEARCH_UPGRADE)
						) {
							return items.none {
								it.isItem(ModItems.DEPTH_FIRST_SEARCH_UPGRADE)
									|| it.isItem(ModItems.BREADTH_FIRST_SEARCH_UPGRADE)
							}
						}

						return true
					}
				},
				SimpleContainer(ItemTransferNodeBlockEntity.BUFFER_CONTAINER_SIZE),
				object : SimpleContainer(ItemTransferNodeBlockEntity.FILTER_CONTAINER_SIZE) {
					override fun canPlaceItem(slot: Int, stack: ItemStack): Boolean {
						return stack.isItem(ModItems.ITEM_FILTER)
					}
				},
				SimpleContainerData(TransferNodeBlockEntity.PING_CONTAINER_DATA_SIZE)
			)

	init {
		checkContainerSize(upgradesContainer, TransferNodeBlockEntity.UPGRADE_CONTAINER_SIZE)

		addSlots(91)
		addDataSlots(containerData)
	}

	override fun addContainerSlots() {
		val filterSlot = ContainerSlot(filterContainer, 0, 153, 5)
		this.addSlot(filterSlot)

		for (i in 0 until TransferNodeBlockEntity.UPGRADE_CONTAINER_SIZE) {
			val x = 35 + i * 18
			val y = 51

			val slot = TransferNodeUpgradeSlot(upgradesContainer, i, x, y)

			this.addSlot(slot)
		}

		val bufferSlot = ContainerSlot(bufferContainer, 0, 80, 25)
		this.addSlot(bufferSlot)
	}

	fun getPingX(): Int = containerData.get(TransferNodeBlockEntity.X_DATA_INDEX)
	fun getPingY(): Int = containerData.get(TransferNodeBlockEntity.Y_DATA_INDEX)
	fun getPingZ(): Int = containerData.get(TransferNodeBlockEntity.Z_DATA_INDEX)

	override fun stillValid(player: Player): Boolean {
		return upgradesContainer.stillValid(player)
	}

}