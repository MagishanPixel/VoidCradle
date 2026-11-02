package io.github.magishanpixel.void_cradle.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class PolyluteStrikesValue {
    private int currStrike;
    private int ticking;
    private float dmg;
    @Nullable
    private UUID owner;

    public static final Codec<PolyluteStrikesValue> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.fieldOf("strike").forGetter(PolyluteStrikesValue::getCurrStrike),
            Codec.INT.fieldOf("ticking").forGetter(PolyluteStrikesValue::getTick),
            Codec.FLOAT.fieldOf("damage").forGetter(PolyluteStrikesValue::getDmg),
            UUIDUtil.CODEC.fieldOf("owner").forGetter(PolyluteStrikesValue::getOwner)
    ).apply(inst, PolyluteStrikesValue::new));

    public PolyluteStrikesValue(int strike, int ticking, float damage, @Nullable UUID owner) {
        this.currStrike = strike;
        this.ticking = ticking;
        this.dmg = damage;
        this.owner = owner;
    }

    public int getCurrStrike() {
        return currStrike;
    }

    public int getTick() {
        return ticking;
    }

    public float getDmg() {
        return dmg;
    }

    public @Nullable UUID getOwner() {
        return owner;
    }

    public void tick() {
        this.ticking--;

        if (this.ticking < 0) {
            this.ticking = 0;
        }
    }

    public void striked() {
        this.currStrike--;
        this.ticking = 2;

        if (this.currStrike < 0) {
            this.currStrike = 0;
        }
    }
}
