package com.sudonano.mod.datagen

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider
import net.minecraft.core.HolderLookup
import java.util.concurrent.CompletableFuture

class SudoNanoEnglishLangProvider(
    dataOutput: FabricPackOutput,
    registryLookup: CompletableFuture<HolderLookup.Provider>
) : FabricLanguageProvider(dataOutput, "en_us", registryLookup) {

    override fun generateTranslations(
        holderLookup: HolderLookup.Provider,
        translationBuilder: TranslationBuilder
    ) {
        translationBuilder.add("item.sudonano.suspicious_substance", "Sus Stuff")
        translationBuilder.add("block.sudonano.steel_block", "Steel Block")
    }
}
