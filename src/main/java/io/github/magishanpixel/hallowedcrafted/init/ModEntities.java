package io.github.magishanpixel.hallowedcrafted.init;

import io.github.magishanpixel.hallowedcrafted.entity.CorpseLilyEntity;
import io.github.magishanpixel.hallowedcrafted.entity.StainedScimitarEntity;
import io.github.magishanpixel.hallowedcrafted.misc.MGNConstants;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MGNConstants.MOD_ID);

    public static final Supplier<EntityType<StainedScimitarEntity>> STAINED_SCIMITAR = ENTITY_TYPES.register("stained_scimitar",
            () -> EntityType.Builder.<StainedScimitarEntity>of(StainedScimitarEntity::new, MobCategory.MISC).fireImmune()
                    .updateInterval(1)
                    .clientTrackingRange(8)
                    .sized(2, 1).build("stained_scimitar")
    );

    public static final Supplier<EntityType<CorpseLilyEntity>> CORPSE_LILY = ENTITY_TYPES.register("corpse_lily",
            () -> EntityType.Builder.<CorpseLilyEntity>of(CorpseLilyEntity::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(0.9f, 0.4f)
                    .build("corpse_lily")
            );

    public static void init(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }
}
