package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class CharFont {
    public int boldFontId;
    public char c;
    public int fontId;

    public CharFont(char ch, int f) {
        this(ch, f, f);
    }

    public CharFont(char ch, int f, int bf) {
        this.c = ch;
        this.fontId = f;
        this.boldFontId = bf;
    }
}
