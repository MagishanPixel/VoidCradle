package io.github.magishanpixel.void_cradle.compat;

import io.github.magishanpixel.void_cradle.init.ModAttachmentTypes;
import io.github.magishanpixel.void_cradle.init.ModItems;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec2;
import snownee.jade.api.*;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.IElement;
import snownee.jade.api.ui.IElementHelper;

import java.text.DecimalFormat;

@WailaPlugin
public class VoidCradleJade implements IWailaPlugin {
    private static final ResourceLocation VOID_CRADLE_ID = MGNConstants.newId("void_cradle_id");
    // I just found out this thing by reading the code on https://github.com/MehVahdJukaar/DuMmmMmmy bruh...
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#.##");

    @Override
    public void register(IWailaCommonRegistration reg) {
        reg.registerEntityDataProvider(VoidCradleComponentProvider.INSTANCE, LivingEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration reg) {
        reg.registerEntityComponent(VoidCradleComponentProvider.INSTANCE, LivingEntity.class);
    }

    public enum VoidCradleComponentProvider implements IEntityComponentProvider, IServerDataProvider<EntityAccessor> {
        INSTANCE;
        @Override
        public void appendTooltip(ITooltip tooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
            CompoundTag comp = entityAccessor.getServerData();

            if (comp.contains("collapse_damage")) {
                IElementHelper elements = IElementHelper.get();
                IElement collapseIco = elements.item(ModItems.COLLAPSE_ICON.toStack(), 0.5f).size(new Vec2(10f, 10f)).translate(new Vec2(0f, -1f));
                tooltip.add(collapseIco);
                tooltip.append(Component.literal(DECIMAL_FORMAT.format(comp.getDouble("collapse_damage"))));
            }
        }

        @Override
        public void appendServerData(CompoundTag compoundTag, EntityAccessor entityAccessor) {
            Entity targEntity = entityAccessor.getEntity();

            if (targEntity.hasData(ModAttachmentTypes.COLLAPSE)) {
                compoundTag.putDouble("collapse_damage", targEntity.getData(ModAttachmentTypes.COLLAPSE).getDmg());
            }

        }

        @Override
        public ResourceLocation getUid() {
            return VOID_CRADLE_ID;
        }
    }
}
