package com.serilum.creativeblockreplacer;

import com.serilum.collective.check.RegisterMod;
import com.serilum.collective.check.ShouldLoadCheck;
import com.serilum.collective.fabric.callbacks.CollectiveBlockEvents;
import com.serilum.collective.fabric.callbacks.CollectivePlayerEvents;
import com.serilum.creativeblockreplacer.cmds.CommandCreativeBlockReplacer;
import com.serilum.creativeblockreplacer.events.ReplaceEvent;
import com.serilum.creativeblockreplacer.util.Reference;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

public class ModFabric implements ModInitializer {
	
	@Override
	public void onInitialize() {
		if (!ShouldLoadCheck.shouldLoad(Reference.MOD_ID)) {
			return;
		}

		setGlobalConstants();
		ModCommon.init();

		loadEvents();

		RegisterMod.register(Reference.NAME, Reference.MOD_ID, Reference.VERSION, Reference.ACCEPTED_VERSIONS);
	}

	private void loadEvents() {
		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			CommandCreativeBlockReplacer.register(dispatcher);
		});

		CollectivePlayerEvents.PLAYER_LOGGED_IN.register((Level world, Player player) -> {
			ReplaceEvent.onPlayerLoggedIn(player);
		});

		CollectivePlayerEvents.PLAYER_TICK.register((ServerLevel level, ServerPlayer player) -> {
			ReplaceEvent.onPlayerTick(level, player);
		});

		CollectiveBlockEvents.BLOCK_RIGHT_CLICK.register((Level level, Player player, InteractionHand hand, BlockPos pos, BlockHitResult hitVec) -> {
			return ReplaceEvent.onBlockClick(level, player, hand, pos, hitVec);
		});
	}

	private static void setGlobalConstants() {

	}
}
