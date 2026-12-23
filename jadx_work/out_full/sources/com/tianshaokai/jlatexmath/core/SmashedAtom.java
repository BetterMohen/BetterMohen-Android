package com.tianshaokai.jlatexmath.core;

import com.itextpdf.text.html.HtmlTags;

/* JADX INFO: loaded from: classes2.dex */
public class SmashedAtom extends Atom {
    private Atom at;
    private boolean d;
    private boolean h;

    public SmashedAtom(Atom at, String opt) {
        this.h = true;
        this.d = true;
        this.at = at;
        if ("t".equals(opt)) {
            this.d = false;
        } else if (HtmlTags.B.equals(opt)) {
            this.h = false;
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.at.createBox(env);
        if (this.h) {
            boxCreateBox.setHeight(0.0f);
        }
        if (this.d) {
            boxCreateBox.setDepth(0.0f);
        }
        return boxCreateBox;
    }
}
