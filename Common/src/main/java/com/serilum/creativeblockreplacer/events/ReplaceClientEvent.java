package com.serilum.creativeblockreplacer.events;

import com.serilum.collective.functions.KeyMappingFunctions;
import com.serilum.collective.implementations.networking.api.Dispatcher;
import com.serilum.creativeblockreplacer.data.ConstantsClient;
import com.serilum.creativeblockreplacer.data.VariablesClient;
import com.serilum.creativeblockreplacer.networking.packets.ToServerAnnounceModIsInstalledPacket;
import com.serilum.creativeblockreplacer.networking.packets.ToServerToggleReplacingModePacket;
import net.minecraft.client.Minecraft;

public class ReplaceClientEvent {
	public static void onClientTick() {
		Minecraft mc = Minecraft.getInstance();
		if (mc.player == null) {
			VariablesClient.announcedModToServer = false;
			return;
		}

		if (!VariablesClient.announcedModToServer && mc.getConnection() != null) {
			VariablesClient.announcedModToServer = true;
			Dispatcher.sendToServer(new ToServerAnnounceModIsInstalledPacket());
		}

		if (ConstantsClient.toggleReplacingModeKey == null) {
			return;
		}

		if (KeyMappingFunctions.consumePress(ConstantsClient.toggleReplacingModeKey)) {
			Dispatcher.sendToServer(new ToServerToggleReplacingModePacket());
		}
	}
}
