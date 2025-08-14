package com.reactnativenavigation.utils;

import android.view.View;
import android.view.ViewParent;
import com.reactnativenavigation.react.ReactView;
import com.reactnativenavigation.viewcontrollers.viewcontroller.overlay.OverlayLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageUtils.kt */
public final class ImageUtilsKt {
    public static final boolean areDimensionsWithInheritedScaleEqual(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "a");
        Intrinsics.checkNotNullParameter(view2, "b");
        Scale computeInheritedScale = computeInheritedScale(view);
        float component1 = computeInheritedScale.component1();
        float component2 = computeInheritedScale.component2();
        Scale computeInheritedScale2 = computeInheritedScale(view2);
        float component12 = computeInheritedScale2.component1();
        float component22 = computeInheritedScale2.component2();
        if (((float) view.getWidth()) * component1 == ((float) view2.getWidth()) * component12) {
            if (((float) view.getHeight()) * component2 == ((float) view2.getHeight()) * component22) {
                return true;
            }
        }
        return false;
    }

    public static final Scale computeInheritedScale(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        ViewParent parent = view.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        return computeInheritedScale(parent, new Scale(view.getScaleX(), view.getScaleY()));
    }

    private static final Scale computeInheritedScale(ViewParent viewParent, Scale scale) {
        if ((viewParent instanceof ReactView) || (viewParent instanceof OverlayLayout) || viewParent.getParent() == null) {
            return scale;
        }
        ViewParent parent = viewParent.getParent();
        Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
        return computeInheritedScale(parent, new Scale(scale.getX() * ViewParentKt.getScaleX(viewParent), scale.getY() * ViewParentKt.getScaleY(viewParent)));
    }
}
