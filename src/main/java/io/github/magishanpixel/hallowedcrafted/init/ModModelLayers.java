package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.client.model.CorpseLilyModel;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
public class ModModelLayers {
    public static final ModelLayerLocation CORPSE_LILY = of("corpse_lily");

    private static ModelLayerLocation of(String name) {
        return new ModelLayerLocation(MGNConstants.newId(name), "main");
    }

    @SubscribeEvent
    public static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(CORPSE_LILY, CorpseLilyModel::createBodyLayer);
    }
}
