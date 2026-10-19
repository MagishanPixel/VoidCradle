package io.github.magishanpixel.hallowedcrafted.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class ReserveHealValue {
    private float heals = 0;
    private boolean markDelete = false;

    public static final Codec<ReserveHealValue> CODEC = RecordCodecBuilder.create(inst -> inst.group(Codec.FLOAT.fieldOf("heals").forGetter(ReserveHealValue::getHeals)).apply(inst, ReserveHealValue::new));

    public ReserveHealValue(float v) {
        this.heals = 0;
    }

    public float getHeals() {
        return heals;
    }

    public void add(float v) {
        this.heals += v;
    }

    public boolean markedDelete() {
        return this.markDelete;
    }

    public void markDelete() {
        this.markDelete = true;
    }

}
