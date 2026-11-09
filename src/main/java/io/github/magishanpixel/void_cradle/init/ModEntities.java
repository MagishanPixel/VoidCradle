package io.github.magishanpixel.void_cradle.init;

import io.github.magishanpixel.void_cradle.entity.PlasmaBulletEntity;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.projectile.AbstractHurtingProjectile;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MGNConstants.MOD_ID);

    public static final Supplier<EntityType<PlasmaBulletEntity>> PLASMA_BULLET = ENTITY_TYPES.register("plasma_bullet",
            v -> EntityType.Builder.<PlasmaBulletEntity>of(PlasmaBulletEntity::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .clientTrackingRange(32)
                    .build("plasma_bullet")
    );

    public static void init(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }
}
