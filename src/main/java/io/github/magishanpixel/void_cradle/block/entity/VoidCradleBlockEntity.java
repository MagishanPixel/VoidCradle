package io.github.magishanpixel.void_cradle.block.entity;

import io.github.magishanpixel.void_cradle.block.VoidCradleBlock;
import io.github.magishanpixel.void_cradle.init.ModBlockEntities;
import io.github.magishanpixel.void_cradle.init.ModParticles;
import io.github.magishanpixel.void_cradle.misc.MGNConstants;
import io.github.magishanpixel.void_cradle.networking.S2C.VoidCradleMenuPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.List;

public class VoidCradleBlockEntity extends BlockEntity implements GeoBlockEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int age_disapp = 0;
    private boolean isClaimed = false;
    private boolean isPopping = false;

    private ItemStack resStack = ItemStack.EMPTY;

    @Nullable
    private List<ItemStack> prelistStacks;

    public static final Integer CLAIMING_AGE = 15;
    public static final Integer POPPED_AGE = 8;

    private static final RawAnimation POP_ANIM = RawAnimation.begin().thenPlay("animation.pop");

    public VoidCradleBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.VOID_CRADLE.get(), pos, blockState);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, v -> {
            VoidCradleBlockEntity blockEntity = v.getAnimatable();
            if (blockEntity.isClaimed) {

                return v.setAndContinue(POP_ANIM);
            }

            return PlayState.STOP;
        }).transitionLength(0));
    }

    public boolean canBePopWithKey() {
        return prelistStacks != null && !isClaimed();
    }

    public void markClaimed() {
        this.isClaimed = true;
    }

    private void markPop() {
        this.isPopping = true;
    }

    public boolean isPopping() {
        return isPopping;
    }

    public boolean isClaimed() {
        return isClaimed;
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

    public void forceOpen(int num) {
        if (prelistStacks != null) {
            if (num <= (prelistStacks.size() - 1)) {
                this.resStack = prelistStacks.get(num);
                level.setBlock(getBlockPos(), level.getBlockState(getBlockPos()).setValue(VoidCradleBlock.IS_CLAIMED, true), Block.UPDATE_ALL);
            }
        }
    }

    public static void onTick(Level level, BlockPos pos, BlockState state, VoidCradleBlockEntity blockEntity) {
        if (!blockEntity.isClaimed()) {
            blockEntity.markClaimed();

            if (blockEntity.resStack.isEmpty()) {
                LootParams.Builder builder = new LootParams.Builder((ServerLevel) level);
                LootParams param = builder.create(LootContextParamSets.EMPTY);

                LootTable loot = level.getServer().reloadableRegistries().getLootTable(MGNConstants.LootTables.VOID_CRADLE);
                List<ItemStack> list = loot.getRandomItems(param);

                blockEntity.resStack = list.getFirst();
            }
        }

        blockEntity.ageTick();

        if (blockEntity.getAge() >= CLAIMING_AGE && !blockEntity.isPopping) {
            blockEntity.shrinkTick();
            blockEntity.markPop();
        } else if (blockEntity.getAge() >= POPPED_AGE && blockEntity.isPopping) {
            if (!blockEntity.resStack.isEmpty()) {
                Vec3 vPos = pos.getCenter().add(0, 0.5, 0);

                ItemEntity itemEntity = new ItemEntity(level, vPos.x(), vPos.y(), vPos.z(), blockEntity.resStack.copy());
                itemEntity.setDeltaMovement(0, 0.5, 0);

                level.addFreshEntity(itemEntity);
            }

            ServerLevel serverLevel = (ServerLevel) level;

            Vec3 v = pos.getCenter();

            serverLevel.sendParticles(ModParticles.VOID_CRADLE_EXPLOSION.get(), v.x, v.y, v.z, 1, 0, 0, 0, 0);
            serverLevel.sendParticles(ModParticles.VOID_CRADLE_DUST.get(), v.x, v.y, v.z, serverLevel.random.nextIntBetweenInclusive(8, 16), 0, 0, 0, 0);

            level.destroyBlock(pos, false);

            return;
        }
        level.sendBlockUpdated(pos, state, state, Block.UPDATE_CLIENTS);
    }

    public void onEncrustedKey(Player plr) {
        ServerLevel serverLevel = (ServerLevel) getLevel();

        if (prelistStacks == null) {
            List<ItemStack> list = new ArrayList<>();

            LootParams.Builder builder = new LootParams.Builder(serverLevel);
            LootParams params = builder.create(LootContextParamSets.EMPTY);

            LootTable table = level.getServer().reloadableRegistries().getLootTable(MGNConstants.LootTables.VOID_CRADLE);

            for (int i = 1; i <= 3; i++) {
                List<ItemStack> res = table.getRandomItems(params);

                list.add(res.getFirst());
            }

            this.prelistStacks = list;

            MGNConstants.LOGGER.info("yippe!!! It pre generated!1!");
        }

        ItemStack stack1 = prelistStacks.get(0);
        ItemStack stack2 = prelistStacks.get(1);
        ItemStack stack3 = prelistStacks.get(2);

        PacketDistributor.sendToPlayer((ServerPlayer) plr, new VoidCradleMenuPacket(getBlockPos(), stack1, stack2, stack3));

    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("age_disappear", age_disapp);
        tag.putBoolean("marked_pop", isPopping);
        tag.putBoolean("marked_claimed", isClaimed);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("age_disappear")) {
            this.age_disapp = tag.getInt("age_disappear");
        }
        if (tag.contains("marked_pop")) {
            this.isPopping = tag.getBoolean("marked_pop");
        }
        if (tag.contains("marked_claimed")) {
            this.isClaimed = tag.getBoolean("marked_claimed");
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, registries);
        return tag;
    }

    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
