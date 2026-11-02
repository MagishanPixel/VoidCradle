package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.attachmenttype.VoidValues;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MGNConstants.MOD_ID);

    public static final Supplier<AttachmentType<VoidValues>> ABILITY_VALUES = ATTACHMENT_TYPES.register("ability_values", () -> AttachmentType.builder(VoidValues::new).build());

    public static void init(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }
}
