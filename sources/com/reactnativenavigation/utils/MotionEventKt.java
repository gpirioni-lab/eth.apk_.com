package com.reactnativenavigation.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MotionEvent.kt */
public final class MotionEventKt {
    private static final Rect hitRect = new Rect();

    public static final Rect getHitRect() {
        return hitRect;
    }

    public static final boolean coordinatesInsideView(MotionEvent motionEvent, View view) {
        Intrinsics.checkNotNullParameter(motionEvent, "<this>");
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
        View childAt = viewGroup2 != null ? viewGroup2.getChildAt(0) : null;
        if (childAt instanceof ViewGroup) {
            viewGroup = (ViewGroup) childAt;
        }
        if (viewGroup != null) {
            view = viewGroup;
        }
        if (view != null) {
            view.getHitRect(hitRect);
        }
        return hitRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }
}
