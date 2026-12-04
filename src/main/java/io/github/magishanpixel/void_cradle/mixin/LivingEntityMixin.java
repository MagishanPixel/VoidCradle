package io.github.magishanpixel.void_cradle.mixin;

import io.github.magishanpixel.void_cradle.attachmenttype.CollapseValue;
import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.attachmenttype.TickableValue;
import io.github.magishanpixel.void_cradle.client.particle.particletype.TargetedParticleType;
import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.init.ModMobEffects;
import io.github.magishanpixel.void_cradle.init.ModParticles;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.misc.MGNUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void onTick(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;

        if (self.level() instanceof ServerLevel level) {
            if (self.hasData(ModAttachmentTypes.POLYLUTE_STRIKES)) {
                PolyluteStrikesValue strikesValue = self.getData(ModAttachmentTypes.POLYLUTE_STRIKES);

                if (strikesValue.getCurrStrike() > 0) {
                    strikesValue.tick();

                    if (strikesValue.getTick() <= 0) {
                        strikesValue.striked();

                        DamageSource source;
                        Entity owner = strikesValue.getOwner() != null ? level.getEntity(strikesValue.getOwner()) : null;

                        if (owner == null) {
                            source = self.damageSources().source(MGNConstants.DamageTypes.VOID_STRIKE);
                        } else {
                            source = owner.damageSources().source(MGNConstants.DamageTypes.VOID_STRIKE, owner, self);
                        }

                        self.hurt(source, strikesValue.getDmg());

                        Vec3 mnPos = self.getBoundingBox().getMinPosition();
                        Vec3 mxPos = self.getBoundingBox().getMaxPosition();

                        RandomSource rand = level.getRandom();

                        level.sendParticles(
                                ModParticles.VOID_STRIKE.get(),
                                MGNUtils.doubleInRange(rand, mnPos.x(), mxPos.x()),
                                MGNUtils.doubleInRange(rand, mnPos.y(), mxPos.y()),
                                MGNUtils.doubleInRange(rand, mnPos.z(), mxPos.z()),
                                1, 0, 0, 0, 0
                                );

                        if (strikesValue.getCurrStrike() <= 0) {
                            self.removeData(ModAttachmentTypes.POLYLUTE_STRIKES);
                        }
                    }

                } else {
                    self.removeData(ModAttachmentTypes.POLYLUTE_STRIKES);
                }
            }

            if (self.hasData(ModAttachmentTypes.COLLAPSE)) {
                CollapseValue val = self.getData(ModAttachmentTypes.COLLAPSE);

                int currTick = val.getTick();

                boolean allowParti;

                if (currTick <= 10) {
                    allowParti = currTick % 2 == 0;
                } else if (currTick <= 40) {
                    allowParti = currTick % 3 == 0;
                } else {
                    allowParti = currTick % 5 == 0;
                }

                if (allowParti) {
                    level.sendParticles(new TargetedParticleType(ModParticles.COLLAPSE.get(), self.getId()), self.getX(), self.getY(0.5), self.getZ(), 1, 0, 0, 0, 0);
                }

                val.tick();

                if (val.getTick() <= 0) {
                    Entity owner = val.getOwner() != null ? level.getEntity(val.getOwner()) : null;

                    DamageSource source = self.damageSources().source(MGNConstants.DamageTypes.COLLAPSE, owner, self);

                    self.hurt(source, val.getDmg());

                    self.removeData(ModAttachmentTypes.COLLAPSE);

                    level.sendParticles(ModParticles.COLLAPSE_SCATTERING.get(), self.getX(), self.getY(0.5), self.getZ(), self.getRandom().nextIntBetweenInclusive(5, 10), 0, 0, 0, 0);

                }
            }

            if (self.hasData(ModAttachmentTypes.BUBBLE_SHIELD)) {
                TickableValue val = self.getData(ModAttachmentTypes.BUBBLE_SHIELD);
                val.tick();

                if (val.getTick() <= 0) {
                    self.removeData(ModAttachmentTypes.BUBBLE_SHIELD);

                    if (self instanceof ServerPlayer plr) {
                        plr.displayClientMessage(Component.translatable("item.void_cradle.safer_spaces.bubble_recharged").withStyle(v -> v.withColor(0xc94fbd)), true);
                    }
                }
            }
        }
    }

}
