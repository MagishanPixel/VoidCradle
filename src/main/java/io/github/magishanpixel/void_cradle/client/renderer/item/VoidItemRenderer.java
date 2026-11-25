package io.github.magishanpixel.void_cradle.client.renderer.item;

import io.github.magishanpixel.void_cradle.client.model.VoidItemModel;
import io.github.magishanpixel.void_cradle.item.VoidItem;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class VoidItemRenderer extends GeoItemRenderer<VoidItem> {
    public VoidItemRenderer() {
        super(new VoidItemModel());
    }

    @Override
    public @Nullable RenderType getRenderType(VoidItem animatable, ResourceLocation texture, @Nullable MultiBufferSource bufferSource, float partialTick) {
        return RenderType.entityCutout(texture);
    }
}
