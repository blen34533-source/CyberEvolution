package com.cyberevolution;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class CyberEvolution implements ModInitializer {

    @Override
    public void onInitialize() {
ModEntities.register();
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

                            player.removeEffect(MobEffects.STRENGTH);
                            player.removeEffect(MobEffects.RESISTANCE);
                            player.removeEffect(MobEffects.SPEED);
                            player.removeEffect(MobEffects.REGENERATION);
                            player.removeEffect(MobEffects.NIGHT_VISION);
                            player.removeEffect(MobEffects.HASTE);

                            switch (race) {
                                case "android" -> player.addEffect(
                                    new MobEffectInstance(
                                        MobEffects.RESISTANCE, -1, 1));
                                case "cyborg" -> player.addEffect(
                                    new MobEffectInstance(
                                        MobEffects.STRENGTH, -1, 1));
                                case "alien" -> player.addEffect(
                                    new MobEffectInstance(
                                        MobEffects.NIGHT_VISION, -1, 0));
                                case "biomech" -> player.addEffect(
                                    new MobEffectInstance(
                                        MobEffects.REGENERATION, -1, 0));
                                case "ancient" -> player.addEffect(
                                    new MobEffectInstance(
                                        MobEffects.HASTE, -1, 2));
                            }

                            player.sendSystemMessage(
                                Component.literal("Race: " + race));

                            return 1;
                        }));
                }

                root.then(Commands.literal("implant")
                    .then(Commands.literal("legs")
                        .executes(context -> {
                            var player = context.getSource()
                                .getPlayerOrException();
                            player.addEffect(new MobEffectInstance(
                                MobEffects.SPEED, -1, 1));
                            player.addTag("implant_legs");
                            return 1;
                        }))
                    .then(Commands.literal("arms")
                        .executes(context -> {
                            var player = context.getSource()
                                .getPlayerOrException();
                            player.addEffect(new MobEffectInstance(
                                MobEffects.STRENGTH, -1, 2));
                            player.addTag("implant_arms");
                            return 1;
                        }))
                    .then(Commands.literal("eyes")
                        .executes(context -> {
                            var player = context.getSource()
                                .getPlayerOrException();
                            player.addEffect(new MobEffectInstance(
                                MobEffects.NIGHT_VISION, -1, 0));
                            player.addTag("implant_eyes");
                            return 1;
                        })));

                dispatcher.register(root);
            }
        );
    }
}
