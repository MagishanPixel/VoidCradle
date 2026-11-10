package io.github.magishanpixel.void_cradle.misc;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.Holder;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.cache.object.GeoBone;

import java.util.UUID;

public class MGNUtils {
    public static final StreamCodec<ByteBuf, Vec3> VEC_3_STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.DOUBLE, Vec3::x,
            ByteBufCodecs.DOUBLE, Vec3::y,
            ByteBufCodecs.DOUBLE, Vec3::z,
            Vec3::new
    );

    public static void scaleBone(GeoBone bone, float v) {
        bone.setScaleX(v);
        bone.setScaleY(v);
        bone.setScaleZ(v);
    }

    // I had too much fun with this calc so I decided to make this quick function
    // "calc" BTW
    public static double qSin(double t, double spd, double rang) {
        return Math.sin(t * spd) * rang;
    }

    public static float qfCalcAlpha(float numStart, float numEnd, float alpha) {
        return numStart + (numEnd - numStart) * alpha;
    }

    public static double qdCalcAlpha(double numStart, double numEnd, double alpha) {
        return numStart + (numEnd - numStart) * alpha;
    }

    public static float fAlpha(float v, float numEnd) {
        return Math.min(v/numEnd, 1f);
    }

    public static double dAlpha(double v, double numEnd) {
        return Math.min(v/numEnd, 1d);
    }

    public static float quickRad(double deg) {
        return (float) Math.toRadians(deg);
    }

    public static MobEffectInstance emptyEffect(Holder<MobEffect> targEff, int dur, int amp) {
        return new MobEffectInstance(targEff, dur, amp, false, false, true);
    }

    public static double doubleInRange(RandomSource random, double min, double max) {
        return min + random.nextDouble() * (max - min);
    }

    public static float floatInRange(RandomSource random, float min, float max) {
        return min + random.nextFloat() * (max - min);
    }

    public static class EASING {
        // CREDIT: Michaelangel007/easing/blob/master/js/core/easing.js
        public static double InBack         (double p) { double              k = 1.70158        ;              return p*p*(p*(k+1) - k);                                        };
        public static double InOutBack      (double p) { double m=p-1;double t=p*2, k = 1.70158 * 1.525; if (p < 0.5) return p*t*(t*(k+1) - k); else return 1 + 2*m*m*(2*m*(k+1) + k); }; // NOTE: Can go negative! i.e. p = 0.008
        public static double OutBack        (double p) { double m=p-1;double k = 1.70158        ;                                             return 1 +   m*m*(  m*(k+1) + k); };

        public static double InExponent2    (double p) {   if (p <= 0) return 0; return   Math.pow( 2,  10*(p-1) ); };
        public static double InOutExponent2 (double p) {
            if (p <= 0) return 0;
            if (p >= 1) return 1;
            if (p <0.5) return             Math.pow( 2,  10*(2*p-1)-1);
            else        return           1-Math.pow( 2, -10*(2*p-1)-1);
        };
        public static double OutExponent2   (double p)  {   if (p >= 1) return 1; return 1-Math.pow( 2, -10* p    ); };
        public static double OutElastic     (double p) {              return 1+(Math.pow( 2,10*-p ) * Math.sin( (-p*40 - 3) * Math.PI/6 )); };
    }
}
