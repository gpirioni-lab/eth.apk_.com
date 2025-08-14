package com.reactnativenavigation.utils;

import android.content.res.Resources;

/* compiled from: PrimitiveExt.kt */
public final class PrimitiveExtKt {
    public static final int getDp(int i) {
        return (int) (((float) i) * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int getDp(float f) {
        return (int) (f * Resources.getSystem().getDisplayMetrics().density);
    }
}
