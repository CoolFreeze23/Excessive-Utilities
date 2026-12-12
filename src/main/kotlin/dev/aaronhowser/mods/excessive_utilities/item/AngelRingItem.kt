package dev.aaronhowser.mods.excessive_utilities.item

import com.mojang.serialization.Codec
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isItem
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.isTrue
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.toComponent
import dev.aaronhowser.mods.aaron.misc.AaronExtensions.withComponent
import dev.aaronhowser.mods.aaron.serialization.AaronExtraStreamCodecs
import dev.aaronhowser.mods.excessive_utilities.ExcessiveUtilities
import dev.aaronhowser.mods.excessive_utilities.config.ServerConfig
import dev.aaronhowser.mods.excessive_utilities.datagen.language.ModMenuLang
import dev.aaronhowser.mods.excessive_utilities.handler.grid_power.GridPowerContribution
import dev.aaronhowser.mods.excessive_utilities.handler.grid_power.GridPowerHandler
import dev.aaronhowser.mods.excessive_utilities.registry.ModAttachmentTypes
import dev.aaronhowser.mods.excessive_utilities.registry.ModDataComponents
import dev.aaronhowser.mods.excessive_utilities.registry.ModItems
import io.netty.buffer.ByteBuf
import net.minecraft.network.chat.Component
import net.minecraft.network.codec.StreamCodec
import net.minecraft.resources.ResourceLocation
import net.minecraft.server.level.ServerPlayer
import net.minecraft.util.StringRepresentable
import net.minecraft.world.entity.LivingEntity
import net.minecraft.world.entity.ai.attributes.AttributeModifier
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.level.Level
import net.neoforged.neoforge.common.NeoForgeMod
import top.theillusivec4.curios.api.CuriosApi
import top.theillusivec4.curios.api.SlotContext
import top.theillusivec4.curios.api.type.capability.ICurioItem
import kotlin.jvm.optionals.getOrNull

class AngelRingItem(properties: Properties) : Item(properties), ICurioItem {

	override fun curioTick(slotContext: SlotContext, stack: ItemStack) {
		val entity = slotContext.entity()
		if (entity is ServerPlayer) {
			addGpConsumer(entity, stack)
			handleAttributeModifier(entity)
			syncWingsData(entity, stack)
		}
	}

	override fun onEquip(slotContext: SlotContext, prevStack: ItemStack, stack: ItemStack) {
		val entity = slotContext.entity()
		if (!entity.level().isClientSide) {
			syncWingsData(entity, stack)
		}
	}

	override fun onUnequip(slotContext: SlotContext, newStack: ItemStack, stack: ItemStack) {
		val entity = slotContext.entity()
		if (entity.level().isClientSide) return

		val remainingRing = findFirstEquippedAngelRing(entity, excludingSlot = slotContext, replacementStack = newStack)
		if (remainingRing != null) {
			val type = remainingRing.getOrDefault(ModDataComponents.ANGEL_RING_TYPE, Type.INVISIBLE)
			if (!entity.hasData(ModAttachmentTypes.WINGS) || entity.getData(ModAttachmentTypes.WINGS) != type) {
				entity.setData(ModAttachmentTypes.WINGS, type)
			}
		} else {
			entity.removeData(ModAttachmentTypes.WINGS)
		}
	}

	override fun canEquipFromUse(slotContext: SlotContext?, stack: ItemStack?): Boolean {
		return true
	}

	override fun appendHoverText(
		stack: ItemStack,
		context: TooltipContext,
		tooltipComponents: MutableList<Component>,
		tooltipFlag: TooltipFlag
	) {
		val type = stack.getOrDefault(ModDataComponents.ANGEL_RING_TYPE, Type.INVISIBLE)
		tooltipComponents.add(type.langKey.toComponent())
	}

