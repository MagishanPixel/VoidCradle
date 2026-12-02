package io.github.magishanpixel.void_cradle.misc;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.function.Supplier;

public class VoidTooltip {

    private final Supplier<Double> minStackSupp;
    private final Supplier<Double> addStackSupp;
    private final boolean isPercentage;
    private final String strTr;
    private final boolean isStackLine;
    private final boolean asDouble;

    public VoidTooltip(String strTr, Supplier<Double> minStack, Supplier<Double> addStack, boolean isPercentage, boolean isStackLine, boolean asDouble) {
        this.strTr = strTr;
        this.minStackSupp = minStack;
        this.addStackSupp = addStack;
        this.isPercentage = isPercentage;
        this.isStackLine = isStackLine;
        this.asDouble = asDouble;
    }

    public static class Builder {
        private String str = "";
        private Supplier<Double> minStack = () -> -1d;
        private Supplier<Double> addStack = () -> -1d;
        private boolean isPercentage = false;
        private boolean isStackLine = false;
        private boolean asDouble = false;

        public Builder setPercentage() {
            this.isPercentage = true;
            return this;
        }

        public Builder setMin(Supplier<Double> v) {
            this.minStack = v;
            return this;
        }

        public Builder setAdds(Supplier<Double> v) {
            this.addStack = v;
            return this;
        }

        public Builder setMin(double v) {
            this.minStack = () -> v;
            return this;
        }

        public Builder setAdds(double v) {
            this.addStack = () -> v;
            return this;
        }

        public Builder setTranslate(String v) {
            this.str = v;
            return this;
        }

        public Builder setLineAsStack() {
            this.isStackLine = true;
            return this;
        }

        public Builder asDouble() {
            this.asDouble = true;
            return this;
        }

        public VoidTooltip build() {
            return new VoidTooltip(str,minStack, addStack, isPercentage, isStackLine, asDouble);
        }
    }

    public static VoidTooltip basicTooltip(String str) {

        return new VoidTooltip(str, () -> -1d, () -> -1d, false, false, false);
    }

    public Component createTooltip(int currStack) {
        if (!isStackLine) {
            return Component.translatable(strTr);
        }

        String strPercent = isPercentage ? "%" : "";

        MutableComponent stackComp;

        double minStack = minStackSupp.get();
        double addStack = addStackSupp.get();

        String strNum;
        String strAdds;
        String strTotals;

        if (asDouble) {
            strNum = String.valueOf(minStack);
            strAdds = String.valueOf(addStack);
            strTotals = String.valueOf(minStack + (addStack * currStack));
        } else {
            strNum = String.valueOf((int) minStack);
            strAdds = String.valueOf((int) addStack);
            strTotals = String.valueOf((int) (minStack + (addStack * currStack)));
        }

        if (!Screen.hasShiftDown()) {
            stackComp = Component.literal(strNum + strPercent).withStyle(v -> v.withColor(0xe5cb3b));
            stackComp.append(Component.literal(" (+" + strAdds + strPercent + " ").withStyle(ChatFormatting.DARK_GRAY));
            stackComp.append(Component.translatable("item.void_cradle.voiditems.perstack").withStyle(ChatFormatting.DARK_GRAY));
            stackComp.append(Component.literal(")").withStyle(ChatFormatting.DARK_GRAY));
        } else {
            stackComp = Component.literal(strTotals + strPercent).withStyle(v -> v.withColor(0xe5cb3b));
        }

        Component resComp = Component.translatable(strTr, stackComp).withStyle(ChatFormatting.GRAY);

        return resComp;
    }

    public static Builder builder() {
        return new Builder();
    }
}
