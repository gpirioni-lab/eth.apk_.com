package com.reactnativenavigation.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class NavigationModule$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ NavigationModule f$0;
    public final /* synthetic */ ReadableMap f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ Promise f$3;

    public /* synthetic */ NavigationModule$$ExternalSyntheticLambda11(NavigationModule navigationModule, ReadableMap readableMap, String str, Promise promise) {
        this.f$0 = navigationModule;
        this.f$1 = readableMap;
        this.f$2 = str;
        this.f$3 = promise;
    }

    public final void run() {
        this.f$0.lambda$dismissAllModals$10(this.f$1, this.f$2, this.f$3);
    }
}
