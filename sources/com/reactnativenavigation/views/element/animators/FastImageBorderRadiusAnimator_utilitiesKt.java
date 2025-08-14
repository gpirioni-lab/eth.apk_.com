package com.reactnativenavigation.views.element.animators;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.views.view.ReactViewGroup;
import com.reactnativenavigation.R;
import com.reactnativenavigation.react.ReactView;
import com.reactnativenavigation.utils.ReactViewGroupKt;
import com.reactnativenavigation.utils.ViewTags;
import com.reactnativenavigation.viewcontrollers.viewcontroller.overlay.OverlayLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FastImageBorderRadiusAnimator+utilities.kt */
public final class FastImageBorderRadiusAnimator_utilitiesKt {
    public static final float getInheritedBorderRadius(FastImageBorderRadiusAnimator fastImageBorderRadiusAnimator, View view) {
        Intrinsics.checkNotNullParameter(fastImageBorderRadiusAnimator, "<this>");
        Intrinsics.checkNotNullParameter(view, "v");
        if ((view instanceof ReactView) || (view instanceof OverlayLayout)) {
            return 0.0f;
        }
        float borderRadius = getBorderRadius(view);
        if (borderRadius > 0.0f) {
            return borderRadius;
        }
        ViewGroup originalParent = getOriginalParent(view);
        if (originalParent == null) {
            return 0.0f;
        }
        return getInheritedBorderRadius(fastImageBorderRadiusAnimator, originalParent);
    }

    private static final float getBorderRadius(View view) {
        if (view instanceof ReactViewGroup) {
            ReactViewGroup reactViewGroup = (ReactViewGroup) view;
            if (ReactViewGroupKt.getBorderRadius(reactViewGroup) > 0.0f && Intrinsics.areEqual(reactViewGroup.getOverflow(), "hidden")) {
                return ReactViewGroupKt.getBorderRadius(reactViewGroup);
            }
        }
        return 0.0f;
    }

    private static final ViewGroup getOriginalParent(View view) {
        if (view.getParent() == null) {
            return null;
        }
        int i = R.id.original_parent;
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) ViewTags.get(view, i, (ViewGroup) parent);
    }
}
