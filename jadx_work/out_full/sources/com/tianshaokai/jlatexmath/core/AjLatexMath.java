package com.tianshaokai.jlatexmath.core;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class AjLatexMath {
    private static Context mContext;
    private static Paint st;

    public static void init(Context context) {
        mContext = context;
        Paint paint = new Paint();
        st = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        st.setColor(-16777216);
        st.setStrokeWidth(0.0f);
        TeXFormula.getPartialTeXFormula("{x^{2}+ x-1= 0 }").setDEBUG(false);
    }

    public static AssetManager getAssetManager() {
        return mContext.getAssets();
    }

    public static void setColor(int color) {
        if (st == null) {
            init(mContext);
        }
        st.setColor(color);
    }

    public static Context getContext() {
        return mContext;
    }

    public static Paint getPaint() {
        return st;
    }

    public static float getLeading(float textSize) {
        st.setTextSize(textSize);
        return st.getFontSpacing();
    }
}
