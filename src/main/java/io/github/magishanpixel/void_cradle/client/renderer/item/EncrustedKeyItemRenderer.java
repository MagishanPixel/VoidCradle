package io.github.magishanpixel.void_cradle.client.renderer.item;

import io.github.magishanpixel.void_cradle.client.model.EncrustedKeyItemModel;
import io.github.magishanpixel.void_cradle.item.EncrustedKeyItem;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EncrustedKeyItemRenderer extends GeoItemRenderer<EncrustedKeyItem> {
    public EncrustedKeyItemRenderer() {
        super(new EncrustedKeyItemModel());
    }

    @Override
    public @Nullable RenderType getRenderType(EncrustedKeyItem animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutout(texture);
    }
}
