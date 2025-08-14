package com.reactnativenavigation.react.modal;

import android.app.Activity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.reactnativenavigation.NavigationActivity;
import com.reactnativenavigation.options.AnimationsOptions;
import com.reactnativenavigation.options.ModalPresentationStyle;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.options.TransitionAnimationOptions;
import com.reactnativenavigation.options.TransitionAnimationOptionsKt;
import com.reactnativenavigation.options.params.Bool;
import com.reactnativenavigation.options.parsers.JSONParser;
import com.reactnativenavigation.react.CommandListenerAdapter;
import com.reactnativenavigation.viewcontrollers.navigator.Navigator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ReactModule(name = "RNNModalViewManager")
/* compiled from: ModalViewManager.kt */
public final class ModalViewManager extends ViewGroupManager<ModalHostLayout> {
    private final JSONParser jsonParser = new JSONParser();
    private final ReactContext reactContext;

    public String getName() {
        return "RNNModalViewManager";
    }

    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return ModalHostShadowNode.class;
    }

    public ModalViewManager(ReactContext reactContext2) {
        Intrinsics.checkNotNullParameter(reactContext2, "reactContext");
        this.reactContext = reactContext2;
    }

    public final ReactContext getReactContext() {
        return this.reactContext;
    }

    private final Navigator getNavigator() {
        Activity currentActivity = this.reactContext.getCurrentActivity();
        NavigationActivity navigationActivity = currentActivity instanceof NavigationActivity ? (NavigationActivity) currentActivity : null;
        if (navigationActivity == null || navigationActivity.isFinishing() || navigationActivity.isDestroyed()) {
            return null;
        }
        return navigationActivity.getNavigator();
    }

    /* access modifiers changed from: protected */
    public ModalHostLayout createViewInstance(ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "reactContext");
        return new ModalHostLayout(themedReactContext);
    }

    public LayoutShadowNode createShadowNodeInstance() {
        return new ModalHostShadowNode();
    }

    public void onDropViewInstance(ModalHostLayout modalHostLayout) {
        Intrinsics.checkNotNullParameter(modalHostLayout, "modal");
        super.onDropViewInstance(modalHostLayout);
        Navigator navigator = getNavigator();
        if (navigator != null) {
            navigator.dismissModal(modalHostLayout.getViewController().getId(), new CommandListenerAdapter());
            modalHostLayout.onDropInstance();
        }
    }

    /* access modifiers changed from: protected */
    public void onAfterUpdateTransaction(ModalHostLayout modalHostLayout) {
        Intrinsics.checkNotNullParameter(modalHostLayout, "modal");
        super.onAfterUpdateTransaction(modalHostLayout);
        Navigator navigator = getNavigator();
        if (navigator != null) {
            navigator.showModal(modalHostLayout.getViewController(), new CommandListenerAdapter(new ModalViewManager$onAfterUpdateTransaction$1(modalHostLayout)));
        }
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.builder().put(RequestCloseModalEvent.EVENT_NAME, MapBuilder.of("registrationName", "onRequestClose")).put(ShowModalEvent.EVENT_NAME, MapBuilder.of("registrationName", "onShow")).build();
    }

    @ReactProp(name = "animation")
    public final void setAnimation(ModalHostLayout modalHostLayout, ReadableMap readableMap) {
        Intrinsics.checkNotNullParameter(modalHostLayout, "modal");
        Intrinsics.checkNotNullParameter(readableMap, "animation");
        ModalLayoutController viewController = modalHostLayout.getViewController();
        Options options = new Options();
        JSONObject parse = this.jsonParser.parse(readableMap);
        TransitionAnimationOptions parseTransitionAnimationOptions = TransitionAnimationOptionsKt.parseTransitionAnimationOptions(parse.optJSONObject("showModal"));
        TransitionAnimationOptions parseTransitionAnimationOptions2 = TransitionAnimationOptionsKt.parseTransitionAnimationOptions(parse.optJSONObject("dismissModal"));
        AnimationsOptions animationsOptions = options.animations;
        animationsOptions.showModal = parseTransitionAnimationOptions;
        animationsOptions.dismissModal = parseTransitionAnimationOptions2;
        viewController.mergeOptions(options);
    }

    @ReactProp(name = "blurOnUnmount")
    public final void setBlurOnUnmount(ModalHostLayout modalHostLayout, boolean z) {
        Intrinsics.checkNotNullParameter(modalHostLayout, "modal");
        ModalLayoutController viewController = modalHostLayout.getViewController();
        Options options = new Options();
        options.modal.blurOnUnmount = new Bool(Boolean.valueOf(z));
        viewController.mergeOptions(options);
    }

    @ReactProp(name = "transparent")
    public final void setTransparent(ModalHostLayout modalHostLayout, boolean z) {
        Intrinsics.checkNotNullParameter(modalHostLayout, "modal");
        ModalLayoutController viewController = modalHostLayout.getViewController();
        Options options = new Options();
        options.modal.presentationStyle = z ? ModalPresentationStyle.OverCurrentContext : ModalPresentationStyle.None;
        viewController.mergeOptions(options);
    }
}
