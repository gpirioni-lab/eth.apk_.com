package com.reactnativenavigation.viewcontrollers.overlay;

import android.content.res.Configuration;
import android.view.ViewGroup;
import com.reactnativenavigation.react.CommandListener;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayManager.kt */
public final class OverlayManager {
    private final Map<String, ViewController<?>> overlayRegistry = new LinkedHashMap();

    /* JADX WARNING: type inference failed for: r5v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>, com.reactnativenavigation.views.BehaviourAdapter, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void show(android.view.ViewGroup r4, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r5, com.reactnativenavigation.react.CommandListener r6) {
        /*
            r3 = this;
            java.lang.String r0 = "overlaysContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "overlay"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 0
            r4.setVisibility(r0)
            java.util.Map<java.lang.String, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>> r0 = r3.overlayRegistry
            java.lang.String r1 = r5.getId()
            java.lang.String r2 = "getId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0.put(r1, r5)
            com.reactnativenavigation.viewcontrollers.overlay.OverlayManager$$ExternalSyntheticLambda0 r0 = new com.reactnativenavigation.viewcontrollers.overlay.OverlayManager$$ExternalSyntheticLambda0
            r0.<init>(r5, r6)
            r5.addOnAppearedListener(r0)
            android.view.ViewGroup r6 = r5.getView()
            com.reactnativenavigation.views.BehaviourDelegate r0 = new com.reactnativenavigation.views.BehaviourDelegate
            r0.<init>(r5)
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r5 = com.reactnativenavigation.utils.CoordinatorLayoutUtils.matchParentWithBehaviour(r0)
            r4.addView(r6, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.viewcontrollers.overlay.OverlayManager.show(android.view.ViewGroup, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.react.CommandListener):void");
    }

    /* access modifiers changed from: private */
    public static final void show$lambda$0(ViewController viewController, CommandListener commandListener) {
        Intrinsics.checkNotNullParameter(viewController, "$overlay");
        Intrinsics.checkNotNullParameter(commandListener, "$listener");
        viewController.onViewDidAppear();
        commandListener.onSuccess(viewController.getId());
    }

    public final void onConfigurationChanged(Configuration configuration) {
        for (ViewController onConfigurationChanged : this.overlayRegistry.values()) {
            onConfigurationChanged.onConfigurationChanged(configuration);
        }
    }

    public final void dismiss(ViewGroup viewGroup, String str, CommandListener commandListener) {
        Intrinsics.checkNotNullParameter(viewGroup, "overlaysContainer");
        Intrinsics.checkNotNullParameter(str, "componentId");
        Intrinsics.checkNotNullParameter(commandListener, "listener");
        ViewController remove = this.overlayRegistry.remove(str);
        if (remove == null) {
            commandListener.onError("Could not dismiss Overlay. Overlay with id " + str + " was not found.");
            return;
        }
        destroyOverlay(viewGroup, remove);
        commandListener.onSuccess(str);
    }

    public final void dismissAll(ViewGroup viewGroup, CommandListener commandListener) {
        Intrinsics.checkNotNullParameter(viewGroup, "overlaysContainer");
        Intrinsics.checkNotNullParameter(commandListener, "listener");
        destroy(viewGroup);
        commandListener.onSuccess("");
    }

    public final void destroy(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "overlaysContainer");
        Collection<ViewController<?>> values = this.overlayRegistry.values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
        for (ViewController viewController : values) {
            destroyOverlay(viewGroup, viewController);
            arrayList.add(viewController.getId());
        }
        for (String remove : CollectionsKt___CollectionsKt.toList(arrayList)) {
            this.overlayRegistry.remove(remove);
        }
    }

    public final int size() {
        return this.overlayRegistry.size();
    }

    public final ViewController<?> findControllerById(String str) {
        return this.overlayRegistry.get(str);
    }

    private final void destroyOverlay(ViewGroup viewGroup, ViewController<?> viewController) {
        viewController.destroy();
        if (isEmpty()) {
            viewGroup.setVisibility(8);
        }
    }

    private final boolean isEmpty() {
        return size() == 0;
    }

    public final void onHostPause() {
        for (ViewController onViewDisappear : this.overlayRegistry.values()) {
            onViewDisappear.onViewDisappear();
        }
    }

    public final void onHostResume() {
        for (ViewController onViewDidAppear : this.overlayRegistry.values()) {
            onViewDidAppear.onViewDidAppear();
        }
    }
}
