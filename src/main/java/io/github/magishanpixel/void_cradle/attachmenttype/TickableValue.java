package io.github.magishanpixel.void_cradle.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class TickableValue {
    public static final Codec<TickableValue> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.fieldOf("tick").forGetter(TickableValue::getTick)
    ).apply(inst, TickableValue::new));

    private int ticking;

    public TickableValue(int t) {
        this.ticking = t;
    }

    public int getTick() {
        return ticking;
    }

    public void tick() {
        this.ticking--;

        if (this.ticking < 0) {
            this.ticking = 0;
        }
    }

    public void setTick(int v) {
        this.ticking = v;
    }
}
