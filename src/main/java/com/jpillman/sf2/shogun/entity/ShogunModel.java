package com.jpillman.sf2.shogun.entity;

import software.bernie.geckolib.model.GeoModel;
import com.jpillman.sf2.shogun.entity.ShogunEntity;

import net.minecraft.util.Identifier;

public class ShogunModel extends GeoModel<ShogunEntity> {
    @Override
    public Identifier getModelResource(ShogunEntity animatable) {
        return Identifier.of("sf2shogun", "geo/shogun.geo.json");
    }

    @Override
    public Identifier getTextureResource(ShogunEntity animatable) {
        return Identifier.of("sf2shogun", "textures/entity/shogun.png");
    }

    @Override
    public Identifier getAnimationResource(ShogunEntity animatable) {
        return Identifier.of("sf2shogun", "animations/shogun.animation.json");
    }
}