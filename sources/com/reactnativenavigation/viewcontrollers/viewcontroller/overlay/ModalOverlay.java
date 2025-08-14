package com.reactnativenavigation.viewcontrollers.viewcontroller.overlay;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalOverlay.kt */
public final class ModalOverlay extends ViewControllerOverlay {
    public CoordinatorLayout modalsLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalOverlay(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final CoordinatorLayout getModalsLayout() {
        CoordinatorLayout coordinatorLayout = this.modalsLayout;
        if (coordinatorLayout != null) {
            return coordinatorLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("modalsLayout");
        return null;
    }

    public final void setModalsLayout(CoordinatorLayout coordinatorLayout) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "<set-?>");
        this.modalsLayout = coordinatorLayout;
    }

    public void add(ViewGroup viewGroup, View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        super.add(getModalsLayout(), view, layoutParams);
    }
}
