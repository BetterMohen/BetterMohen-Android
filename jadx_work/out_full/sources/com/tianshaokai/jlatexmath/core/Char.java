package com.tianshaokai.jlatexmath.core;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public class Char {
    private final char c;
    private final Typeface font;
    private final int fontCode;
    private final Metrics m;

    public Char(char c, Typeface f, int fc, Metrics m) {
        this.font = f;
        this.fontCode = fc;
        this.c = c;
        this.m = m;
    }

    public CharFont getCharFont() {
        return new CharFont(this.c, this.fontCode);
    }

    public char getChar() {
        return this.c;
    }

    public Typeface getFont() {
        return this.font;
    }

    public int getFontCode() {
        return this.fontCode;
    }

    public float getWidth() {
        return this.m.getWidth();
    }

    public float getItalic() {
        return this.m.getItalic();
    }

    public float getHeight() {
        return this.m.getHeight();
    }

    public float getDepth() {
        return this.m.getDepth();
    }

    public Metrics getMetrics() {
        return this.m;
    }
}
