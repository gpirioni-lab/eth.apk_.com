package com.reactnativenavigation.utils;

import android.view.View;
import android.view.ViewManager;
import android.view.ViewParent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExtensions.kt */
public final class ViewExtensionsKt {
    public static final Unit removeFromParent(View view) {
        ViewParent parent = view != null ? view.getParent() : null;
        ViewManager viewManager = parent instanceof ViewManager ? (ViewManager) parent : null;
        if (viewManager == null) {
            return null;
        }
        viewManager.removeView(view);
        return Unit.INSTANCE;
    }

    public static final boolean isRTL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getLayoutDirection() == 1;
    }

    public static final void resetViewProperties(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setX(0.0f);
        view.setY(0.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setRotation(0.0f);
    }
}
