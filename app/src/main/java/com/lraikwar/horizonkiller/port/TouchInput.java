package com.lraikwar.horizonkiller.port;

public final class TouchInput {
    public float x, y;
    public boolean pressed;

    public void update(float x, float y, boolean pressed) {
        this.x = x;
        this.y = y;
        this.pressed = pressed;
    }
}
