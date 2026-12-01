package init

import com.sudonano.mod.SudoNano
import net.minecraft.core.BlockPos
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.references.BlockItemId
import net.minecraft.resources.Identifier
import net.minecraft.world.entity.Entity
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks.register
import net.minecraft.world.level.block.SlimeBlock
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState


object Blocks {

    val SULFURIC_SLIME_BLOCK: Block = register(
        create("sulfuric_slime_block"),
        { properties: BlockBehaviour.Properties -> SlimeBlock(properties) },
        BlockBehaviour.Properties.of()
            .sound(SoundType.SLIME_BLOCK)
            .bounceRestitution(1.0f)
            .destroyTime(0.03f)
            .friction(0.01f)
            .jumpFactor(0.86f)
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