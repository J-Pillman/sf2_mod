package com.jpillman.sf2.shogun.client.render;

import com.jpillman.sf2.shogun.entity.ShogunEntity;
import com.jpillman.sf2.shogun.entity.ShogunModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;

public class ShogunRenderer extends GeoEntityRenderer<ShogunEntity> {
    public ShogunRenderer(EntityRendererFactory.Context context) {
        super(context, new ShogunModel());
    }   
}