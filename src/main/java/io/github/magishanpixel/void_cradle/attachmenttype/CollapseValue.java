package io.github.magishanpixel.void_cradle.attachmenttype;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class CollapseValue extends TickableValue {
    private float dmg;
    @Nullable
    private final UUID owner;

    public static final Codec<CollapseValue> CODEC = RecordCodecBuilder.create(inst ->
            inst.group(
                    Codec.INT.fieldOf("tick").forGetter(CollapseValue::getTick),
                    Codec.FLOAT.fieldOf("damage").forGetter(CollapseValue::getDmg),
                    UUIDUtil.CODEC.fieldOf("owner").forGetter(CollapseValue::getOwner)
            ).apply(inst, CollapseValue::new)
    );

    public CollapseValue(int tick, float damage, @Nullable UUID owner) {
        super(tick);
        this.owner = owner;
        this.dmg = damage;
    }

    public void increase(float dmg) {
        this.dmg += dmg;
    }

    public float getDmg() {
        return dmg;
    }

    public @Nullable UUID getOwner() {
        return owner;
    }
}
