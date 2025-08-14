package com.reactnativenavigation.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class NavigationModule$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ NavigationModule f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ ReadableMap f$2;
    public final /* synthetic */ String f$3;
    public final /* synthetic */ Promise f$4;

    public /* synthetic */ NavigationModule$$ExternalSyntheticLambda2(NavigationModule navigationModule, String str, ReadableMap readableMap, String str2, Promise promise) {
        this.f$0 = navigationModule;
        this.f$1 = str;
        this.f$2 = readableMap;
        this.f$3 = str2;
        this.f$4 = promise;
    }

    public final void run() {
        this.f$0.lambda$dismissModal$9(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
