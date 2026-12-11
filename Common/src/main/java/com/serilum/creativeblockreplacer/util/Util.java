package com.serilum.creativeblockreplacer.util;

import com.serilum.collective.functions.BlockFunctions;
import com.serilum.collective.functions.MessageFunctions;
import com.serilum.creativeblockreplacer.config.ConfigHandler;
import com.serilum.creativeblockreplacer.data.Variables;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class Util {
	public static boolean isReplacing(Player player) {
		return Variables.replacingPlayers.contains(player.getName().getString());
	}

	public static boolean hasModOnClient(Player player) {
		return player.entityTags().contains(Reference.MOD_ID + ".hasclientmod");
	}

	public static void setHasModOnClient(Player player, boolean hasModOnClient) {
		if (hasModOnClient) {
			player.addTag(Reference.MOD_ID + ".hasclientmod");
		}
		else {
			player.removeTag(Reference.MOD_ID + ".hasclientmod");
		}
	}

	public static boolean canToggleWithTripleSneak(Player player) {
		if (hasModOnClient(player)) {
			return ConfigHandler.tripleSneakWithClientMod;
		}
		return ConfigHandler.tripleSneakWithoutClientMod;
	}

	public static void toggleReplacingMode(ServerPlayer player) {
		setReplacingMode(player, !isReplacing(player));
	}

	public static void setReplacingMode(ServerPlayer player, boolean replacing) {
		String playerName = player.getName().getString();
		if (replacing) {
			Variables.replacingPlayers.add(playerName);
			MessageFunctions.sendTranslatableMessage(player, "collective.creativeblockreplacer.message.replacingmodeenabled", ChatFormatting.DARK_GREEN);
		}
		else {
			Variables.replacingPlayers.remove(playerName);
			MessageFunctions.sendTranslatableMessage(player, "collective.creativeblockreplacer.message.replacingmodedisabled", ChatFormatting.YELLOW);
		}
	}

	public static BlockState getReplacementState(Player player, InteractionHand hand, BlockHitResult hitVec, BlockState replacedState) {
		ItemStack itemStack = player.getItemInHand(hand);
		Block newBlock = Block.byItem(itemStack.getItem());

		BlockState placementState = newBlock.getStateForPlacement(new BlockPlaceContext(player, hand, itemStack, hitVec));
		if (placementState == null) {
			placementState = newBlock.defaultBlockState();
		}

		return BlockFunctions.withSharedPropertiesOf(placementState, replacedState);
	}
}
