package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import io.github.magishanpixel.hallowedcrafted.mobeffect.BlightMobEffect;
import io.github.magishanpixel.hallowedcrafted.mobeffect.EmptyMobEffect;
import io.github.magishanpixel.hallowedcrafted.mobeffect.SoulBrandMobEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(Registries.MOB_EFFECT, MGNConstants.MOD_ID);

    public static final Holder<MobEffect> SOUL_BRAND_BUILDUP = emptyEffect("soul_brand_buildup", MobEffectCategory.HARMFUL, 0xe57878);
    public static final Holder<MobEffect> SOUL_BRAND_COOLDOWN = emptyEffect("soul_brand_cooldown", MobEffectCategory.BENEFICIAL, 0x140808);
    public static final Holder<MobEffect> SOUL_BRANDED = MOB_EFFECTS.register("soul_branded", () -> new SoulBrandMobEffect(MobEffectCategory.HARMFUL, 0x970505));
    public static final Holder<MobEffect> STAINED_SCIMITAR_STACK = emptyEffect("stained_scimitar_stack", MobEffectCategory.BENEFICIAL, 0xfffff);
    public static final Holder<MobEffect> BLIGHT = MOB_EFFECTS.register("blight", () -> new BlightMobEffect(MobEffectCategory.HARMFUL, 0xfffff));

    private static Holder<MobEffect> emptyEffect(String name, MobEffectCategory category, int col) {
        return MOB_EFFECTS.register(name, () -> new EmptyMobEffect(category, col));
    }


    public static void init(IEventBus bus) {
        MOB_EFFECTS.register(bus);
    }
}
