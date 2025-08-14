package com.reactnativenavigation.react.modal;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.reactnativenavigation.utils.SystemUiUtils;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalFrameLayout.kt */
public final class ModalFrameLayout extends FrameLayout {
    private final ModalContentLayout modalContentLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalFrameLayout(ReactContext reactContext) {
        super(reactContext);
        boolean z;
        Window window;
        Intrinsics.checkNotNullParameter(reactContext, "context");
        ModalContentLayout modalContentLayout2 = new ModalContentLayout(reactContext);
        this.modalContentLayout = modalContentLayout2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        Activity currentActivity = reactContext.getCurrentActivity();
        int i = 0;
        if (currentActivity == null || (window = currentActivity.getWindow()) == null) {
            z = false;
        } else {
            Intrinsics.checkNotNull(window);
            z = SystemUiUtils.isTranslucent(window);
        }
        marginLayoutParams.topMargin = !z ? SystemUiUtils.getStatusBarHeight(reactContext.getCurrentActivity()) : i;
        Unit unit = Unit.INSTANCE;
        addView(modalContentLayout2, marginLayoutParams);
    }

    public final ModalContentLayout getModalContentLayout() {
        return this.modalContentLayout;
    }
}
