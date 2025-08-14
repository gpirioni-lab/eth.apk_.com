package com.rncamerakit;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.UIManagerModule;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class RNCameraKitModule$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ UIManagerModule f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ ReadableMap f$2;
    public final /* synthetic */ Promise f$3;

    public /* synthetic */ RNCameraKitModule$$ExternalSyntheticLambda0(UIManagerModule uIManagerModule, int i, ReadableMap readableMap, Promise promise) {
        this.f$0 = uIManagerModule;
        this.f$1 = i;
        this.f$2 = readableMap;
        this.f$3 = promise;
    }

    public final void run() {
        RNCameraKitModule.capture$lambda$0(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
