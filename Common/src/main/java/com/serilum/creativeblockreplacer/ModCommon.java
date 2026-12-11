package com.serilum.creativeblockreplacer;

import com.mojang.blaze3d.platform.InputConstants;
import com.serilum.collective.services.Services;
import com.serilum.creativeblockreplacer.config.ConfigHandler;
import com.serilum.creativeblockreplacer.data.ConstantsClient;
import com.serilum.creativeblockreplacer.networking.PacketRegistration;

public class ModCommon {

	public static void init() {
		registerPackets();

		ConfigHandler.initConfig();
		load();
	}

	private static void load() {

	}

	public static void registerPackets() {
		new PacketRegistration().init();
	}

	public static void registerHotkeys() {
		if (!Services.MODLOADER.isClientSide()) {
			return;
		}

		ConstantsClient.toggleReplacingModeKey = Services.REGISTERKEYMAPPING.registerKeyMapping("collective.creativeblockreplacer.key.togglereplacingmode", InputConstants.KEY_I, "key.categories.misc");
	}
}
