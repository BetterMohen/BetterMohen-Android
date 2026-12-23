package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class Dummy {
    private Atom el;
    private boolean textSymbol = false;
    private int type = -1;

    public Dummy(Atom a2) {
        this.el = a2;
    }

    public void setType(int t) {
        this.type = t;
    }

    public int getType() {
        return this.type;
    }

    public int getLeftType() {
        int i = this.type;
        return i >= 0 ? i : this.el.getLeftType();
    }

    public int getRightType() {
        int i = this.type;
        return i >= 0 ? i : this.el.getRightType();
    }

    public boolean isCharSymbol() {
        return this.el instanceof CharSymbol;
    }

    public CharFont getCharFont(TeXFont tf) {
        return ((CharSymbol) this.el).getCharFont(tf);
    }

    public void changeAtom(FixedCharAtom a2) {
        this.textSymbol = false;
        this.type = -1;
        this.el = a2;
    }

    public Box createBox(TeXEnvironment rs) {
        if (this.textSymbol) {
            ((CharSymbol) this.el).markAsTextSymbol();
        }
        Box boxCreateBox = this.el.createBox(rs);
        if (this.textSymbol) {
            ((CharSymbol) this.el).removeMark();
        }
        return boxCreateBox;
    }

    public void markAsTextSymbol() {
        this.textSymbol = true;
    }

    public boolean isKern() {
        return this.el instanceof SpaceAtom;
    }

    public void setPreviousAtom(Dummy prev) {
        Cloneable cloneable = this.el;
        if (cloneable instanceof Row) {
            ((Row) cloneable).setPreviousAtom(prev);
        }
    }
}
