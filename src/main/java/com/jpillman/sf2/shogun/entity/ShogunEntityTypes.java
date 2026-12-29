package com.jpillman.sf2.shogun.entity;

import com.jpillman.sf2.shogun.Sf2shogun;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ShogunEntityTypes {
    public static final EntityType<ShogunEntity> SHOGUN = 
        Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(Sf2shogun.MOD_ID, "shogun"),
            EntityType.Builder.create(
                ShogunEntity::new,
                SpawnGroup.MONSTER
        )
        .dimensions(0.8f, 2.0f)
        .build("shogun")
    );
}
