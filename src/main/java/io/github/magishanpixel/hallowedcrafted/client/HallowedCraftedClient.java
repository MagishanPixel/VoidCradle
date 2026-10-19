package io.github.magishanpixel.hallowedcrafted.client;

import io.github.magishanpixel.hallowedcrafted.client.renderer.entity.StainedScimitarEntityRenderer;
import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import io.github.magishanpixel.hallowedcrafted.init.ModDataComponents;
import io.github.magishanpixel.hallowedcrafted.init.ModEntities;
import io.github.magishanpixel.hallowedcrafted.init.ModItems;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.tags.EntityTypeTags;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RenderLivingEvent;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
@Mod(value = MGNConstants.MOD_ID, dist = Dist.CLIENT)
public class HallowedCraftedClient {
    public HallowedCraftedClient(IEventBus modEventBus) {

    }

    @SubscribeEvent
    public static void clientInit(FMLClientSetupEvent event) {
        event.enqueueWork(HallowedCraftedClient::regItemRender);
        event.enqueueWork(HallowedCraftedClient::regEntityRenderers);
    }

    private static void regItemRender() {
        ItemProperties.register(ModItems.DREAM_CRUCIBLE.asItem(), MGNConstants.newId("drained"), (itemStack, clientLevel, livingEntity, i) -> {
            if (itemStack.has(ModDataComponents.LAST_TICKED)) {
                return itemStack.get(ModDataComponents.LAST_TICKED) == -1L ? 0 : 1;
            }
            return 0;
        });
    }

    private static void regEntityRenderers() {
        EntityRenderers.register(ModEntities.STAINED_SCIMITAR.get(), StainedScimitarEntityRenderer::new);
    }
}
