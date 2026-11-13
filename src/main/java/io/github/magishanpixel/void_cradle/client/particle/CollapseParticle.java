package io.github.magishanpixel.void_cradle.client.particle;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.magishanpixel.void_cradle.client.particle.particletype.TargetedParticleType;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class CollapseParticle extends TextureSheetParticle {
    private final int targId;
    private final SpriteSet spr;

    private static final float START_SZ = 0.4f;
    private static final float END_SZ = 0.8f;

    public CollapseParticle(ClientLevel level, double x, double y, double z, SpriteSet sprite, int targId) {
        super(level, x, y, z);
        this.targId = targId;
        this.spr = sprite;
        this.setSpriteFromAge(this.spr);
        this.setParticleSpeed(0,0,0);
        this.hasPhysics = false;
        this.quadSize = 0.9f;
        this.friction = 0f;
        posToEntity(level);
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.setLifetime(20);
    }

    @Nullable
    public Entity getEntity(Level level) {
        if (targId != -1) {
            Entity entity = level.getEntity(targId);

            if (entity != null) {
                if (entity.isAlive() && !entity.isRemoved()) {
                    return entity;
                }
            }

        }

        return null;
    }

    private void posToEntity(Level level) {
        Entity entity = getEntity(level);

        if (entity != null) {
            Vec3 v = entity.getBoundingBox().getCenter();
            this.x = v.x;
            this.y = v.y;
            this.z = v.z;


        }
    }

    @Override
    public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        super.render(buffer, renderInfo, partialTicks);
    }

    @Override
    public void tick() {
        this.xo = x;
        this.yo = y;
        this.zo = z;

        this.age++;

        Entity entity = this.getEntity(level);

        this.alpha = Math.max(1f - ((float) this.age)/((float) this.lifetime), 0f);

        if (age >= lifetime || entity == null) {
            this.remove();
            return;
        }

        this.setSpriteFromAge(spr);

        posToEntity(level);
    }


    @Override
    public float getQuadSize(float scaleFactor) {
        float maxTick = lifetime;
        float currTick = Math.min(((float) this.age) + scaleFactor, lifetime);

        float totalAlpha = currTick/maxTick;

        return START_SZ + (END_SZ - START_SZ) * totalAlpha;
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
            return new CollapseParticle(clientLevel, x, y, z, sprites, v.getTargId());
        }
    }
}
