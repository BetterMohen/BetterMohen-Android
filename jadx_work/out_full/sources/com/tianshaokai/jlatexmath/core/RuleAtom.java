package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class RuleAtom extends Atom {
    private float h;
    private SpaceAtom height;
    private int hunit;
    private float r;
    private SpaceAtom raise;
    private int runit;
    private float w;
    private SpaceAtom width;
    private int wunit;

    public RuleAtom(int wunit, float width, int hunit, float height, int runit, float raise) {
        this.wunit = wunit;
        this.hunit = hunit;
        this.runit = runit;
        this.w = width;
        this.h = height;
        this.r = raise;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new HorizontalRule(this.h * SpaceAtom.getFactor(this.hunit, env), this.w * SpaceAtom.getFactor(this.wunit, env), this.r * SpaceAtom.getFactor(this.runit, env));
    }
}
