package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class UnderscoreAtom extends Atom {
    public static SpaceAtom w = new SpaceAtom(0, 0.7f, 0.0f, 0.0f);
    public static SpaceAtom s = new SpaceAtom(0, 0.06f, 0.0f, 0.0f);

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        float defaultRuleThickness = env.getTeXFont().getDefaultRuleThickness(env.getStyle());
        HorizontalBox horizontalBox = new HorizontalBox(s.createBox(env));
        horizontalBox.add(new HorizontalRule(defaultRuleThickness, w.createBox(env).getWidth(), 0.0f));
        return horizontalBox;
    }
}
