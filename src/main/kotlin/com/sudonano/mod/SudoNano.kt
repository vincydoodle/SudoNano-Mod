package com.sudonano.mod

import init.Blocks
import init.Items
import init.Tabs
import net.fabricmc.api.ModInitializer
import net.minecraft.resources.Identifier
import org.slf4j.LoggerFactory

object SudoNano : ModInitializer {
	const val MOD_ID: String = "sudonano"

	private val LOGGER = LoggerFactory.getLogger(MOD_ID)

	override fun onInitialize() {
		Items.initialize()
		Tabs.initialize()
		Blocks.initialize()

		LOGGER.info("SudoNano is initialized")
	}

	fun id(path: String): Identifier
		= Identifier.fromNamespaceAndPath(MOD_ID, path)
}
