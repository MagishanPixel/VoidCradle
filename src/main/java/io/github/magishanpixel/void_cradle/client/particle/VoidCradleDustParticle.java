package io.github.magishanpixel.void_cradle.client.particle;

import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class VoidCradleDustParticle extends TextureSheetParticle {
    private final SpriteSet spr;

    public VoidCradleDustParticle(ClientLevel level, double x, double y, double z, SpriteSet sprite) {
        super(level, x, y, z);
        this.spr = sprite;

        setSpriteFromAge(spr);

        this.lifetime = random.nextIntBetweenInclusive(8, 15);
        this.quadSize = MGNUtils.floatInRange(random, 0.3f, 0.6f);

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
    public void tick() {
        super.tick();
        if (this.isAlive()) {
            setSpriteFromAge(spr);
        }
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType simpleParticleType, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new VoidCradleDustParticle(clientLevel, x, y, z, sprites);
        }
    }
}
