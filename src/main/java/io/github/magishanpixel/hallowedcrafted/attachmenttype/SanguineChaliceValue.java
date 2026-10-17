package io.github.magishanpixel.hallowedcrafted.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class SanguineChaliceValue {
    private int duration = 0;
    private int amp = 1;
    @Nullable
    private UUID attacker;

    public static final Codec<SanguineChaliceValue> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            UUIDUtil.CODEC.fieldOf("attacker").forGetter(SanguineChaliceValue::getAttacker),
            Codec.INT.fieldOf("duration").forGetter(SanguineChaliceValue::getDuration),
            Codec.INT.fieldOf("amplifier").forGetter(SanguineChaliceValue::getAmplifier)
    ).apply(inst, SanguineChaliceValue::new));

    public SanguineChaliceValue(UUID attacker, int dur, int amp) {
        this(dur, amp);
        this.attacker = attacker;
    }

    public SanguineChaliceValue(int dur, int amp) {
        this.duration = dur;
        this.amp = amp;
    }

    public int getDuration() {
        return duration;
    }

    public int getAmplifier() {
        return amp;
    }

    public void increaseAmplifier(int dur) {
        this.duration = dur;
        this.amp++;
    }

    public @Nullable UUID getAttacker() {
        return attacker;
    }

    public void setEmptyAttacker() {
        this.attacker = null;
    }

    public void tick() {
        this.duration--;
    }
}
