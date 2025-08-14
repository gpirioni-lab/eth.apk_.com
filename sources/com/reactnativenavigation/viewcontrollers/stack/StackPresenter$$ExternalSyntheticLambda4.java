package com.reactnativenavigation.viewcontrollers.stack;

import android.view.View;
import com.reactnativenavigation.utils.CollectionUtils;
import com.reactnativenavigation.viewcontrollers.stack.topbar.button.ButtonController;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class StackPresenter$$ExternalSyntheticLambda4 implements CollectionUtils.Apply {
    public final /* synthetic */ StackPresenter f$0;
    public final /* synthetic */ View f$1;
    public final /* synthetic */ ButtonController f$2;

    public /* synthetic */ StackPresenter$$ExternalSyntheticLambda4(StackPresenter stackPresenter, View view, ButtonController buttonController) {
        this.f$0 = stackPresenter;
        this.f$1 = view;
        this.f$2 = buttonController;
    }

    public final void on(Object obj) {
        this.f$0.lambda$setComponentsButtonController$8(this.f$1, this.f$2, (String) obj);
    }
}
