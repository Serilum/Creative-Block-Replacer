package com.serilum.creativeblockreplacer.networking.packets;

import com.natamus.collective.implementations.networking.data.PacketContext;
import com.natamus.collective.implementations.networking.data.Side;
import com.serilum.creativeblockreplacer.util.Reference;
import com.serilum.creativeblockreplacer.util.Util;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public class ToServerAnnounceModIsInstalledPacket {
	public static final ResourceLocation CHANNEL = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "to_server_announce_mod_is_installed_packet");

	public ToServerAnnounceModIsInstalledPacket() {
	}

	public static ToServerAnnounceModIsInstalledPacket decode(FriendlyByteBuf buf) {
		return new ToServerAnnounceModIsInstalledPacket();
	}

	public void encode(FriendlyByteBuf buf) {
	}

	public static void handle(PacketContext<ToServerAnnounceModIsInstalledPacket> ctx) {
		if (ctx.side().equals(Side.SERVER)) {
			Util.setHasModOnClient(ctx.sender(), true);
		}
	}
}
