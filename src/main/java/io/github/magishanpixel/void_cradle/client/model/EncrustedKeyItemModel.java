package io.github.magishanpixel.void_cradle.client.model;

import io.github.magishanpixel.void_cradle.item.EncrustedKeyItem;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EncrustedKeyItemModel extends GeoModel<EncrustedKeyItem> {
    private static final ResourceLocation TEX = MGNConstants.newId("textures/item/encrusted_key.png");
    private static final ResourceLocation MODEL = MGNConstants.newId("geo/item/encrusted_key.geo.json");

    @Override
    public ResourceLocation getModelResource(EncrustedKeyItem animatable) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(EncrustedKeyItem animatable) {
        return TEX;
    }

    @Override
    public ResourceLocation getAnimationResource(EncrustedKeyItem animatable) {
        return null;
    }
}
