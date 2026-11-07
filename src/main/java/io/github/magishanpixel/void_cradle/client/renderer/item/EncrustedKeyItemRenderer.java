package io.github.magishanpixel.void_cradle.client.renderer.item;

import io.github.magishanpixel.void_cradle.client.model.EncrustedKeyItemModel;
import io.github.magishanpixel.void_cradle.item.EncrustedKeyItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class EncrustedKeyItemRenderer extends GeoItemRenderer<EncrustedKeyItem> {
    public EncrustedKeyItemRenderer() {
        super(new EncrustedKeyItemModel());
    }
}
