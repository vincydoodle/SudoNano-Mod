package com.sudonano.mod.datagen

import init.Blocks
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class SudoNanoBlockLootTableProvider(
    dataOutput: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricBlockLootSubProvider(dataOutput, registryLookup) {

    override fun generate() {
        dropSelf(Blocks.SULFURIC_SLIME_BLOCK)
    }
}
