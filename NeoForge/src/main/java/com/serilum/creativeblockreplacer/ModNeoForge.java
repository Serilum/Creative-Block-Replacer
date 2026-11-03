package com.serilum.creativeblockreplacer;

import com.natamus.collective.check.RegisterMod;
import com.natamus.collective.check.ShouldLoadCheck;
import com.serilum.creativeblockreplacer.neoforge.config.IntegrateNeoForgeConfig;
import com.serilum.creativeblockreplacer.neoforge.events.NeoForgeReplaceClientEvent;
import com.serilum.creativeblockreplacer.neoforge.events.NeoForgeReplaceEvent;
import com.serilum.creativeblockreplacer.util.Reference;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;

@Mod(Reference.MOD_ID)
public class ModNeoForge {
	
	public ModNeoForge(IEventBus modEventBus) {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		modEventBus.addListener(this::loadComplete);
		ModCommon.registerHotkeys();

		setGlobalConstants();
		ModCommon.init();

		IntegrateNeoForgeConfig.registerScreen(ModLoadingContext.get());

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void loadComplete(final FMLLoadCompleteEvent event) {
		if (FMLEnvironment.getDist().equals(Dist.CLIENT)) {
			NeoForge.EVENT_BUS.register(NeoForgeReplaceClientEvent.class);
		}

		NeoForge.EVENT_BUS.register(NeoForgeReplaceEvent.class);
	}

	private static void setGlobalConstants() {

	}
}