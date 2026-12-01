package init

import com.mojang.serialization.Codec
import com.sudonano.mod.SudoNano
import net.minecraft.ChatFormatting
import net.minecraft.core.Registry
import net.minecraft.core.component.DataComponentGetter
import net.minecraft.core.component.DataComponentType
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.network.chat.Component
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.resources.ResourceKey
import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.item.component.Consumables
import net.minecraft.world.item.component.TooltipDisplay
import net.minecraft.world.item.component.TooltipProvider
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders
import java.util.function.Consumer

object Items {
    val SULFURIC_SLIME: Item = register(
            create("sulfuric_slime"),
            ::Item,
            Item.Properties()
        )

    val PURIFIED_SULFUR: Item = register(
        create("purified_sulfur"),
        ::Item,
        Item.Properties()
            .cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_SMALL)
    )

    //region Functions

    private fun create(name: String): ResourceKey<Item> {
        return ResourceKey.create(Registries.ITEM, SudoNano.id(name))
    }

    private fun register(
        itemKey: ResourceKey<Item>,
        itemFactory: (Item.Properties) -> Item,
        settings: Item.Properties
    ): Item {
        val item = itemFactory(settings.setId(itemKey))
        return Registry.register(BuiltInRegistries.ITEM, itemKey, item)
    }

    fun initialize() {
    }
    //endregion
}
