package io.github.magishanpixel.riskofthings.block.entity;

import io.github.magishanpixel.riskofthings.init.ModBlockEntities;
import io.github.magishanpixel.riskofthings.misc.MGNConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;

public class VoidCradleBlockEntity extends BlockEntity implements GeoBlockEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int age_disapp = 0;

    public VoidCradleBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.VOID_CRADLE.get(), pos, blockState);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

    }

    public void ageTick() {
        this.age_disapp++;
    }

    public int getAge() {
        return this.age_disapp;
    }

    public void shrinkTick() {
        this.age_disapp = 0;
    }

    public static void onTick(Level level, BlockPos pos, BlockState state, VoidCradleBlockEntity blockEntity) {
        blockEntity.ageTick();

        int stg = state.getValue()

        if (blockEntity.getAge() >= 20) {
            LootParams.Builder builder = new LootParams.Builder((ServerLevel) level);
            LootParams param = builder.create(LootContextParamSets.EMPTY);

            LootTable loot = level.getServer().reloadableRegistries().getLootTable(MGNConstants.LootTables.VOID_CRADLE);
            List<ItemStack> list = loot.getRandomItems(param);

            ItemStack resStack = list.getFirst();

            if (!resStack.isEmpty()) {
                Vec3 vPos = pos.getCenter().add(0, 0.5, 0);

                ItemEntity itemEntity = new ItemEntity(level, vPos.x(), vPos.y(), vPos.z(), resStack);

                itemEntity.setDeltaMovement(0, 0.5, 0);

                level.addFreshEntity(itemEntity);
            }


            level.destroyBlock(pos, false);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("age_disappear", age_disapp);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("age_disappear")) {
            this.age_disapp = tag.getInt("age_disappear");
        }
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
