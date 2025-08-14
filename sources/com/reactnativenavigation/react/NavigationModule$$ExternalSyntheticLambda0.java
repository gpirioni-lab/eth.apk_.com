package com.reactnativenavigation.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class NavigationModule$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ NavigationModule f$0;
    public final /* synthetic */ ReadableArray f$1;
    public final /* synthetic */ String f$2;
    public final /* synthetic */ String f$3;
    public final /* synthetic */ Promise f$4;

    public /* synthetic */ NavigationModule$$ExternalSyntheticLambda0(NavigationModule navigationModule, ReadableArray readableArray, String str, String str2, Promise promise) {
        this.f$0 = navigationModule;
        this.f$1 = readableArray;
        this.f$2 = str;
        this.f$3 = str2;
        this.f$4 = promise;
    }

    public final void run() {
        this.f$0.lambda$setStackRoot$4(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
