package com.reactnativenavigation.viewcontrollers.viewcontroller;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NoOpYellowBoxDelegate.kt */
public final class NoOpYellowBoxDelegate extends YellowBoxDelegate {
    public void onChildViewAdded(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "parent");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NoOpYellowBoxDelegate(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
