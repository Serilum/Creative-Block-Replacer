package com.serilum.creativeblockreplacer.neoforge.events;

import com.serilum.creativeblockreplacer.events.ReplaceClientEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

public class NeoForgeReplaceClientEvent {
	@SubscribeEvent
	public static void onClientTick(ClientTickEvent.Post e) {
		ReplaceClientEvent.onClientTick();
	}
}
