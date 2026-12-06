package io.github.magishanpixel.void_cradle.client.particle;

import io.github.magishanpixel.void_cradle.client.particle.particletype.TargetedParticleType;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class CollapseScatteringParticle extends TextureSheetParticle {
    private static final float START_SZ = 0.3f;

    public CollapseScatteringParticle(ClientLevel level, double x, double y, double z, SpriteSet spriteSet) {
        super(level, x, y, z);

        this.setSprite(spriteSet.get(random));

        this.lifetime = 30;

        this.setParticleSpeed(
                MGNUtils.doubleInRange(random, -0.3, 0.3),
                MGNUtils.doubleInRange(random, -0.3, 0.3),
                MGNUtils.doubleInRange(random, -0.3, 0.3)
        );

        float rot = MGNUtils.quickRad(MGNUtils.doubleInRange(random, 0, 360));

        this.oRoll = rot;
        this.roll = rot;

        this.hasPhysics = false;

        this.friction = 0.9f;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    @Override
    protected int getLightColor(float partialTick) {
        return LightTexture.FULL_BRIGHT;
    }

    @Override
    public float getQuadSize(float scaleFactor) {
        if (age < 20) {
            return START_SZ;
        }

        return MGNUtils.qfCalcAlpha(START_SZ, 0f, MGNUtils.fAlpha(((float) (this.age - 20)) + scaleFactor, (float) 10f));
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType v, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new CollapseScatteringParticle(clientLevel, x, y, z, sprites);
        }
    }
}
