package com.cyberevolution;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.monster.Zombie;

public class ModEntities {

    public static final ResourceKey<EntityType<?>> CYBORG_KEY =
        ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(
                "cyber_evolution", "cyborg"
            )
        );

    public static final EntityType<Zombie> CYBORG =
        Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            CYBORG_KEY,
            EntityType.Builder.of(
                Zombie::new, MobCategory.MONSTER
            ).sized(0.6F, 1.95F).build(CYBORG_KEY)
        );

    public static void register() {
        FabricDefaultAttributeRegistry.register(
            CYBORG, Zombie.createAttributes()
        );
    }
}
