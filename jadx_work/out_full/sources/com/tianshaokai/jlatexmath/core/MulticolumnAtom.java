package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class MulticolumnAtom extends Atom {
    protected int afterVlines;
    protected int align;
    protected int beforeVlines;
    protected int col;
    protected Atom cols;
    protected int n;
    protected int row;
    protected float w = 0.0f;

    public MulticolumnAtom(int n, String align, Atom cols) {
        this.n = n < 1 ? 1 : n;
        this.cols = cols;
        this.align = parseAlign(align);
    }

    public void setWidth(float w) {
        this.w = w;
    }

    public int getSkipped() {
        return this.n;
    }

    public boolean hasRightVline() {
        return this.afterVlines != 0;
    }

    public void setRowColumn(int i, int j) {
        this.row = i;
        this.col = j;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }

    private int parseAlign(String str) {
        int length = str.length();
        int i = 2;
        int i2 = 0;
        boolean z = true;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == 'c') {
                i = 2;
                z = false;
            } else if (cCharAt == 'l') {
                i = 0;
                z = false;
            } else if (cCharAt == 'r') {
                z = false;
                i = 1;
            } else if (cCharAt == '|') {
                if (z) {
                    this.beforeVlines = 1;
                } else {
                    this.afterVlines = 1;
                }
                while (true) {
                    i2++;
                    if (i2 >= length) {
                        break;
                    }
                    if (str.charAt(i2) != '|') {
                        i2--;
                        break;
                    }
                    if (z) {
                        this.beforeVlines++;
                    } else {
                        this.afterVlines++;
                    }
                }
            }
            i2++;
        }
        return i;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box horizontalBox;
        if (this.w == 0.0f) {
            horizontalBox = this.cols.createBox(env);
        } else {
            horizontalBox = new HorizontalBox(this.cols.createBox(env), this.w, this.align);
        }
        horizontalBox.type = 12;
        return horizontalBox;
    }
}
