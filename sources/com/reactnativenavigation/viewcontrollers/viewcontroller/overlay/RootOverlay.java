package com.reactnativenavigation.viewcontrollers.viewcontroller.overlay;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RootOverlay.kt */
public final class RootOverlay extends ViewControllerOverlay {
    private final ViewGroup contentLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RootOverlay(Context context, ViewGroup viewGroup) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "contentLayout");
        this.contentLayout = viewGroup;
    }

    public void add(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        super.add(this.contentLayout, view, layoutParams);
    }
}
