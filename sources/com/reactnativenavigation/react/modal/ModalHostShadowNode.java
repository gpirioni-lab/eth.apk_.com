package com.reactnativenavigation.react.modal;

import android.app.Activity;
import android.graphics.Point;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalViewManager.kt */
final class ModalHostShadowNode extends LayoutShadowNode {
    public void addChildAt(ReactShadowNodeImpl reactShadowNodeImpl, int i) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(reactShadowNodeImpl, "child");
        super.addChildAt(reactShadowNodeImpl, i);
        ThemedReactContext themedContext = getThemedContext();
        if (themedContext != null && (currentActivity = themedContext.getCurrentActivity()) != null) {
            Point access$getModalHostSize = ModalViewManagerKt.getModalHostSize(currentActivity);
            reactShadowNodeImpl.setStyleWidth((float) access$getModalHostSize.x);
            reactShadowNodeImpl.setStyleHeight((float) access$getModalHostSize.y);
        }
    }
}
