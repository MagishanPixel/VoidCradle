package io.github.magishanpixel.void_cradle.client.renderer.item;

import io.github.magishanpixel.void_cradle.client.model.VoidItemModel;
import io.github.magishanpixel.void_cradle.item.VoidItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class VoidItemRenderer extends GeoItemRenderer<VoidItem> {
    public VoidItemRenderer() {
        super(new VoidItemModel());
    }
}
