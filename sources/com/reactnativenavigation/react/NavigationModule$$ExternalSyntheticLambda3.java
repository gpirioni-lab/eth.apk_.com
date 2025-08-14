package com.reactnativenavigation.react;

import com.facebook.react.bridge.Promise;
import com.reactnativenavigation.options.LayoutNode;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class NavigationModule$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ NavigationModule f$0;
    public final /* synthetic */ LayoutNode f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ Promise f$3;

    public /* synthetic */ NavigationModule$$ExternalSyntheticLambda3(NavigationModule navigationModule, LayoutNode layoutNode, String str, Promise promise) {
        this.f$0 = navigationModule;
        this.f$1 = layoutNode;
        this.f$2 = str;
        this.f$3 = promise;
    }

    public final void run() {
        this.f$0.lambda$showOverlay$11(this.f$1, this.f$2, this.f$3);
    }
}
