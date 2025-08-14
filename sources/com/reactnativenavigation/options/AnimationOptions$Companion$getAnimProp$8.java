package com.reactnativenavigation.options;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationOptions.kt */
/* synthetic */ class AnimationOptions$Companion$getAnimProp$8 extends FunctionReferenceImpl implements Function1 {
    public static final AnimationOptions$Companion$getAnimProp$8 INSTANCE = new AnimationOptions$Companion$getAnimProp$8();

    AnimationOptions$Companion$getAnimProp$8() {
        super(1, View.class, "getRotationX", "getRotationX()F", 0);
    }

    public final Float invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "p0");
        return Float.valueOf(view.getRotationX());
    }
}
