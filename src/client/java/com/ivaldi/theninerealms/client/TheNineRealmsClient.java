package com.ivaldi.theninerealms.client;

import com.ivaldi.theninerealms.client.entity.DraugrRenderer;
import com.ivaldi.theninerealms.entity.ModEntities;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class TheNineRealmsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Renderizado de entidades (solo existe en el cliente)
		EntityRendererRegistry.register(ModEntities.FIRE_DRAUGR, DraugrRenderer::new);
	}
}
