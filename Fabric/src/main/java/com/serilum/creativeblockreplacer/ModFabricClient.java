package com.serilum.creativeblockreplacer;

import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.creativeblockreplacer.events.ReplaceClientEvent;
import com.serilum.creativeblockreplacer.util.Reference;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public class ModFabricClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		ModCommon.registerPackets();

		ModCommon.registerHotkeys();

		registerEvents();
	}

	private void registerEvents() {
		ClientTickEvents.END_CLIENT_TICK.register((Minecraft mc) -> {
			ReplaceClientEvent.onClientTick();
		});
	}
}
