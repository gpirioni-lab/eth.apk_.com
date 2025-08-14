package com.reactnativenavigation.viewcontrollers.viewcontroller;

import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.react.CommandListener;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class RootPresenter$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ RootPresenter f$0;
    public final /* synthetic */ ViewController f$1;
    public final /* synthetic */ CommandListener f$2;
    public final /* synthetic */ ViewController f$3;
    public final /* synthetic */ Options f$4;

    public /* synthetic */ RootPresenter$$ExternalSyntheticLambda0(RootPresenter rootPresenter, ViewController viewController, CommandListener commandListener, ViewController viewController2, Options options) {
        this.f$0 = rootPresenter;
        this.f$1 = viewController;
        this.f$2 = commandListener;
        this.f$3 = viewController2;
        this.f$4 = options;
    }

    public final void run() {
        this.f$0.lambda$setRoot$0(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
