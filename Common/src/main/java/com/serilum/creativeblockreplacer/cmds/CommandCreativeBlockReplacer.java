package com.serilum.creativeblockreplacer.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.serilum.collective.functions.MessageFunctions;
import com.serilum.creativeblockreplacer.util.Reference;
import com.serilum.creativeblockreplacer.util.Util;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

public class CommandCreativeBlockReplacer {
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(getCommand("creativeblockreplacer"));
		dispatcher.register(getCommand("cbr"));
	}

	private static LiteralArgumentBuilder<CommandSourceStack> getCommand(String commandName) {
		return Commands.literal(commandName)
			.executes((command) -> {
				showUsage(command.getSource(), commandName);
				return 1;
			})
			.then(Commands.literal("usage")
			.executes((command) -> {
				showUsage(command.getSource(), commandName);
				return 1;
			}))
			.then(Commands.literal("toggle")
			.executes((command) -> {
				ServerPlayer player = getCreativePlayer(command.getSource());
				if (player == null) {
					return 0;
				}

				Util.toggleReplacingMode(player);
				return 1;
			}))
			.then(Commands.literal("enable")
			.executes((command) -> {
				ServerPlayer player = getCreativePlayer(command.getSource());
				if (player == null) {
					return 0;
				}

				Util.setReplacingMode(player, true);
				return 1;
			}))
			.then(Commands.literal("disable")
			.executes((command) -> {
				ServerPlayer player = getCreativePlayer(command.getSource());
				if (player == null) {
					return 0;
				}

				Util.setReplacingMode(player, false);
				return 1;
			}));
	}

	private static ServerPlayer getCreativePlayer(CommandSourceStack source) {
		ServerPlayer player = source.getPlayer();
		if (player == null) {
			MessageFunctions.sendTranslatableMessage(source, "collective.shared.message.playeronly", ChatFormatting.RED);
			return null;
		}

		if (!player.isCreative()) {
			MessageFunctions.sendTranslatableMessage(source, "collective.creativeblockreplacer.message.onlyincreativemode", ChatFormatting.RED);
			return null;
		}

		return player;
	}

	private static void showUsage(CommandSourceStack source, String commandName) {
		MessageFunctions.sendCommandUsageHeader(source, Reference.NAME);
		MessageFunctions.sendCommandUsageLine(source, commandName + " usage", "collective.shared.message.showmessage");
		MessageFunctions.sendCommandUsageLine(source, commandName + " toggle", "collective.creativeblockreplacer.message.togglesmode");
		MessageFunctions.sendCommandUsageLine(source, commandName + " enable", "collective.creativeblockreplacer.message.enablesmode");
		MessageFunctions.sendCommandUsageLine(source, commandName + " disable", "collective.creativeblockreplacer.message.disablesmode");
	}
}
