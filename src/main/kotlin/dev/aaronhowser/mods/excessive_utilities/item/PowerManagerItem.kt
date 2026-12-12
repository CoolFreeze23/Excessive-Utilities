package dev.aaronhowser.mods.excessive_utilities.item

import dev.aaronhowser.mods.aaron.misc.AaronExtensions.tell
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.toComponent
import dev.aaronhowser.mods.excessive_utilities.datagen.language.ModMessageLang
import dev.aaronhowser.mods.excessive_utilities.handler.grid_power.GridPowerContribution
import dev.aaronhowser.mods.excessive_utilities.handler.grid_power.GridPowerHandler
import net.minecraft.ChatFormatting
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.Level

// TODO: Make this a menu instead
class PowerManagerItem(properties: Properties) : Item(properties) {

	override fun use(
		level: Level,
		player: Player,
		usedHand: InteractionHand
	): InteractionResultHolder<ItemStack> {
		val stack = player.getItemInHand(usedHand)

		if (level is ServerLevel) {
			val handler = GridPowerHandler.get(level)
			val power = handler.getGridPower(player.uuid)
			val formattedUsage = GridPowerContribution.formatAmount(power.usage)
			val formattedCapacity = GridPowerContribution.formatAmount(power.capacity)

			val summaryComponent = if (power.isOverloaded) {
				ModMessageLang.POWER_MANAGER_SUMMARY_OVERLOADED
					.toComponent(formattedUsage, formattedCapacity)
					.withStyle(ChatFormatting.RED)
			} else {
				ModMessageLang.POWER_MANAGER_SUMMARY.toComponent(formattedUsage, formattedCapacity)
			}
			player.tell(summaryComponent)

			val producers = handler.getProducers(player.uuid)
			if (producers.isNotEmpty()) {
				player.tell(ModMessageLang.POWER_MANAGER_PRODUCERS.toComponent())
				for (producer in producers) {
					val component = ModMessageLang.POWER_MANAGER_ENTRY.toComponent(
						producer.getDisplayName(),
						producer.getDisplayText()
					)

					player.tell(component)
				}
			}

			val consumers = handler.getConsumers(player.uuid)
			if (consumers.isNotEmpty()) {
				player.tell(ModMessageLang.POWER_MANAGER_CONSUMERS.toComponent())
				for (consumer in consumers) {
					val component = ModMessageLang.POWER_MANAGER_ENTRY.toComponent(
						consumer.getDisplayName(),
						consumer.getDisplayText()
					)

					player.tell(component)
				}
			}

			if (producers.isEmpty() && consumers.isEmpty()) {
				player.tell(ModMessageLang.POWER_MANAGER_NONE.toComponent())
			}

		}

		return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
	}

}