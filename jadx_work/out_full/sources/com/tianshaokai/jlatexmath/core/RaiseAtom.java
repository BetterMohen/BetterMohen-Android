package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class RaiseAtom extends Atom {
    private Atom base;
    private float d;
    private int dunit;
    private float h;
    private int hunit;
    private float r;
    private int runit;

    public RaiseAtom(Atom base, int runit, float r, int hunit, float h, int dunit, float d) {
        this.base = base;
        this.runit = runit;
        this.r = r;
        this.hunit = hunit;
        this.h = h;
        this.dunit = dunit;
        this.d = d;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.base.getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.base.getRightType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.base.createBox(env);
        int i = this.runit;
        if (i == -1) {
            boxCreateBox.setShift(0.0f);
        } else {
            boxCreateBox.setShift((-this.r) * SpaceAtom.getFactor(i, env));
        }
        if (this.hunit == -1) {
            return boxCreateBox;
        }
        HorizontalBox horizontalBox = new HorizontalBox(boxCreateBox);
        horizontalBox.setHeight(this.h * SpaceAtom.getFactor(this.hunit, env));
        int i2 = this.dunit;
        if (i2 == -1) {
            horizontalBox.setDepth(0.0f);
        } else {
            horizontalBox.setDepth(this.d * SpaceAtom.getFactor(i2, env));
        }
        return horizontalBox;
    }
}
