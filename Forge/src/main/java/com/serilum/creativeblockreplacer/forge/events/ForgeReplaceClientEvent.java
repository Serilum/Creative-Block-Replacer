package com.serilum.creativeblockreplacer.forge.events;

import com.serilum.creativeblockreplacer.events.ReplaceClientEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;

import java.lang.invoke.MethodHandles;

public class ForgeReplaceClientEvent {
	public static void registerEventsInBus() {
		// BusGroup.DEFAULT.register(MethodHandles.lookup(), ForgeReplaceClientEvent.class);

		TickEvent.ClientTickEvent.Post.BUS.addListener(ForgeReplaceClientEvent::onClientTick);
	}

	@SubscribeEvent
	public static void onClientTick(TickEvent.ClientTickEvent.Post e) {
		ReplaceClientEvent.onClientTick();
	}
}
