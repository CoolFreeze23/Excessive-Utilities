package dev.aaronhowser.mods.excessive_utilities.handler.grid_power

import dev.aaronhowser.mods.aaron.misc.AaronExtensions.toComponent
import dev.aaronhowser.mods.excessive_utilities.datagen.language.ModMenuLang
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import top.theillusivec4.curios.api.CuriosApi
import kotlin.jvm.optionals.getOrNull

abstract class HeldRingGridPowerConsumer(
	gpStack: ItemStack,
	player: Player
) : GridPowerContribution.HeldItem(gpStack, player) {

	private val displayStack: ItemStack = gpStack.copy()
	private val targetItem: Item = displayStack.item

	override fun isStillValid(): Boolean {
		if (!player.isAlive || player.isRemoved || displayStack.isEmpty || targetItem == Items.AIR) return false

		for (compartment in player.inventory.compartments) {
			for (stack in compartment) {
				if (!stack.isEmpty && stack.item == targetItem) return true
			}
		}

		val curiosInventory = CuriosApi.getCuriosInventory(player).getOrNull() ?: return false
		val wornCurios = curiosInventory.equippedCurios
		for (slot in 0 until wornCurios.slots) {
			val stack = wornCurios.getStackInSlot(slot)
			if (!stack.isEmpty && stack.item == targetItem) return true
		}

		return false
	}

	override fun getDisplayStack(): ItemStack = displayStack
	override fun getDisplayName(): Component = displayStack.displayName

	override fun getDisplayText(): Component {
		val formattedAmount = GridPowerContribution.formatAmount(getAmount())
		return ModMenuLang.GP.toComponent(formattedAmount)
	}

	override fun equals(other: Any?): Boolean {
		if (this === other) return true
		if (other !is HeldRingGridPowerConsumer) return false
		if (javaClass != other.javaClass) return false
		return player.uuid == other.player.uuid && targetItem == other.targetItem
	}

	override fun hashCode(): Int {
		var result = javaClass.hashCode()
		result = 31 * result + player.uuid.hashCode()
		result = 31 * result + targetItem.hashCode()
		return result
	}

}