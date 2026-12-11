package com.serilum.aprilfools.cmds;

import com.mojang.brigadier.CommandDispatcher;
import com.serilum.aprilfools.mixin.WanderingTraderSpawnerInvoker;
import com.serilum.collective.functions.MessageFunctions;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.npc.wanderingtrader.WanderingTraderSpawner;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class CommandAprilFools {
	public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
		dispatcher.register(Commands.literal("aprilfools").requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_ADMINS))
			.then(Commands.literal("wandering-trader")
			.executes((command) -> {
				CommandSourceStack source = command.getSource();
				Player player = source.getPlayer();
				if (player == null) {
					MessageFunctions.sendTranslatableMessage(source, "collective.shared.message.playeronly", ChatFormatting.RED);
					return 0;
				}

				Level level = player.level();

				if (level.isClientSide()) {
					return 0;
				}

				WanderingTraderSpawner wanderingTraderSpawner = new WanderingTraderSpawner(level.getServer().getDataStorage());
				if (((WanderingTraderSpawnerInvoker)wanderingTraderSpawner).invokeSpawn((ServerLevel)level)) {
					MessageFunctions.sendTranslatableMessage(player, "collective.shared.message.wanderingtraderspawnsuccesful", ChatFormatting.DARK_GREEN);
				}
				else {
					MessageFunctions.sendTranslatableMessage(player, "collective.shared.message.wanderingtraderspawnfailed", ChatFormatting.RED);
				}

				return 1;
			}))
		);
	}
}
