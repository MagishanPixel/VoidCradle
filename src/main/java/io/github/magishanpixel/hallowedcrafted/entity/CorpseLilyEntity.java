package io.github.magishanpixel.hallowedcrafted.entity;

import io.github.magishanpixel.hallowedcrafted.init.ModEntities;
import io.github.magishanpixel.hallowedcrafted.init.ModMobEffects;
import io.github.magishanpixel.hallowedcrafted.init.ModParticles;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.networking.S2C.BlightSporeParticlePacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TraceableEntity;
import net.minecraft.world.entity.decoration.BlockAttachedEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;

public class CorpseLilyEntity extends Entity implements TraceableEntity {
    public static final double START_RANGE = 2.0d;
    public static final double END_RANGE = 10.0d;
    private int age = 0;
    private int interval = 0;

    @Nullable
    private UUID ownerUUID;
    @Nullable
    private Entity cachedOwner;

    public CorpseLilyEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    public CorpseLilyEntity(Level level, BlockPos pos, @Nullable Entity owner) {
        super(ModEntities.CORPSE_LILY.get(), level);
        this.moveTo(pos.getBottomCenter());
        this.setOwner(owner);
    }

    public void setOwner(@Nullable Entity owner) {
        if (owner != null) {
            this.ownerUUID = owner.getUUID();
            this.cachedOwner = owner;
        }

    }

    public double getTotalRange(double tick) {
        double totalRange;

        if (this.age >= 200) {
            return  END_RANGE;
        } else {
           return START_RANGE + (END_RANGE - START_RANGE) * (((double) this.age)/((200d)));
        }
    }

    @Override
    protected void reapplyPosition() {
        this.setPos(this.blockPosition().getBottomCenter());
    }

    @Override
    public void tick() {
        super.tick();
        this.age++;

        Entity entityOwner = getOwner();

        if (this.level() instanceof ServerLevel level) {
            if (this.age % 10 == 0) {
                double totalRange = getTotalRange(this.age);

                PacketDistributor.sendToPlayersTrackingEntity(this, new BlightSporeParticlePacket(position(), totalRange));

                Vec3 pos = blockPosition().getBottomCenter();

                AABB box = new AABB(pos.subtract(totalRange, 0, totalRange), pos.add(totalRange, totalRange, totalRange));

                List<LivingEntity> list = level.getEntitiesOfClass(LivingEntity.class, box, v -> v != entityOwner && v.position().distanceTo(pos) <= totalRange && !v.isRemoved() && v.isAlive());

                if (!list.isEmpty()) {
                    list.forEach(v -> {
                        if (!v.hasEffect(ModMobEffects.BLIGHT)) {
                            v.addEffect(new MobEffectInstance(ModMobEffects.BLIGHT, 60, 1));
                        }
                    });
                }
            }

            interval++;

            if (interval >= 20) {
                if (!survives()) {
                    this.discard();
                }

                interval = 0;
            }
        }

        if (this.age >= 600) {
            if (!this.level().isClientSide()) {
                this.discard();
            }
        }
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int v) {
        this.age = v;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {

    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compoundTag) {
        if (compoundTag.contains("age")) {
            this.age = compoundTag.getInt("age");
        }
        if (compoundTag.contains("owner")) {
            this.ownerUUID = compoundTag.getUUID("owner");
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compoundTag) {
        compoundTag.putInt("age", this.age);
        compoundTag.putUUID("owner", this.ownerUUID);
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    public boolean survives() {
        if (!this.level().noCollision(this)) {
            return false;
        } else {
            return validPlace(level(), this.blockPosition(), this);
        }
    }

    public static boolean validPlace(Level level, BlockPos pos, CorpseLilyEntity self) {
        BlockState blockstate = level.getBlockState(pos.below());
        boolean flag = blockstate.isSolid() || DiodeBlock.isDiode(blockstate);

        if (flag) {
            return level.getEntities(self, new AABB(pos), v -> v instanceof BlockAttachedEntity || v instanceof CorpseLilyEntity).isEmpty();
        }

        return false;
    }

    @Override
    @Nullable
    public Entity getOwner() {
        if (this.cachedOwner != null && !this.cachedOwner.isRemoved()) {
            return this.cachedOwner;
        } else {
            if (this.ownerUUID != null) {
                Level var2 = this.level();
                if (var2 instanceof ServerLevel) {
                    ServerLevel serverlevel = (ServerLevel)var2;
                    this.cachedOwner = serverlevel.getEntity(this.ownerUUID);
                    return this.cachedOwner;
                }
            }

            return null;
        }
    }
}
