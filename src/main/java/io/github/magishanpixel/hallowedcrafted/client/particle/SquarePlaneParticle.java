package io.github.magishanpixel.hallowedcrafted.client.particle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class SquarePlaneParticle extends TextureSheetParticle {
    private final SpriteSet spr;
    private final Quaternionf rot;

    public SquarePlaneParticle(ClientLevel level, double x, double y, double z, float size, int minAge, int maxAge, SpriteSet sprite, Quaternionf rot) {
        super(level, x, y, z);
        this.spr = sprite;
        this.rot = rot;
        this.quadSize = size;
        this.setSpriteFromAge(this.spr);
        this.lifetime = random.nextIntBetweenInclusive(minAge, maxAge);
        this.hasPhysics = false;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.isAlive()) {
            setSpriteFromAge(spr);
        }
    }

    // CREDIT: https://github.com/Superkat32/Explosive-Enhancement/blob/1.20.x/src/main/java/net/superkat/explosiveenhancement/particles/BlastWaveParticle.java
    @Override
    public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {
        Vec3 camPos = renderInfo.getPosition();

        float x = (float) (Mth.lerp(partialTicks, xo, this.x) - camPos.x);
        float y = (float) (Mth.lerp(partialTicks, yo, this.y) - camPos.y);
        float z = (float) (Mth.lerp(partialTicks, zo, this.z) - camPos.z);

        Vector3f[] vector3fs = new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, 1.0F, 0.0F), new Vector3f(1.0F, 1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F)};
        Vector3f[] vector3fsBottom = new Vector3f[]{new Vector3f(-1.0F, -1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F), new Vector3f(1.0F, -1.0F, 0.0F), new Vector3f(-1.0F, -1.0F, 0.0F)};

        float u0 = getU0();
        float u1 = getU1();
        float v0 = getV0();
        float v1 = getV1();

        int lightCol = getLightColor(partialTicks);

        for (int i = 0; i < 4; ++i) {
            Vector3f vector3f = vector3fs[i];
            vector3f.rotate(rot);
            vector3f.mul(quadSize);
            vector3f.add(x, y, z);

            Vector3f vector3fBottom = vector3fsBottom[i];
            vector3fBottom.rotate(rot);
            vector3fBottom.mul(quadSize);
            vector3fBottom.add(x, y - 0.1F, z);
        }

        // Render the top faces
        buffer.addVertex(vector3fs[0].x(), vector3fs[0].y(), vector3fs[0].z()).setUv(u1, v1).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);
        buffer.addVertex(vector3fs[1].x(), vector3fs[1].y(), vector3fs[1].z()).setUv(u1, v0).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);
        buffer.addVertex(vector3fs[2].x(), vector3fs[2].y(), vector3fs[2].z()).setUv(u0, v0).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);
        buffer.addVertex(vector3fs[3].x(), vector3fs[3].y(), vector3fs[3].z()).setUv(u0, v1).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);

        // Render the underside faces
        buffer.addVertex(vector3fs[3].x(), vector3fs[3].y(), vector3fs[3].z()).setUv(u0, v1).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);
        buffer.addVertex(vector3fs[2].x(), vector3fs[2].y(), vector3fs[2].z()).setUv(u0, v0).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);
        buffer.addVertex(vector3fs[1].x(), vector3fs[1].y(), vector3fs[1].z()).setUv(u1, v0).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);
        buffer.addVertex(vector3fs[0].x(), vector3fs[0].y(), vector3fs[0].z()).setUv(u1, v1).setColor(rCol, gCol, bCol, alpha).setLight(lightCol);

    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;
        private final Quaternionf rot;
        private final int minAge;
        private final int maxAge;
        private final float size;

        public Provider(SpriteSet sprites, float siz, int minAge, int maxAge, Quaternionf rot) {
            this.sprites = sprites;
            this.rot = rot;
            this.minAge = minAge;
            this.maxAge = maxAge;
            this.size = siz;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType simpleParticleType, ClientLevel clientLevel, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new SquarePlaneParticle(clientLevel, x, y, z, size, minAge, maxAge, sprites, rot);
        }
    }
}
