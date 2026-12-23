package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class CharAtom extends CharSymbol {
    private final char c;
    private String textStyle;

    public CharAtom(char c, String textStyle) {
        this.c = c;
        this.textStyle = textStyle;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        String textStyle;
        if (this.textStyle == null && (textStyle = env.getTextStyle()) != null) {
            this.textStyle = textStyle;
        }
        boolean smallCap = env.getSmallCap();
        CharBox charBox = new CharBox(getChar(env.getTeXFont(), env.getStyle(), smallCap));
        return (smallCap && Character.isLowerCase(this.c)) ? new ScaleBox(charBox, 0.800000011920929d, 0.800000011920929d) : charBox;
    }

    public char getCharacter() {
        return this.c;
    }

    private Char getChar(TeXFont tf, int style, boolean smallCap) {
        char upperCase = this.c;
        if (smallCap && Character.isLowerCase(upperCase)) {
            upperCase = Character.toUpperCase(this.c);
        }
        String str = this.textStyle;
        if (str == null) {
            return tf.getDefaultChar(upperCase, style);
        }
        return tf.getChar(upperCase, str, style);
    }

    @Override // com.tianshaokai.jlatexmath.core.CharSymbol
    public CharFont getCharFont(TeXFont tf) {
        return getChar(tf, 0, false).getCharFont();
    }

    public String toString() {
        return "CharAtom: '" + this.c + "'";
    }
}
