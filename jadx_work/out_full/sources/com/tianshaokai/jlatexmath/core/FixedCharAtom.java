package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class FixedCharAtom extends CharSymbol {
    private final CharFont cf;

    public FixedCharAtom(CharFont c) {
        this.cf = c;
    }

    @Override // com.tianshaokai.jlatexmath.core.CharSymbol
    public CharFont getCharFont(TeXFont tf) {
        return this.cf;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new CharBox(env.getTeXFont().getChar(this.cf, env.getStyle()));
    }
}
