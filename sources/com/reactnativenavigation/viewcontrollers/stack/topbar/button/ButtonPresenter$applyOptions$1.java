package com.reactnativenavigation.viewcontrollers.stack.topbar.button;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ButtonPresenter.kt */
final class ButtonPresenter$applyOptions$1 extends Lambda implements Function1 {
    final /* synthetic */ ButtonPresenter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ButtonPresenter$applyOptions$1(ButtonPresenter buttonPresenter) {
        super(1);
        this.this$0 = buttonPresenter;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((View) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        this.this$0.applyTestId(view);
        this.this$0.applyTextColor(view);
        this.this$0.applyAllCaps(view);
    }
}
