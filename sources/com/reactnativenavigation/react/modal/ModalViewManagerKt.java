package com.reactnativenavigation.react.modal;

import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.facebook.infer.annotation.Assertions;
import com.reactnativenavigation.utils.SystemUiUtils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalViewManager.kt */
public final class ModalViewManagerKt {
    private static final String MODAL_MANAGER_NAME = "RNNModalViewManager";

    /* access modifiers changed from: private */
    public static final Point getModalHostSize(Activity activity) {
        Point point = new Point();
        Point point2 = new Point();
        Point point3 = new Point();
        Object systemService = activity.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) Assertions.assertNotNull((WindowManager) systemService)).getDefaultDisplay();
        defaultDisplay.getCurrentSizeRange(point, point2);
        defaultDisplay.getSize(point3);
        TypedArray obtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{16843277});
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int i = 0;
        if (obtainStyledAttributes.getBoolean(0, false)) {
            i = SystemUiUtils.getStatusBarHeight(activity);
        }
        if (point3.x < point3.y) {
            return new Point(point.x, point2.y + i);
        }
        return new Point(point2.x, point.y + i);
    }
}
