package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.attachmenttype.HallowedValues;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MGNConstants.MOD_ID);

    public static final Supplier<AttachmentType<HallowedValues>> HALLOWED_VALUES = ATTACHMENT_TYPES.register("hallowed_values", () -> AttachmentType.builder(HallowedValues::new).build());

    public static void init(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }
}
