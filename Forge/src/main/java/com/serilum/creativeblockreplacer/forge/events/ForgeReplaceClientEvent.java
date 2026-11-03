package com.serilum.creativeblockreplacer.forge.events;

import com.serilum.creativeblockreplacer.events.ReplaceClientEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ForgeReplaceClientEvent {
	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent e) {
		if (!e.phase.equals(TickEvent.Phase.END)) {
			return;
		}

		ReplaceClientEvent.onClientTick();
	}
}
