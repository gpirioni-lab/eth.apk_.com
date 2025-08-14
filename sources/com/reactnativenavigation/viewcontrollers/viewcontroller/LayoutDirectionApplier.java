package com.reactnativenavigation.viewcontrollers.viewcontroller;

import com.facebook.react.ReactInstanceManager;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.reactnativenavigation.options.Options;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayoutDirectionApplier.kt */
public final class LayoutDirectionApplier {
    public final void apply(ViewController<?> viewController, Options options, ReactInstanceManager reactInstanceManager) {
        Intrinsics.checkNotNullParameter(viewController, "root");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(reactInstanceManager, "instanceManager");
        if (options.layout.direction.hasValue() && reactInstanceManager.getCurrentReactContext() != null) {
            viewController.getActivity().getWindow().getDecorView().setLayoutDirection(options.layout.direction.get());
            I18nUtil.getInstance().allowRTL(reactInstanceManager.getCurrentReactContext(), options.layout.direction.isRtl());
            I18nUtil.getInstance().forceRTL(reactInstanceManager.getCurrentReactContext(), options.layout.direction.isRtl());
        }
    }
}
