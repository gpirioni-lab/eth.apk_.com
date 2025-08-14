package com.reactnativenavigation.react.modal;

import android.app.Activity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.react.Constants;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import com.reactnativenavigation.viewcontrollers.viewcontroller.YellowBoxDelegate;
import com.reactnativenavigation.viewcontrollers.viewcontroller.overlay.ViewControllerOverlay;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModalLayoutController.kt */
public final class ModalLayoutController extends ViewController<ModalFrameLayout> {
    private final Function0 getHostId;
    private final ReactContext reactContext;

    public String getCurrentComponentName() {
        return "ModalLayoutController";
    }

    public final ReactContext getReactContext() {
        return this.reactContext;
    }

    public final Function0 getGetHostId() {
        return this.getHostId;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ModalLayoutController(ReactContext reactContext2, Activity activity, String str, YellowBoxDelegate yellowBoxDelegate, Options options, ViewControllerOverlay viewControllerOverlay, Function0 function0) {
        super(activity, str, yellowBoxDelegate, options, viewControllerOverlay);
        Intrinsics.checkNotNullParameter(reactContext2, "reactContext");
        Intrinsics.checkNotNullParameter(function0, "getHostId");
        this.reactContext = reactContext2;
        this.getHostId = function0;
    }

    public boolean isViewShown() {
        T t;
        if (!isDestroyed() && (t = this.view) != null) {
            Intrinsics.checkNotNull(t);
            if (((ModalFrameLayout) t).isShown()) {
                return true;
            }
        }
        return false;
    }

    public boolean isRendered() {
        return isViewCreated();
    }

    public ModalFrameLayout createView() {
        return new ModalFrameLayout(this.reactContext);
    }

    public void sendOnNavigationButtonPressed(String str) {
        if (Intrinsics.areEqual(str, Constants.HARDWARE_BACK_BUTTON_ID)) {
            UIManagerModule uIManagerModule = (UIManagerModule) this.reactContext.getNativeModule(UIManagerModule.class);
            EventDispatcher eventDispatcher = uIManagerModule != null ? uIManagerModule.getEventDispatcher() : null;
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new RequestCloseModalEvent(((Number) this.getHostId.invoke()).intValue()));
            }
        }
    }

    public final void sendShowEvent() {
        UIManagerModule uIManagerModule = (UIManagerModule) this.reactContext.getNativeModule(UIManagerModule.class);
        EventDispatcher eventDispatcher = uIManagerModule != null ? uIManagerModule.getEventDispatcher() : null;
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(new ShowModalEvent(((Number) this.getHostId.invoke()).intValue()));
        }
    }
}
