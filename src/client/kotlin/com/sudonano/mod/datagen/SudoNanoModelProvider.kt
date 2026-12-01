package com.sudonano.mod.datagen

import init.Blocks
import init.Items
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.minecraft.client.data.models.BlockModelGenerators
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates


class SudoNanoModelProvider(output: FabricPackOutput) : FabricModelProvider(output) {
    override fun generateBlockStateModels(blockStateModelGenerator: BlockModelGenerators) {
        blockStateModelGenerator.createTrivialCube(Blocks.SULFURIC_SLIME_BLOCK)
    }

    override fun generateItemModels(itemModelGenerator: ItemModelGenerators) {
        itemModelGenerator.generateFlatItem(Items.SULFURIC_SLIME, ModelTemplates.FLAT_ITEM)
        itemModelGenerator.generateFlatItem(Items.PURIFIED_SULFUR, ModelTemplates.FLAT_ITEM)
    }

    override fun getName(): String {
        return "SudoNanoModelProvider"
    }
}