package com.serilum.creativeblockreplacer.networking.packets;

import com.natamus.collective.implementations.networking.data.PacketContext;
import com.natamus.collective.implementations.networking.data.Side;
import com.serilum.creativeblockreplacer.util.Reference;
import com.serilum.creativeblockreplacer.util.Util;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public class ToServerToggleReplacingModePacket {
	public static final ResourceLocation CHANNEL = ResourceLocation.fromNamespaceAndPath(Reference.MOD_ID, "to_server_toggle_replacing_mode_packet");

	public ToServerToggleReplacingModePacket() {
	}

	public static ToServerToggleReplacingModePacket decode(FriendlyByteBuf buf) {
		return new ToServerToggleReplacingModePacket();
	}

	public void encode(FriendlyByteBuf buf) {
	}

	public static void handle(PacketContext<ToServerToggleReplacingModePacket> ctx) {
		if (ctx.side().equals(Side.SERVER)) {
			ServerPlayer serverPlayer = (ServerPlayer)ctx.sender();
			if (!serverPlayer.isCreative()) {
				return;
			}

			Util.toggleReplacingMode(serverPlayer);
		}
	}
}
