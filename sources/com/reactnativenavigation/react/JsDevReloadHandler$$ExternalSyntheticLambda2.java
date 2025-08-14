package com.reactnativenavigation.react;

import com.reactnativenavigation.react.JsDevReloadHandler;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class JsDevReloadHandler$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ JsDevReloadHandler.ReloadListener f$0;

    public /* synthetic */ JsDevReloadHandler$$ExternalSyntheticLambda2(JsDevReloadHandler.ReloadListener reloadListener) {
        this.f$0 = reloadListener;
    }

    public final void run() {
        this.f$0.onReload();
    }
}
