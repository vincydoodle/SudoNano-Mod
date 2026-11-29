package init

import com.sudonano.mod.SudoNano
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.references.BlockItemId
import net.minecraft.resources.Identifier
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks.register
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour


object Blocks {

    val STEEL_BLOCK: Block = register(
        create("steel_block"),
        { properties: BlockBehaviour.Properties? -> Block(properties!!) },
        BlockBehaviour.Properties.of().sound(SoundType.BONE_BLOCK)
    )

    //region Functions
    private fun create(name: String): BlockItemId {
        val id: Identifier = SudoNano.id(name)
        return  BlockItemId.create(id, id)
    }

    private fun register(
        id: BlockItemId,
        blockFactory: (BlockBehaviour.Properties) -> Block,
        properties: BlockBehaviour.Properties
    ): Block {
        // Create the block instance
        val block = register(id.block(), blockFactory, properties)

        // Create the block item instance
        val blockItem = BlockItem(block, Item.Properties().useBlockDescriptionPrefix().setId(id.item()))
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem)

        return block
    }

    fun initialize() {
    }

    //endregion
}