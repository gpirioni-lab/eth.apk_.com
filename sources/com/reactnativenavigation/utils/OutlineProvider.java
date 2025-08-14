package com.reactnativenavigation.utils;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.reactnativenavigation.views.element.animators.ViewOutline;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutlineProvider.kt */
public final class OutlineProvider extends ViewOutlineProvider {
    private ViewOutline outline;
    private final View view;

    public OutlineProvider(View view2, ViewOutline viewOutline) {
        Intrinsics.checkNotNullParameter(view2, "view");
        Intrinsics.checkNotNullParameter(viewOutline, "outline");
        this.view = view2;
        this.outline = viewOutline;
    }

    public final float getRadius() {
        return this.outline.getRadius();
    }

    public void getOutline(View view2, Outline outline2) {
        Intrinsics.checkNotNullParameter(view2, "view");
        Intrinsics.checkNotNullParameter(outline2, "outline");
        outline2.setRoundRect(0, 0, MathKt__MathJVMKt.roundToInt(this.outline.getWidth()), MathKt__MathJVMKt.roundToInt(this.outline.getHeight()), this.outline.getRadius());
    }

    public final void update(ViewOutline viewOutline) {
        Intrinsics.checkNotNullParameter(viewOutline, "outline");
        this.outline = viewOutline;
        this.view.invalidateOutline();
    }
}
