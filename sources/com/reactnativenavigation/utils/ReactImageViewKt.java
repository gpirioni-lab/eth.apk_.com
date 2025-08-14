package com.reactnativenavigation.utils;

import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.react.views.image.ReactImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactImageView.kt */
public final class ReactImageViewKt {
    public static final float getCornerRadius(ReactImageView reactImageView) {
        Intrinsics.checkNotNullParameter(reactImageView, "<this>");
        RoundingParams roundingParams = ((GenericDraweeHierarchy) reactImageView.getHierarchy()).getRoundingParams();
        Intrinsics.checkNotNull(roundingParams);
        float[] cornersRadii = roundingParams.getCornersRadii();
        Intrinsics.checkNotNull(cornersRadii);
        return ArraysKt___ArraysKt.first(cornersRadii);
    }
}
