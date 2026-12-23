package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class StyleAtom extends Atom {
    private Atom at;
    private int style;

    public StyleAtom(int style, Atom at) {
        this.style = style;
        this.at = at;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        int style = env.getStyle();
        env.setStyle(this.style);
        Box boxCreateBox = this.at.createBox(env);
        env.setStyle(style);
        return boxCreateBox;
    }
}
