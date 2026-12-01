package init

import com.sudonano.mod.SudoNano
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.network.chat.Component
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack


object Tabs {
    val CUSTOM_CREATIVE_TAB_KEY: ResourceKey<CreativeModeTab> = ResourceKey.create(
        BuiltInRegistries.CREATIVE_MODE_TAB.key(),
        SudoNano.id("creative_tab")
    )

    val CUSTOM_CREATIVE_TAB: CreativeModeTab = FabricCreativeModeTab.builder()
        .icon { ItemStack(Items.PURIFIED_SULFUR) }
        .title(Component.translatable("creativeTab.sudonano"))
        .displayItems { params, output ->
            output.accept(Items.SULFURIC_SLIME)
            output.accept(Items.PURIFIED_SULFUR)
            output.accept(Blocks.SULFURIC_SLIME_BLOCK.asItem());
        }
        .build()

    fun initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB)
    }

}
