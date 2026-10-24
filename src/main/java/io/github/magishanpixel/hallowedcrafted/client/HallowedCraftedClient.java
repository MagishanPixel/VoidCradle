package io.github.magishanpixel.hallowedcrafted.client;

import io.github.magishanpixel.hallowedcrafted.client.particle.BlightSporeParticle;
import io.github.magishanpixel.hallowedcrafted.client.particle.SoulBrandParticle;
import io.github.magishanpixel.hallowedcrafted.client.particle.SquarePlaneParticle;
import io.github.magishanpixel.hallowedcrafted.client.renderer.entity.CorpseLilyEntityRenderer;
import io.github.magishanpixel.hallowedcrafted.client.renderer.entity.NightmareDemonEntityRenderer;
import io.github.magishanpixel.hallowedcrafted.client.renderer.entity.StainedScimitarEntityRenderer;
import io.github.magishanpixel.hallowedcrafted.client.renderer.item.CorpseLilyItemRenderer;
import io.github.magishanpixel.hallowedcrafted.entity.CorpseLilyEntity;
import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import io.github.magishanpixel.hallowedcrafted.init.ModDataComponents;
import io.github.magishanpixel.hallowedcrafted.init.ModEntities;
import io.github.magishanpixel.hallowedcrafted.init.ModItems;
import io.github.magishanpixel.hallowedcrafted.init.ModParticles;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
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
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.joml.Quaternionf;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
@Mod(value = MGNConstants.MOD_ID, dist = Dist.CLIENT)
public class HallowedCraftedClient {
    public HallowedCraftedClient(IEventBus modEventBus) {}

    @SubscribeEvent
    public static void clientInit(FMLClientSetupEvent event) {
        event.enqueueWork(HallowedCraftedClient::regItemRender);
        event.enqueueWork(HallowedCraftedClient::regEntityRenderers);
    }

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        EntityRendererProvider.Context context = event.getContext();
        CorpseLilyItemRenderer.bakeModel(context);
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
        EntityRenderers.register(ModEntities.CORPSE_LILY.get(), CorpseLilyEntityRenderer::new);
        EntityRenderers.register(ModEntities.NIGHTMARE_DEMON.get(), NightmareDemonEntityRenderer::new);
    }

    @SubscribeEvent
    public static void registerItemRenderer(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            private final BlockEntityWithoutLevelRenderer renderer = new CorpseLilyItemRenderer(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return renderer;
            }
        }, ModItems.CORPSE_LILY);
    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.BLIGHT_SPORE.get(), BlightSporeParticle.Provider::new);
        event.registerSpriteSet(ModParticles.SOUL_BRAND.get(), SoulBrandParticle.Provider::new);
        event.registerSpriteSet(ModParticles.NIGHTMARE_DEMON_EXPLODE.get(), v -> new SquarePlaneParticle.Provider(v, 2f, 5, 10, new Quaternionf().rotateXYZ((float) Math.toRadians(90d),0,0)));
    }
}
