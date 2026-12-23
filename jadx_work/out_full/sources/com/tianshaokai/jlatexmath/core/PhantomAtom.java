package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class PhantomAtom extends Atom implements Row {
    private boolean d;
    private RowAtom elements;
    private boolean h;
    private boolean w;

    public PhantomAtom(Atom el) {
        this.w = true;
        this.h = true;
        this.d = true;
        if (el == null) {
            this.elements = new RowAtom();
        } else {
            this.elements = new RowAtom(el);
        }
    }

    public PhantomAtom(Atom el, boolean width, boolean height, boolean depth) {
        this(el);
        this.w = width;
        this.h = height;
        this.d = depth;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.elements.createBox(env);
        return new StrutBox(this.w ? boxCreateBox.getWidth() : 0.0f, this.h ? boxCreateBox.getHeight() : 0.0f, this.d ? boxCreateBox.getDepth() : 0.0f, boxCreateBox.getShift());
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getLeftType() {
        return this.elements.getLeftType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public int getRightType() {
        return this.elements.getRightType();
    }

    @Override // com.tianshaokai.jlatexmath.core.Row
    public void setPreviousAtom(Dummy prev) {
        this.elements.setPreviousAtom(prev);
    }
}
