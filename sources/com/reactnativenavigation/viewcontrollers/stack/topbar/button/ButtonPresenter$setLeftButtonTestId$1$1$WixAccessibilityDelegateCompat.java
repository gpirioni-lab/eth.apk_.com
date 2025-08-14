package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonPresenter.kt */
public final class ButtonPresenter$setLeftButtonTestId$1$1$WixAccessibilityDelegateCompat extends AccessibilityDelegateCompat {
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Intrinsics.checkNotNullParameter(view, "host");
        Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "info");
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        String str = (String) view.getTag();
        if (str != null) {
            accessibilityNodeInfoCompat.setViewIdResourceName(str);
        }
    }
}
