package com.reactnativenavigation.options;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationOptions.kt */
/* synthetic */ class AnimationOptions$Companion$getAnimProp$5 extends FunctionReferenceImpl implements Function1 {
    public static final AnimationOptions$Companion$getAnimProp$5 INSTANCE = new AnimationOptions$Companion$getAnimProp$5();

    AnimationOptions$Companion$getAnimProp$5() {
        super(1, View.class, "getAlpha", "getAlpha()F", 0);
    }

    public final Float invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return Float.valueOf(view.getAlpha());
    }
}
