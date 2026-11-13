package io.github.magishanpixel.void_cradle.client.particle;

import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public class GlowNonMovingParticle extends TextureSheetParticle {
    private final SpriteSet spr;

    protected GlowNonMovingParticle(ClientLevel level, double x, double y, double z, int minAge, int maxAge, SpriteSet spriteSet, float siz, boolean randomRot) {
        super(level, x, y, z);
        this.setParticleSpeed(0,0,0);
        this.lifetime = random.nextIntBetweenInclusive(minAge, maxAge);
        this.spr = spriteSet;

        float resRot = randomRot ? MGNUtils.quickRad(MGNUtils.doubleInRange(random, 0, 360)) : 0f;

        this.oRoll = resRot;
        this.roll = resRot;

        this.hasPhysics = false;

        this.quadSize = siz;

        setSpriteFromAge(spr);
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
    public void tick() {
        super.tick();
        if (this.isAlive()) {
            setSpriteFromAge(spr);
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;
        private final int minAge;
        private final int maxAge;
        private final boolean randomRot;
        private final float size;

        public Provider(SpriteSet sprites, int minAge, int maxAge, float siz, boolean randomRot) {
            this.sprites = sprites;
            this.minAge = minAge;
            this.maxAge = maxAge;
            this.size = siz;
            this.randomRot = randomRot;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType simpleParticleType, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new GlowNonMovingParticle(clientLevel, x, y, z, minAge, maxAge, sprites, size, randomRot);
        }
    }
}
