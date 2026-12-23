package com.fasterxml.jackson.databind.deser.impl;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReadableObjectId {
    public final Object id;
    public Object item;

    public ReadableObjectId(Object obj) {
        this.id = obj;
    }

    public void bindItem(Object obj) throws IOException {
        if (this.item != null) {
            throw new IllegalStateException("Already had POJO for id (" + this.id.getClass().getName() + ") [" + this.id + LatexConstant.Bracket_Right);
        }
        this.item = obj;
    }
}
