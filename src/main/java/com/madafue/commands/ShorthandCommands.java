package com.madafue.commands;

import com.madafue.config.ShorthandConfig;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.text.Text;

import java.util.Map;

public class ShorthandCommands {

    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
        dispatcher.register(ClientCommandManager.literal("shorthand")
                .executes(ShorthandCommands::runHelpCommand)
                .then(ClientCommandManager.literal("add")
                .then(ClientCommandManager.argument("alias_name", StringArgumentType.word())
                .then(ClientCommandManager.argument("value", StringArgumentType.word())
                .executes(ShorthandCommands::runAddCommand))))
                .then(ClientCommandManager.literal("remove")
                .then(ClientCommandManager.argument("alias_name", StringArgumentType.word())
                        .executes(ShorthandCommands::runRemoveCommand)))
                .then(ClientCommandManager.literal("list")
                        .executes(ShorthandCommands::runListCommand))
        );

    }

    //Command Logic

    private static int runHelpCommand(CommandContext<FabricClientCommandSource> context) {
        context.getSource().sendFeedback(Text.literal("--- Shorthand Help ---"));
        context.getSource().sendFeedback(Text.literal("/shorthand add <alias> <name> - Adds a new alias."));
        context.getSource().sendFeedback(Text.literal("/shorthand remove <alias> - Removes an alias."));
        context.getSource().sendFeedback(Text.literal("/shorthand list - Shows all your aliases."));
        return 1;
    }

    private static int runAddCommand(CommandContext<FabricClientCommandSource> context) {
        String alias = StringArgumentType.getString(context, "alias_name");
        String value = StringArgumentType.getString(context, "value");

        ShorthandConfig.addAlias(alias, value);

        context.getSource().sendFeedback(Text.literal("Alias set: '" + alias + "' -> '" + value + "'"));
        return 1;
    }

    private static int runRemoveCommand(CommandContext<FabricClientCommandSource> context) {
        String alias = StringArgumentType.getString(context, "alias_name");

        if (ShorthandConfig.removeAlias(alias)) {
            context.getSource().sendFeedback(Text.literal("Alias removed: '" + alias + "'"));
        } else {
            context.getSource().sendError(Text.literal("Error: Alias '" + alias + "' not found."));
        }
        return 1;
    }

    private static int runListCommand(CommandContext<FabricClientCommandSource> context) {
        Map<String, String> aliases = ShorthandConfig.getAliases();

        if (aliases.isEmpty()) {
            context.getSource().sendFeedback(Text.literal("You have no aliases set."));
            return 1;
        }

        context.getSource().sendFeedback(Text.literal("--- Your Aliases ---"));
        for (Map.Entry<String, String> entry : aliases.entrySet()) {
            context.getSource().sendFeedback(Text.literal(entry.getKey() + " -> " + entry.getValue()));
        }
        return 1;
    }

}
