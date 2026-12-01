package com.sudonano.mod.datagen

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator


class SudoNanoDataGenerator : DataGeneratorEntrypoint {
    override fun onInitializeDataGenerator(fabricDataGenerator: FabricDataGenerator) {
        val pack: FabricDataGenerator.Pack = fabricDataGenerator.createPack()
        pack.addProvider(::SudoNanoEnglishLangProvider)
        pack.addProvider(::SudoNanoModelProvider)
        pack.addProvider(::SudoNanoBlockLootTableProvider)
    }
}