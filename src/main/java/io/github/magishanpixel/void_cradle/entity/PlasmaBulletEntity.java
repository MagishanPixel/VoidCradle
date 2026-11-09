package io.github.magishanpixel.void_cradle.entity;

import io.github.magishanpixel.void_cradle.init.ModEntities;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class PlasmaBulletEntity extends AbstractHurtingProjectile {
    private Vec3 startPos;

    private static final int MAX_AGE = 300;

    @Nullable
    private UUID targUUID;
    @Nullable
    private Entity targCache;
    private int age = 0;

    public PlasmaBulletEntity(EntityType<? extends PlasmaBulletEntity> entityType, Level level) {
        super(entityType, level);
    }

    public PlasmaBulletEntity(Level level, Entity owner, Entity target) {
        super(ModEntities.PLASMA_BULLET.get(), level);
        setOwner(owner);
        setDeltaMovement(Vec3.ZERO);
        this.targUUID = target.getUUID();
        this.targCache = target;
        this.startPos = owner.getBoundingBox().getCenter();
    }

    private Entity getTarget() {
        if (!level().isClientSide()) {
            if (targUUID != null && targCache == null) {
                ServerLevel level = (ServerLevel) level();
                Entity entity = level.getEntity(targUUID);

                if (entity != null) {
                    this.targCache = entity;
                }
            }
        }

        return targCache;
    }


    @Override
    public void tick() {
        if (!level().isClientSide()) {
            Entity targEntity = getTarget();
            Entity ownerEntity = getOwner();

            if (targEntity != null && ownerEntity != null && targEntity.isAlive() && ownerEntity.isAlive() && !ownerEntity.isRemoved() && !targEntity.isRemoved()) {
                ((ServerLevel) level()).sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getY(), getZ(), 1,0,0 ,0, 0);

                age++;

                if (age >= MAX_AGE) {
                    this.discard();

                }
            } else {
                this.discard();
            }


        }
    }

    @Override
    protected float getInertia() {
        return 1f;
    }

    @Override
    protected float getLiquidInertia() {
        return 1f;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("bullet_age", this.age);

        compound.putDouble("start_pos_x", this.startPos.x());
        compound.putDouble("start_pos_y", this.startPos.y());
        compound.putDouble("start_pos_z", this.startPos.z());

        compound.putUUID("target_id", this.targUUID);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);

        if (compound.contains("bullet_age")) {
            this.age = compound.getInt("bullet_age");
        }

        if (compound.contains("start_pos_x")) {
            this.startPos = new Vec3(
                    compound.getDouble("start_pos_x"),
                    compound.getDouble("start_pos_y"),
                    compound.getDouble("start_pos_z")
            );
        }

        if (compound.contains("target_id")) {
            this.targUUID = compound.getUUID("target_id");
        }
    }
}
