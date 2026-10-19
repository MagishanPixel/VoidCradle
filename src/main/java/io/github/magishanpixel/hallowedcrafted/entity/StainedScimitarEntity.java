package io.github.magishanpixel.hallowedcrafted.entity;

import io.github.magishanpixel.hallowedcrafted.init.ModEntities;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.UUID;

public class StainedScimitarEntity extends AbstractHurtingProjectile {
    private int age = 0;
    private int iterateDmg = 0;
    private int hitted = 0;

    private static final EntityDataAccessor<Integer> AMOUNT = SynchedEntityData.defineId(StainedScimitarEntity.class, EntityDataSerializers.INT);

    private boolean stopMoving = false;

    private Vec3 deltMov = Vec3.ZERO;

    public StainedScimitarEntity(EntityType<? extends AbstractHurtingProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public StainedScimitarEntity(Level level, Entity owner) {
        super(ModEntities.STAINED_SCIMITAR.get(), level);
        setOwner(owner);
        shootFromRotation(owner, owner.getXRot(), owner.getViewYRot(0), 0f, 0.5f, 0.5f);
        accelerationPower = 0.2d;
        deltMov = getDeltaMovement();

    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(AMOUNT, 1);
    }

    public void setAmount(int v) {
        this.entityData.set(AMOUNT, v);
    }

    public int getAmount() {
        return this.entityData.get(AMOUNT);
    }

    @Override
    protected float getInertia() {
        return 1f;
    }

    @Override
    protected float getLiquidInertia() {
        return 1;
    }

    @Override
    protected boolean shouldBurn() {
        return false;
    }

    @Override
    protected @Nullable ParticleOptions getTrailParticle() {
        return null;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("slash_age", age);
        compound.putBoolean("stop_moving", stopMoving);
        compound.putDouble("delta_x", deltMov.x());
        compound.putDouble("delta_y", deltMov.y());
        compound.putDouble("delta_z", deltMov.z());
        compound.putInt("amount", getAmount());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("slash_age")) {
            age = compound.getInt("slash_age");
        }
        if (compound.contains("delta_x")) {
            deltMov = new Vec3(
                    compound.getDouble("delta_x"),
                    compound.getDouble("delta_y"),
                    compound.getDouble("delta_z")
            );
        }
        if (compound.contains("stop_moving")) {
            stopMoving = compound.getBoolean("stop_moving");
        }
        if (compound.contains("amount")) {
            setAmount(compound.getInt("amount"));
        }
    }


    private void damageThemBro(List<LivingEntity> list) {
        if (!list.isEmpty()) {
            DamageSource source;
            Entity owner = getOwner();

            if (owner != null) {
                source = owner.damageSources().source(MGNConstants.DamageTypes.STAINED_SCIMITAR);
            } else {
                source = new DamageSource(level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(MGNConstants.DamageTypes.STAINED_SCIMITAR));
            }

            float totalDmg = getAmount();

            list.forEach(v -> {
                v.hurt(source, totalDmg);
            });
        }
    }

    @Override
    public void tick() {
        Entity ownerEntity = getOwner();

        if (!stopMoving) {
            if (this.level().isClientSide || (ownerEntity == null || !ownerEntity.isRemoved()) && this.level().hasChunkAt(this.blockPosition())) {
                Vec3 vec3 = this.getDeltaMovement();
                double d0 = this.getX() + vec3.x;
                double d1 = this.getY() + vec3.y;
                double d2 = this.getZ() + vec3.z;
                // ProjectileUtil.rotateTowardsMovement(this, 0.2F);
                // Normal speed = 0.5f
                this.setDeltaMovement(vec3.add(vec3.normalize().scale(0.1)).scale((double)0.7f));
                this.setPos(d0, d1, d2);

            } else {
                this.discard();
            }

            if (!this.isRemoved() && !this.level().isClientSide) {
                ServerLevel level = (ServerLevel) this.level();

                AABB box = this.getBoundingBox();

                List<LivingEntity> list = level.getEntitiesOfClass(LivingEntity.class, box,
                        v -> v != ownerEntity && v.isAlive() && !v.isRemoved()
                );

                if (!list.isEmpty()) {
                    damageThemBro(list);
                    this.stopMoving = true;
                    iterateDmg = 0;
                    hitted = 0;
                } else {
                    age++;

                    if (this.age >= 100) {
                        this.discard();
                    }
                }
            }
        } else {
            this.setDeltaMovement(Vec3.ZERO);

            if (level() instanceof ServerLevel level) {
                iterateDmg++;

                if (iterateDmg >= 20) {
                    List<LivingEntity> list = level.getEntitiesOfClass(LivingEntity.class, this.getBoundingBox(),
                            v -> v != ownerEntity && v.isAlive() && !v.isRemoved()
                    );
                    if (!list.isEmpty()) {
                        hitted++;
                        damageThemBro(list);
                    } else {
                        stopMoving = false;
                        this.setDeltaMovement(deltMov);
                    }

                    iterateDmg = 0;

                    if (hitted >= 5) {
                        this.discard();
                    }
                }


            }


        }


    }
}
