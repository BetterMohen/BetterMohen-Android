package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class TextCircledAtom extends Atom {
    private Atom at;

    public TextCircledAtom(Atom at) {
        this.at = at;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = SymbolAtom.get("bigcirc").createBox(env);
        boxCreateBox.setShift(SpaceAtom.getFactor(1, env) * (-0.07f));
        HorizontalBox horizontalBox = new HorizontalBox(this.at.createBox(env), boxCreateBox.getWidth(), 2);
        horizontalBox.add(new StrutBox(-horizontalBox.getWidth(), 0.0f, 0.0f, 0.0f));
        horizontalBox.add(boxCreateBox);
        return horizontalBox;
    }
}
