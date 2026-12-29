package com.jpillman.sf2.shogun;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jpillman.sf2.shogun.entity.ShogunEntity;
import com.jpillman.sf2.shogun.entity.ShogunEntityTypes;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class Sf2shogun implements ModInitializer {
	public static final String MOD_ID = "sf2shogun";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		FabricDefaultAttributeRegistry.register(
				ShogunEntityTypes.SHOGUN, 
				ShogunEntity.createShogunAttributes()
		);
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
