package io.github.magishanpixel.void_cradle.client;

import io.github.magishanpixel.void_cradle.client.particle.CollapseParticle;
import io.github.magishanpixel.void_cradle.client.particle.CollapseScatteringParticle;
import io.github.magishanpixel.void_cradle.client.particle.GlowNonMovingParticle;
import io.github.magishanpixel.void_cradle.client.particle.VoidCradleDustParticle;
import io.github.magishanpixel.void_cradle.client.renderer.BubbleShieldOverlay;
import io.github.magishanpixel.void_cradle.client.renderer.VoidItemCurioRenderer;
import io.github.magishanpixel.void_cradle.client.renderer.block.VoidCradleBlockEntityRenderer;
import io.github.magishanpixel.void_cradle.client.renderer.entity.PlasmaBulletEntityRenderer;
import io.github.magishanpixel.void_cradle.init.*;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.client.renderer.entity.*;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import top.theillusivec4.curios.api.client.CuriosRendererRegistry;

@EventBusSubscriber(modid = MGNConstants.MOD_ID)
@Mod(value = MGNConstants.MOD_ID, dist = Dist.CLIENT)
public class VoidCradleClient {
    public VoidCradleClient(IEventBus modEventBus) {}

    @SubscribeEvent
    public static void clientInit(FMLClientSetupEvent event) {
        event.enqueueWork(VoidCradleClient::regItemRender);
        CuriosRendererRegistry.register(ModItems.PLASMA_SHRIMP.asItem(), () -> new VoidItemCurioRenderer(VoidItemCurioRenderer.RendItemType.PLASMA_SHRIMP));
        CuriosRendererRegistry.register(ModItems.POLYLUTE.asItem(), () -> new VoidItemCurioRenderer(VoidItemCurioRenderer.RendItemType.POLYLUTE));
        CuriosRendererRegistry.register(ModItems.WEEPING_FUNGUS.asItem(), () -> new VoidItemCurioRenderer(VoidItemCurioRenderer.RendItemType.WEEPING_FUNGUS));
        CuriosRendererRegistry.register(ModItems.NEEDLETICK.asItem(), () -> new VoidItemCurioRenderer(VoidItemCurioRenderer.RendItemType.NEEDLETICK));
        CuriosRendererRegistry.register(ModItems.SAFER_SPACES.asItem(), () -> new VoidItemCurioRenderer(VoidItemCurioRenderer.RendItemType.SAFER_SPACES));
    }

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        EntityRendererProvider.Context context = event.getContext();

    }

    private static void regItemRender() {

    }

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.VOID_CRADLE.get(), VoidCradleBlockEntityRenderer::new);

        event.registerEntityRenderer(ModEntities.PLASMA_BULLET.get(), PlasmaBulletEntityRenderer::new);
    }

    @SubscribeEvent
    public static void registerItemRenderer(RegisterClientExtensionsEvent event) {

    }

    @SubscribeEvent
    public static void registerParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ModParticles.PLASMA_BULLET_TRAIL.get(), v -> new GlowNonMovingParticle.Provider(v, 5, 5, 0.2f, true));
        event.registerSpriteSet(ModParticles.VOID_CRADLE_EXPLOSION.get(), v -> new GlowNonMovingParticle.Provider(v, 10, 15, 2f, false));
        event.registerSpriteSet(ModParticles.VOID_CRADLE_DUST.get(), VoidCradleDustParticle.Provider::new);
        event.registerSpriteSet(ModParticles.VOID_STRIKE.get(), v -> new GlowNonMovingParticle.Provider(v, 5, 8, 0.4f, true));
        event.registerSpriteSet(ModParticles.PLASMA_BULLET_HIT.get(), v -> new GlowNonMovingParticle.Provider(v, 5, 8, 0.7f, false));
        event.registerSpriteSet(ModParticles.COLLAPSE.get(), CollapseParticle.Provider::new);
        event.registerSpriteSet(ModParticles.COLLAPSE_SCATTERING.get(), CollapseScatteringParticle.Provider::new);
        event.registerSpriteSet(ModParticles.STALK_BALLON_POPPED.get(), v -> new GlowNonMovingParticle.Provider(v, 7, 13, 0.7f, false));

    }

    @SubscribeEvent
    public static void renderHud(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.CROSSHAIR, MGNConstants.newId("bubble_shield_breaks"), BubbleShieldOverlay::onTick);
    }
}
