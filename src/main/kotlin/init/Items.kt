package init

import com.sudonano.mod.SudoNano
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.ResourceKey
import net.minecraft.world.effect.MobEffect
import net.minecraft.world.effect.MobEffectInstance
import net.minecraft.world.effect.MobEffects
import net.minecraft.world.food.FoodProperties
import net.minecraft.world.item.Item
import net.minecraft.world.item.component.Consumables
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect

object Items {

    //region Items

    val SUSPICIOUS_SUBSTANCE: Item = register(
        create("suspicious_substance"),
        ::Item,
        Item.Properties().food(
            FoodProperties.Builder()
                .nutrition(2)
                .saturationModifier(0.1f)
                .alwaysEdible()
                .build(),
            Consumables.defaultFood()
                .onConsume(
                    ApplyStatusEffectsConsumeEffect(
                        MobEffectInstance(MobEffects.POISON, 8 * 20, 2),
                        1.0f
                    )
                )
                .build()
        )
    )


    val DUSTY_SUBSTANCE: Item = register(
        create("dusty_substance"),
        ::Item,
        Item.Properties()
    )
    //endregion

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
