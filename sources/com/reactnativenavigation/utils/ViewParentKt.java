package com.reactnativenavigation.utils;

import android.view.View;
import android.view.ViewParent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewParent.kt */
public final class ViewParentKt {
    public static final float getScaleX(ViewParent viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "<this>");
        return ((View) viewParent).getScaleX();
    }

    public static final float getScaleY(ViewParent viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "<this>");
        return ((View) viewParent).getScaleY();
    }
}
