package com.google.android.gms.common.data;

import com.itextpdf.text.pdf.XfaForm;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        XfaForm.Stack2 stack2 = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            stack2.add(arrayList.get(i).freeze());
        }
        return stack2;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        XfaForm.Stack2 stack2 = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            stack2.add(it.next().freeze());
        }
        return stack2;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        XfaForm.Stack2 stack2 = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            stack2.add(e.freeze());
        }
        return stack2;
    }
}
