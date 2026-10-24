package io.github.magishanpixel.riskofthings.init;

import io.github.magishanpixel.riskofthings.attachmenttype.RiskValues;
import io.github.magishanpixel.riskofthings.attachmenttype.NightmareDemonValue;
import io.github.magishanpixel.riskofthings.attachmenttype.ReserveHealValue;
import io.github.magishanpixel.riskofthings.attachmenttype.SanguineChaliceValue;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachmentTypes {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MGNConstants.MOD_ID);

    public static final Supplier<AttachmentType<RiskValues>> ABILITY_VALUES = ATTACHMENT_TYPES.register("ability_values", () -> AttachmentType.builder(RiskValues::new).build());

    public static final Supplier<AttachmentType<NightmareDemonValue>> NIGHTMARE_DEMON_HEALTH = ATTACHMENT_TYPES.register("nightmare_demon_health", () -> AttachmentType.builder(() -> new NightmareDemonValue(null)).serialize(NightmareDemonValue.CODEC).build());
    public static final Supplier<AttachmentType<SanguineChaliceValue>> SANGUINE_CHALICE_BLEED = ATTACHMENT_TYPES.register("sanguine_chalice_bleed", () -> AttachmentType.builder(() -> new SanguineChaliceValue(0, 0)).serialize(SanguineChaliceValue.CODEC).build());
    public static final Supplier<AttachmentType<ReserveHealValue>> RESERVE_HEAL = ATTACHMENT_TYPES.register("reserve_heal", () -> AttachmentType.builder(() -> new ReserveHealValue(0f)).serialize(ReserveHealValue.CODEC).build());

    public static void init(IEventBus bus) {
        ATTACHMENT_TYPES.register(bus);
    }
}
