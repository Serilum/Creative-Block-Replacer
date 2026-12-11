package com.serilum.creativeblockreplacer.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.creativeblockreplacer.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<>();

	@Entry public static boolean tripleSneakWithoutClientMod = true;
	@Entry public static boolean tripleSneakWithClientMod = false;

	public static void initConfig() {
		configMetaData.put("tripleSneakWithoutClientMod", Arrays.asList(
			"Whether players without the mod on their client can toggle block replacing mode by sneaking three times while standing still."
		));
		configMetaData.put("tripleSneakWithClientMod", Arrays.asList(
			"Whether players with the mod on their client can toggle block replacing mode by sneaking three times, next to the keybind."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}