	companion object {
		val ATTRIBUTE_MODIFIER_NAME = ExcessiveUtilities.modResource("angel_ring_flight")

		val DEFAULT_PROPERTIES: () -> Properties =
			{
				Properties()
					.stacksTo(1)
					.component(ModDataComponents.ANGEL_RING_TYPE, Type.INVISIBLE)
			}

		val RING_TYPE: ResourceLocation = ExcessiveUtilities.modResource("ring_type")
		fun hasEntityPredicate(
			stack: ItemStack,
			localLevel: Level?,
			holdingEntity: LivingEntity?,
			int: Int
		): Float {
			val type = stack.getOrDefault(ModDataComponents.ANGEL_RING_TYPE, Type.INVISIBLE)
			return type.ordinal.toFloat()
		}

		private fun syncWingsData(entity: LivingEntity, fallbackStack: ItemStack) {
			val firstRing = findFirstEquippedAngelRing(entity) ?: fallbackStack
			val type = firstRing.getOrDefault(ModDataComponents.ANGEL_RING_TYPE, Type.INVISIBLE)
			if (!entity.hasData(ModAttachmentTypes.WINGS) || entity.getData(ModAttachmentTypes.WINGS) != type) {
				entity.setData(ModAttachmentTypes.WINGS, type)
			}
		}

		private fun findFirstEquippedAngelRing(
			entity: LivingEntity,
			excludingSlot: SlotContext? = null,
			replacementStack: ItemStack = ItemStack.EMPTY
		): ItemStack? {
			val curiosInventory = CuriosApi.getCuriosInventory(entity).getOrNull() ?: return null
			for (result in curiosInventory.findCurios(ModItems.ANGEL_RING.get())) {
				val ctx = result.slotContext()
				if (
					excludingSlot != null
					&& ctx.identifier() == excludingSlot.identifier()
					&& ctx.index() == excludingSlot.index()
					&& ctx.cosmetic() == excludingSlot.cosmetic()
				) {
					if (!replacementStack.isEmpty && replacementStack.isItem(ModItems.ANGEL_RING)) {
						return replacementStack
					}
					continue
				}
				return result.stack()
			}
			return if (excludingSlot != null && !replacementStack.isEmpty && replacementStack.isItem(ModItems.ANGEL_RING)) {
				replacementStack
			} else {
				null
			}
		}

		private fun addGpConsumer(player: ServerPlayer, ringStack: ItemStack): GridPowerContribution.HeldItem? {
			if (ringStack.isEmpty) return null

			val handler = GridPowerHandler.get(player.serverLevel()).getPlayerGrid(player)

			val currentConsumers = handler.getConsumers()
			val existing = currentConsumers
				.filterIsInstance<PowerConsumer>()
				.firstOrNull { it.player.uuid == player.uuid }

			if (existing != null) {
				return existing
			}

			val new = PowerConsumer(ringStack, player)

			handler.addConsumer(new)

			return new
		}

		private fun handleAttributeModifier(player: ServerPlayer) {
			val flightAttribute = player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT) ?: return
			val currentlyHasModifier = flightAttribute.hasModifier(ATTRIBUTE_MODIFIER_NAME)

			val handler = GridPowerHandler.get(player.serverLevel())
			if (!handler.isOverloaded(player.uuid)) {
				if (currentlyHasModifier) return

				flightAttribute.addTransientModifier(
					AttributeModifier(
						ATTRIBUTE_MODIFIER_NAME,
						1.0,
						AttributeModifier.Operation.ADD_VALUE
					)
				)
			} else {
				if (currentlyHasModifier) {
					flightAttribute.removeModifier(ATTRIBUTE_MODIFIER_NAME)
				}
			}
		}

	}

	enum class Type(
		val id: String
	) : StringRepresentable {
		INVISIBLE("invisible"),
		FEATHER("feather"),
		BUTTERFLY("butterfly"),
		DEMON("demon"),
		GOLD("gold"),
		BAT("bat")
		;

		val langKey: String = "tooltip.excessive_utilities.angel_ring.type.$id"
		val textureLocation: ResourceLocation = ExcessiveUtilities.modResource("textures/entity/angel_wing/$id.png")

		override fun getSerializedName(): String = id
		fun getStack(): ItemStack = ModItems.ANGEL_RING.withComponent(ModDataComponents.ANGEL_RING_TYPE.get(), this)

		companion object {
			val CODEC: Codec<Type> = StringRepresentable.fromValues { entries.toTypedArray() }
			val STREAM_CODEC: StreamCodec<ByteBuf, Type> = AaronExtraStreamCodecs.enumStreamCodec(Type::class.java)
		}
	}

	class PowerConsumer(
		ringStack: ItemStack,
		player: ServerPlayer
	) : GridPowerContribution.HeldItem(ringStack, player) {

		private val displayStack: ItemStack = ringStack.copy()

		override fun isStillValid(): Boolean {
			if (!player.isAlive || player.isRemoved) {
				removeFlight(player)
				return false
			}

			val curiosInventory = CuriosApi.getCuriosInventory(player).getOrNull()
			val stillHasRing = curiosInventory?.isEquipped(ModItems.ANGEL_RING.get()).isTrue()
			if (!stillHasRing) {
				removeFlight(player)
			}

			return stillHasRing
		}

		override fun getAmount(): Double {
			if (player.hasInfiniteMaterials() || !player.abilities.flying) return 0.0

			return ServerConfig.CONFIG.angelRingGpCost.get()
		}

		override fun getDisplayStack(): ItemStack = displayStack
		override fun getDisplayName(): Component = displayStack.displayName

		override fun getDisplayText(): Component {
			val formattedAmount = GridPowerContribution.formatAmount(getAmount())
			return ModMenuLang.GP.toComponent(formattedAmount)
		}

		private fun removeFlight(player: Player) {
			val attribute = player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT) ?: return
			if (!attribute.hasModifier(ATTRIBUTE_MODIFIER_NAME)) return

			attribute.removeModifier(ATTRIBUTE_MODIFIER_NAME)
			if (!player.mayFly() && player.abilities.flying) {
				player.abilities.flying = false
				player.onUpdateAbilities()
			}
		}

		override fun equals(other: Any?): Boolean {
			if (this === other) return true
			if (other !is PowerConsumer) return false
			if (javaClass != other.javaClass) return false
			return player.uuid == other.player.uuid
		}

		override fun hashCode(): Int {
			var result = javaClass.hashCode()
			result = 31 * result + player.uuid.hashCode()
			return result
		}

	}

}