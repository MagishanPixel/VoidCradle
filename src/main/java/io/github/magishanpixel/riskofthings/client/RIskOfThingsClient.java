package io.github.magishanpixel.riskofthings.client;

import io.github.magishanpixel.riskofthings.client.particle.BlightSporeParticle;
import io.github.magishanpixel.riskofthings.client.particle.SoulBrandParticle;
import io.github.magishanpixel.riskofthings.client.particle.SquarePlaneParticle;
import io.github.magishanpixel.riskofthings.client.renderer.block.VoidCradleBlockEntityRenderer;
import io.github.magishanpixel.riskofthings.client.renderer.entity.CorpseLilyEntityRenderer;
import io.github.magishanpixel.riskofthings.client.renderer.entity.StainedScimitarEntityRenderer;
import io.github.magishanpixel.riskofthings.client.renderer.item.CorpseLilyItemRenderer;
import io.github.magishanpixel.riskofthings.init.*;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterNamedRenderTypesEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.joml.Quaternionf;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
@Mod(value = MGNConstants.MOD_ID, dist = Dist.CLIENT)
public class RIskOfThingsClient {
    public RIskOfThingsClient(IEventBus modEventBus) {}

    @SubscribeEvent
    public static void clientInit(FMLClientSetupEvent event) {
        event.enqueueWork(RIskOfThingsClient::regItemRender);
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

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.STAINED_SCIMITAR.get(), StainedScimitarEntityRenderer::new);
        event.registerEntityRenderer(ModEntities.CORPSE_LILY.get(), CorpseLilyEntityRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.VOID_CRADLE.get(), VoidCradleBlockEntityRenderer::new);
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
