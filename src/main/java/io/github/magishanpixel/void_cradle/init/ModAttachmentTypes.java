package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.attachmenttype.CollapseValue;
import io.github.magishanpixel.void_cradle.attachmenttype.PolyluteStrikesValue;
import io.github.magishanpixel.void_cradle.attachmenttype.TickableValue;
import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MGNConstants.MOD_ID);

    public static final Supplier<AttachmentType<VoidValues>> VOID_VALUES = ATTACHMENT_TYPES.register("void_values", () -> AttachmentType.builder(VoidValues::new).build());
    public static final Supplier<AttachmentType<PolyluteStrikesValue>> POLYLUTE_STRIKES = ATTACHMENT_TYPES.register("polylute_strikes",
            () -> AttachmentType.builder(() -> new PolyluteStrikesValue(3, 1, 1f, null)).serialize(PolyluteStrikesValue.CODEC).build()
            );
    public static final Supplier<AttachmentType<CollapseValue>> COLLAPSE = ATTACHMENT_TYPES.register("collapse",
            () -> AttachmentType.builder(() -> new CollapseValue(60, 1, 1, null)).serialize(CollapseValue.CODEC).build()
    );
    public static final Supplier<AttachmentType<TickableValue>> BUBBLE_SHIELD = ATTACHMENT_TYPES.register("bubble_shield",
            () -> AttachmentType.builder(() -> new TickableValue(100)).serialize(TickableValue.CODEC).build()
            );

    public static void init(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }
}
