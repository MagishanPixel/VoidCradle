package io.github.magishanpixel.void_cradle.attachmenttype;

public class TickableValue {
    private int ticking;

    public TickableValue(int t) {
        this.ticking = t;
    }

    public int getTick() {
        return ticking;
    }

    public void tick() {
        this.ticking--;

        if (this.ticking < 0) {
            this.ticking = 0;
        }
    }

    public void setTick(int v) {
        this.ticking = v;
    }
}
