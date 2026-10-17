package io.github.magishanpixel.hallowedcrafted.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;
import net.minecraft.util.ExtraCodecs;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class NightmareDemonValue {
    private int health = 5;
    @Nullable
    private UUID attacker;
    private float damage;

    public static final Codec<NightmareDemonValue> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.fieldOf("health").forGetter(NightmareDemonValue::getHealth),
            UUIDUtil.CODEC.fieldOf("attacker").forGetter(NightmareDemonValue::getAttacker),
            Codec.FLOAT.fieldOf("damage").forGetter(NightmareDemonValue::getDamage)
    ).apply(inst, NightmareDemonValue::new));

    public NightmareDemonValue(@Nullable UUID attacker) {
        this(5, attacker, 1);
    }

    public NightmareDemonValue(int health, @Nullable UUID attacker, float damage) {
        this.attacker = attacker;
        this.health = health;
        this.damage = damage;
    }

    public void setEmptyAttacker() {
        this.attacker = null;
    }

    public float getDamage() {
        return damage;
    }

    public int getHealth() {
        return health;
    }

    public @Nullable UUID getAttacker() {
        return attacker;
    }

    public void drain() {
        this.health--;
    }
}
