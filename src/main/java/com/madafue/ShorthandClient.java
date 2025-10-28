package com.madafue;

import com.madafue.commands.ShorthandCommands;
import com.madafue.config.ShorthandConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;

import java.util.Map;

public class ShorthandClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ShorthandConfig.load();
        ClientCommandRegistrationCallback.EVENT.register(ShorthandCommands::register);

        ClientSendMessageEvents.MODIFY_CHAT.register((message) -> {
            String modifiedMessage = message;
            for (Map.Entry<String, String> entry : ShorthandConfig.getAliases().entrySet()) {
                String regex = "(?i)\\b" + entry.getKey() + "\\b";
                modifiedMessage = modifiedMessage.replaceAll(regex, entry.getValue());
            }
            return modifiedMessage;
        });

        ClientSendMessageEvents.MODIFY_COMMAND.register((command) -> {
            String modifiedCommand = command;
            for (Map.Entry<String, String> entry : ShorthandConfig.getAliases().entrySet()) {
                String regex = "(?i)\\b" + entry.getKey() + "\\b";
                modifiedCommand = modifiedCommand.replaceAll(regex, entry.getValue());
            }
            return modifiedCommand;
        });
    }
}
