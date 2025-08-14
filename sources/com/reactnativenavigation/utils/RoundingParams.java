package com.reactnativenavigation.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundingParams.kt */
public final class RoundingParams {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* compiled from: RoundingParams.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.facebook.drawee.generic.RoundingParams fromCornersRadii(float f) {
            float[] fArr = new float[8];
            for (int i = 0; i < 8; i++) {
                fArr[i] = f;
            }
            com.facebook.drawee.generic.RoundingParams fromCornersRadii = com.facebook.drawee.generic.RoundingParams.fromCornersRadii(fArr);
            Intrinsics.checkNotNullExpressionValue(fromCornersRadii, "fromCornersRadii(...)");
            return fromCornersRadii;
        }
    }
}
