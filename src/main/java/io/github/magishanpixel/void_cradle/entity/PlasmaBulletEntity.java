package io.github.magishanpixel.void_cradle.entity;

import io.github.magishanpixel.void_cradle.init.ModEntities;
import io.github.magishanpixel.void_cradle.init.ModParticles;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public class PlasmaBulletEntity extends AbstractHurtingProjectile {
    private Vec3 startPos;

    // This will let client know which target cuz there's no way to make client know other than from this bruh
    private static final EntityDataAccessor<Integer> TARGET_ENTITY_ID = SynchedEntityData.defineId(PlasmaBulletEntity.class, EntityDataSerializers.INT);

    private static final int MAX_AGE = 300;

    @Nullable
    private UUID targUUID;
    @Nullable
    private Entity targCache;
    private int age = 0;
    private float dmg = 1f;

    public PlasmaBulletEntity(EntityType<? extends PlasmaBulletEntity> entityType, Level level) {
        super(entityType, level);
    }

    public PlasmaBulletEntity(Level level, Entity owner, Entity target, float dmg) {
        super(ModEntities.PLASMA_BULLET.get(), level);
        setOwner(owner);
        setDeltaMovement(Vec3.ZERO);
        this.targUUID = target.getUUID();
        this.targCache = target;
        this.entityData.set(TARGET_ENTITY_ID, target.getId());

        RandomSource rand = getRandom();

        setDeltaMovement(
                MGNUtils.doubleInRange(rand, -0.1, 0.1),
                MGNUtils.doubleInRange(rand, -0.1, 0.1),
                MGNUtils.doubleInRange(rand, -0.1, 0.1)
        );

        this.dmg = dmg;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(TARGET_ENTITY_ID, -1);
    }

    private Entity getTarget() {
        if (!level().isClientSide()) {
            if (targUUID != null && targCache == null) {
                ServerLevel level = (ServerLevel) level();
                Entity entity = level.getEntity(targUUID);

                if (entity != null) {
                    this.targCache = entity;
                    this.entityData.set(TARGET_ENTITY_ID, entity.getId());
                }
            }
        } else {
            if (entityData.get(TARGET_ENTITY_ID) != -1 && targCache == null) {
                Entity entity = level().getEntity(entityData.get(TARGET_ENTITY_ID));

                if (entity != null) {
                    this.targCache = entity;
                }
            }
        }

        return targCache;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public void tick() {
        Entity targEntity = getTarget();
        Entity ownerEntity = getOwner();

        if (targEntity != null && !targEntity.isRemoved() && targEntity.isAlive() && (this.level().isClientSide() || (ownerEntity != null && ownerEntity.isAlive() && !ownerEntity.isRemoved()))) {
            Vec3 sPos = new Vec3(getX(), getY(), getZ());

            if (level().isClientSide()) {
                level().addParticle(ModParticles.PLASMA_BULLET_TRAIL.get(), sPos.x(), getY(0.5), sPos.z(), 0, 0, 0);
            }

            ProjectileUtil.rotateTowardsMovement(this, 1f);

            Vec3 v = targEntity.getBoundingBox().getCenter().subtract(sPos);

            setDeltaMovement(getDeltaMovement().add(v.normalize().scale(0.25)));

            this.setPos(position().add(this.getDeltaMovement()));

            if (!this.level().isClientSide()) {
                age++;

                if (age >= MAX_AGE) {
                    this.discard();
                } else {
                    List<Entity> l = level().getEntities(this, getBoundingBox(), e -> e.is(targEntity));

                    if (!l.isEmpty()) {
                        if (l.getFirst().is(targEntity)) {
                            targEntity.hurt(damageSources().source(MGNConstants.DamageTypes.PLASMA_BULLET, ownerEntity, targEntity), dmg);

                            ServerLevel serverLevel = (ServerLevel) level();

                            serverLevel.sendParticles(ModParticles.VOID_STRIKE.get(), getX(), getY(0.5), getZ(), 1, 0, 0, 0, 0);
                            serverLevel.sendParticles(ModParticles.PLASMA_BULLET_HIT.get(), getX(), getY(0.5), getZ(), 1, 0, 0, 0, 0);
                            this.discard();
                        }
                    }
                }
            }


        } else {
            if (!this.level().isClientSide()) {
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

        compound.putUUID("target_id", this.targUUID);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);

        if (compound.contains("bullet_age")) {
            this.age = compound.getInt("bullet_age");
        }

        if (compound.contains("target_id")) {
            this.targUUID = compound.getUUID("target_id");
        }
    }
}
