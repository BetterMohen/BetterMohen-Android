package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class Metrics {
    private final float d;
    private final float h;
    private final float i;
    private final float s;
    private final float w;

    public Metrics(float w, float h, float d, float i, float factor, float size) {
        this.w = w * factor;
        this.h = h * factor;
        this.d = d * factor;
        this.i = i * factor;
        this.s = size;
    }

    public float getWidth() {
        return this.w;
    }

    public float getHeight() {
        return this.h;
    }

    public float getDepth() {
        return this.d;
    }

    public float getItalic() {
        return this.i;
    }

    public float getSize() {
        return this.s;
    }
}
