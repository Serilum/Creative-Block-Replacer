package com.serilum.creativeblockreplacer.networking;

import com.natamus.collective.implementations.networking.api.Network;
import com.serilum.creativeblockreplacer.networking.packets.ToServerAnnounceModIsInstalledPacket;
import com.serilum.creativeblockreplacer.networking.packets.ToServerToggleReplacingModePacket;

public class PacketRegistration {

	public void init() {
		initServerPackets();
	}

	private void initServerPackets() {
		Network.registerPacket(ToServerAnnounceModIsInstalledPacket.CHANNEL, ToServerAnnounceModIsInstalledPacket.class, ToServerAnnounceModIsInstalledPacket::encode, ToServerAnnounceModIsInstalledPacket::decode, ToServerAnnounceModIsInstalledPacket::handle);
		Network.registerPacket(ToServerToggleReplacingModePacket.CHANNEL, ToServerToggleReplacingModePacket.class, ToServerToggleReplacingModePacket::encode, ToServerToggleReplacingModePacket::decode, ToServerToggleReplacingModePacket::handle);
	}
}
