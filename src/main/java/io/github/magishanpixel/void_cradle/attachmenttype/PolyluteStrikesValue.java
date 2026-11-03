package io.github.magishanpixel.void_cradle.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class PolyluteStrikesValue extends TickableValue {
    private int currStrike;
    private final float dmg;
    @Nullable
    private final UUID owner;

    public static final Codec<PolyluteStrikesValue> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.fieldOf("strike").forGetter(PolyluteStrikesValue::getCurrStrike),
            Codec.INT.fieldOf("ticking").forGetter(PolyluteStrikesValue::getTick),
            Codec.FLOAT.fieldOf("damage").forGetter(PolyluteStrikesValue::getDmg),
            UUIDUtil.CODEC.fieldOf("owner").forGetter(PolyluteStrikesValue::getOwner)
    ).apply(inst, PolyluteStrikesValue::new));

    public PolyluteStrikesValue(int strike, int ticking, float damage, @Nullable UUID owner) {
        super(ticking);
        this.currStrike = strike;
        this.dmg = damage;
        this.owner = owner;
    }

    public int getCurrStrike() {
        return currStrike;
    }

    public float getDmg() {
        return dmg;
    }

    public @Nullable UUID getOwner() {
        return owner;
    }

    public void striked() {
        this.currStrike--;
        setTick(2);

        if (this.currStrike < 0) {
            this.currStrike = 0;
        }
    }
}
