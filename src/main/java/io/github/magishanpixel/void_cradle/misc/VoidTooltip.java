package io.github.magishanpixel.void_cradle.misc;

import com.google.common.collect.ImmutableList;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class VoidTooltip {
    private final ImmutableList<Component> compList;
    private final int minStack;
    private final int addStack;
    private final boolean isPercentage;
    private final int targStackIndex;

    public VoidTooltip(ImmutableList<Component> compList, int minStack, int addStack, boolean isPercentage, int targIndex) {
        this.compList = compList;
        this.minStack = minStack;
        this.addStack = addStack;
        this.isPercentage = isPercentage;
        this.targStackIndex = targIndex;
    }

    public static class Builder {
        private ImmutableList.Builder<Component> list = new ImmutableList.Builder<>();
        private int currIndex = 0;
        private int minStack = -1;
        private int addStack = -1;
        private boolean isPercentage = false;
        private int targIndex = -1;

        public Builder setPercentage() {
            this.isPercentage = true;
            return this;
        }

        public Builder setMin(int v) {
            this.minStack = v;
            return this;
        }

        public Builder setAdds(int v) {
            this.addStack = v;
            return this;
        }

        public Builder addTooltip(Component v) {
            this.list.add(v);
            currIndex++;
            return this;
        }

        public Builder setLineAsStack() {
            this.list.add(Component.empty());
            this.targIndex = currIndex;
            currIndex++;
            return this;
        }

        public VoidTooltip build() {
            return new VoidTooltip(list.build(), minStack, addStack, isPercentage, targIndex);
        }
    }

    public static VoidTooltip basicTooltip(Component comp) {
        ImmutableList<Component> list = ImmutableList.<Component>builder().add(comp).build();

        return new VoidTooltip(list, -1, -1, false, -1);
    }

    public Component createTooltip(int currStack) {
        MutableComponent comp = Component.empty();
        for (int i = 0; i <= compList.size() - 1; i++) {
            if (targStackIndex != -1 && targStackIndex == i) {
                String strPercent = isPercentage ? "%" : "";

                if (!Screen.hasShiftDown()) {
                    comp.append(Component.literal(minStack + strPercent).withStyle(v -> v.withColor(0xe5cb3b)));
                    comp.append(Component.literal(" (+" + addStack + strPercent + " ").withStyle(ChatFormatting.DARK_GRAY));
                    comp.append(Component.translatable("item.void_cradle.voiditems.perstack").withStyle(ChatFormatting.DARK_GRAY));
                    comp.append(Component.literal(")").withStyle(ChatFormatting.DARK_GRAY));
                } else {
                    comp.append(Component.literal((minStack + (addStack * currStack)) + strPercent).withStyle(v -> v.withColor(0xe5cb3b)));
                }

            } else {
                comp.append(compList.get(i));
            }

            if (i < compList.size() - 1) {
                comp.append(" ");
            }
        }

        return comp;
    }

    public static Builder builder() {
        return new Builder();
    }
}
