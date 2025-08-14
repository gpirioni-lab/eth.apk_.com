package com.reactnativenavigation.options.interpolators;

import android.animation.TimeInterpolator;

/* compiled from: DecelerateAccelerateInterpolator.kt */
public final class DecelerateAccelerateInterpolator implements TimeInterpolator {
    public float getInterpolation(float f) {
        return ((float) (Math.cos(((double) (f + ((float) 1))) * 3.141592653589793d) / ((double) 2.0f))) + 0.5f;
    }
}
