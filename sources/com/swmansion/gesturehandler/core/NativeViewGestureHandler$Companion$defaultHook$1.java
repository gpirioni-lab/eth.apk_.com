package com.swmansion.gesturehandler.core;

import android.view.MotionEvent;
import com.swmansion.gesturehandler.core.NativeViewGestureHandler;

/* compiled from: NativeViewGestureHandler.kt */
public final class NativeViewGestureHandler$Companion$defaultHook$1 implements NativeViewGestureHandler.NativeViewGestureHandlerHook {
    NativeViewGestureHandler$Companion$defaultHook$1() {
    }

    public void afterGestureEnd(MotionEvent motionEvent) {
        NativeViewGestureHandler.NativeViewGestureHandlerHook.DefaultImpls.afterGestureEnd(this, motionEvent);
    }

    public boolean canBegin() {
        return NativeViewGestureHandler.NativeViewGestureHandlerHook.DefaultImpls.canBegin(this);
    }

    public void handleEventBeforeActivation(MotionEvent motionEvent) {
        NativeViewGestureHandler.NativeViewGestureHandlerHook.DefaultImpls.handleEventBeforeActivation(this, motionEvent);
    }

    public boolean shouldCancelRootViewGestureHandlerIfNecessary() {
        return NativeViewGestureHandler.NativeViewGestureHandlerHook.DefaultImpls.shouldCancelRootViewGestureHandlerIfNecessary(this);
    }

    public boolean shouldRecognizeSimultaneously(GestureHandler gestureHandler) {
        return NativeViewGestureHandler.NativeViewGestureHandlerHook.DefaultImpls.shouldRecognizeSimultaneously(this, gestureHandler);
    }

    public boolean wantsToHandleEventBeforeActivation() {
        return NativeViewGestureHandler.NativeViewGestureHandlerHook.DefaultImpls.wantsToHandleEventBeforeActivation(this);
    }
}
