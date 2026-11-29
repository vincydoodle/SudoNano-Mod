package init

import com.sudonano.mod.SudoNano.MOD_ID
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.tags.TagKey
import net.minecraft.world.item.Item
import net.minecraft.world.item.ToolMaterial
import net.minecraft.world.level.block.Block

object Tiers {
    val INCORRECT_FOR_CUSTOM_TOOL: TagKey<Block> = TagKey.create(
        Registries.BLOCK,
        Identifier.fromNamespaceAndPath(MOD_ID, "incorrect_for_custom_tool")
    )

    val REPAIRS_CUSTOM_TOOL: TagKey<Item> = TagKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MOD_ID, "repairs_custom_tool")
    )

    val CUSTOM_TIER = ToolMaterial(
        INCORRECT_FOR_CUSTOM_TOOL, // Blocks this tier cannot mine
        455,                       // Durability (Iron is 250, Diamond is 1561)
        6.5f,                      // Mining speed
        2.0f,                      // Attack damage bonus
        15,                        // Enchantability
        REPAIRS_CUSTOM_TOOL        // Items used to repair in an anvil
    )
}
