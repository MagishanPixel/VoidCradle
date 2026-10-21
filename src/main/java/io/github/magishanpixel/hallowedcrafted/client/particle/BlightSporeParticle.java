package io.github.magishanpixel.hallowedcrafted.client.particle;

import io.github.magishanpixel.hallowedcrafted.misc.MGNUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class BlightSporeParticle extends TextureSheetParticle {
    private final SpriteSet spr;

    protected BlightSporeParticle(ClientLevel level, double x, double y, double z, SpriteSet spriteSet) {
        super(level, x, y, z);
        this.spr = spriteSet;
        this.setSpriteFromAge(spr);
        this.setParticleSpeed(
                MGNUtils.doubleInRange(random,  -0.1, 0.1),
                MGNUtils.doubleInRange(random, 0.2, 0.4),
                MGNUtils.doubleInRange(random,  -0.1, 0.1)
        );
        this.lifetime = random.nextIntBetweenInclusive(5, 20);
        this.friction = 0.7f;
    }

    @Override
    public void tick() {
        super.tick();
        this.setSpriteFromAge(spr);
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType simpleParticleType, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new BlightSporeParticle(clientLevel, x, y, z, sprites);
        }
    }
}
