package dev.aaronhowser.mods.excessive_utilities.menu.flat_transfer_node

import dev.aaronhowser.mods.aaron.menu.MenuWithInventory
import dev.aaronhowser.mods.aaron.menu.components.ContainerSlot
import dev.aaronhowser.mods.excessive_utilities.entity.FlatTransferNodeEntity
import dev.aaronhowser.mods.excessive_utilities.registry.ModMenuTypes
import net.minecraft.network.FriendlyByteBuf
import net.minecraft.world.Container
import net.minecraft.world.SimpleContainer
import net.minecraft.world.entity.ai.attributes.Attributes
import net.minecraft.world.entity.player.Inventory
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.ItemStack

class FlatTransferNodeMenu(
	containerId: Int,
	playerInventory: Inventory,
	val filterContainer: Container,
	val filterEntity: FlatTransferNodeEntity?
) : MenuWithInventory(ModMenuTypes.FLAT_TRANSFER_NODE.get(), containerId, playerInventory) {

	init {
		checkContainerSize(filterContainer, 1)

		addSlots(84)
	}

	fun isItemNode(): Boolean = filterEntity?.isItemNode ?: false

	override fun addContainerSlots() {
		val filterSlot = object : ContainerSlot(filterContainer, 0, 80, 34) {
			override fun mayPlace(stack: ItemStack): Boolean {
				return FlatTransferNodeEntity.isValidFilter(isItemNode(), stack) && super.mayPlace(stack)
			}

			override fun getMaxStackSize(): Int = 1
		}
		this.addSlot(filterSlot)
	}

	override fun stillValid(player: Player): Boolean {
		return filterEntity != null
				&& filterEntity.isAlive
				&& filterContainer.stillValid(player)
				&& player.canInteractWithEntity(filterEntity, player.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE))
	}

	companion object {
		fun fromNetwork(
			containerId: Int,
			playerInventory: Inventory,
			data: FriendlyByteBuf
		): FlatTransferNodeMenu {
			val entityId = data.readInt()
			val entity = playerInventory.player.level().getEntity(entityId) as? FlatTransferNodeEntity
			val clientContainer = object : SimpleContainer(1) {
				override fun canAddItem(stack: ItemStack): Boolean {
					if (!super.canAddItem(stack)) return false
					return canPlaceItem(0, stack)
				}

				override fun canPlaceItem(slot: Int, stack: ItemStack): Boolean {
					return entity != null && FlatTransferNodeEntity.isValidFilter(entity.isItemNode, stack)
				}
			}

			return FlatTransferNodeMenu(containerId, playerInventory, clientContainer, entity)
		}
	}

}