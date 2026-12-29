package com.jpillman.sf2.shogun.client;

import javax.swing.text.html.parser.Entity;

import com.jpillman.sf2.shogun.client.render.ShogunRenderer;
import com.jpillman.sf2.shogun.entity.ShogunEntityTypes;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

import com.jpillman.sf2.shogun.entity.ShogunEntityTypes;
import com.jpillman.sf2.shogun.client.render.ShogunRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class Sf2shogunClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		EntityRendererRegistry.register(
			ShogunEntityTypes.SHOGUN,
			ShogunRenderer::new 
		);
	}
}