package com.cyberevolution;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class CyberEvolution implements ModInitializer {

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess, environment) -> {
                var root = Commands.literal("cyber");

                String[] races = {
                    "human", "android", "cyborg",
                    "alien", "biomech", "ancient"
                };

                for (String race : races) {
                    root.then(Commands.literal(race)
                        .executes(context -> {
                            var player = context.getSource()
                                .getPlayerOrException();

                            for (String old : races) {
                                player.removeTag("cyber_" + old);
                            }

                            player.addTag("cyber_" + race);
                            player.sendSystemMessage(
                                Component.literal("Race: " + race)
                            );
                            return 1;
                        }));
                }

                dispatcher.register(root);
            }
        );
    }
}
