package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import com.reactnativenavigation.options.ButtonOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ButtonController.kt */
final class ButtonController$applyNavigationIcon$1 extends Lambda implements Function1 {
    final /* synthetic */ ButtonController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ButtonController$applyNavigationIcon$1(ButtonController buttonController) {
        super(1);
        this.this$0 = buttonController;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ButtonOptions) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(ButtonOptions buttonOptions) {
        Intrinsics.checkNotNullParameter(buttonOptions, "it");
        this.this$0.onPressListener.onPress(buttonOptions);
    }
}
