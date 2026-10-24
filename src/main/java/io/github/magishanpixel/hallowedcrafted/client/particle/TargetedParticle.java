package io.github.magishanpixel.hallowedcrafted.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public abstract class TargetedParticle extends TextureSheetParticle {
    private final int targId;
    private final SpriteSet spr;

    public TargetedParticle(ClientLevel level, double x, double y, double z, SpriteSet sprite, int targId) {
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
    public void tick() {
        this.xo = x;
        this.yo = y;
        this.zo = z;

        this.age++;

        this.setSpriteFromAge(spr);

        Entity entity = this.getEntity(level);

        if (age >= lifetime && entity == null) {
            this.remove();
            return;
        }

        posToEntity(level);
    }
}
