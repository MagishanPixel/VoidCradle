package io.github.magishanpixel.hallowedcrafted.client.particle;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.magishanpixel.hallowedcrafted.client.particle.particletype.TargetedParticleType;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class SoulBrandParticle extends TargetedParticle {
    private static final float START_SZ = 0.9f;
    private static final float END_SZ = 1.1f;

    public SoulBrandParticle(ClientLevel level, double x, double y, double z, SpriteSet sprite, int targId) {
        super(level, x, y, z, sprite, targId);
    }

    @Override
    public float getQuadSize(float scaleFactor) {
        float maxTick = lifetime;
        float currTick = Math.min(((float) this.age) + scaleFactor, lifetime);

        float totalAlpha = currTick/maxTick;

        return START_SZ + (END_SZ - START_SZ) * totalAlpha;
    }

    @Override
    public void tick() {
        super.tick();

        this.alpha = Math.max(1f - ((float) this.age)/((float) this.lifetime), 0f);
    }

    @Override
    public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        super.render(buffer, renderInfo, partialTicks);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    public static class Provider implements ParticleProvider<TargetedParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public @Nullable Particle createParticle(TargetedParticleType v, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new SoulBrandParticle(clientLevel, x, y, z, sprites, v.getTargId());
        }
    }
}
