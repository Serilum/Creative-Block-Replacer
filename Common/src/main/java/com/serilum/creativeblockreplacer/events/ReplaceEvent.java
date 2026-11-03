package com.serilum.creativeblockreplacer.events;

import com.serilum.creativeblockreplacer.util.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.HashMap;
import java.util.Map;

public class ReplaceEvent {
	private static final Map<String, Integer> sneakTotal = new HashMap<>();
	private static final Map<String, Integer> sneakCurrent = new HashMap<>();
	private static final Map<String, BlockPos> lastPos = new HashMap<>();

	public static void onPlayerLoggedIn(Player player) {
		Util.setHasModOnClient(player, false);
	}

	public static void onPlayerTick(ServerLevel level, ServerPlayer player) {
		if (!Util.canToggleWithTripleSneak(player)) {
			return;
		}

		if (!player.isCreative()) {
			return;
		}

		String playerName = player.getName().getString();
		BlockPos playerPos = player.blockPosition();
		if (lastPos.containsKey(playerName)) {
			if (sneakTotal.containsKey(playerName)) {
				if (!lastPos.get(playerName).equals(playerPos)) {
					sneakTotal.remove(playerName);
					sneakCurrent.remove(playerName);
				}
			}
		}
		lastPos.put(playerName, playerPos);

		if (player.isShiftKeyDown()) {
			if (sneakCurrent.containsKey(playerName)) {
				return;
			}
			int totalSneak = 0;
			if (sneakTotal.containsKey(playerName)) {
				totalSneak = sneakTotal.get(playerName);
			}
			sneakTotal.put(playerName, totalSneak+1);
			sneakCurrent.put(playerName, totalSneak+1);
			return;
		}

		if (!sneakCurrent.containsKey(playerName)) {
			return;
		}

		int current = sneakCurrent.get(playerName);
		if (current > 2) {
			sneakTotal.put(playerName, 0);
			sneakCurrent.remove(playerName);

			Util.toggleReplacingMode(player);
			return;
		}
		sneakCurrent.remove(playerName);
	}

	public static boolean onBlockClick(Level level, Player player, InteractionHand hand, BlockPos pos, BlockHitResult hitVec) {
		if (level.isClientSide()) {
			return true;
		}

		if (!hand.equals(InteractionHand.MAIN_HAND)) {
			return true;
		}

		if (!player.isCreative()) {
			return true;
		}

		if (!Util.isReplacing(player)) {
			return true;
		}

		BlockState replacementState = Util.getReplacementState(player, hand, hitVec, level.getBlockState(pos));
		level.setBlockAndUpdate(pos, replacementState);
		return false;
	}
}
