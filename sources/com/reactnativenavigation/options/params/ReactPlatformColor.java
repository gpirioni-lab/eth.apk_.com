package com.reactnativenavigation.options.params;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactPlatformColor.kt */
public final class ReactPlatformColor extends Colour {
    private final ReadableMap paths;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ReactPlatformColor(com.facebook.react.bridge.ReadableMap r3) {
        /*
            r2 = this;
            java.lang.String r0 = "paths"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Integer r0 = com.reactnativenavigation.options.params.ReactPlatformColorKt.parsePlatformColor(r3)
            java.lang.String r1 = "access$parsePlatformColor(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.intValue()
            r2.<init>(r0)
            r2.paths = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.options.params.ReactPlatformColor.<init>(com.facebook.react.bridge.ReadableMap):void");
    }

    public Integer get() {
        Integer access$parsePlatformColor = ReactPlatformColorKt.parsePlatformColor(this.paths);
        Intrinsics.checkNotNullExpressionValue(access$parsePlatformColor, "access$parsePlatformColor(...)");
        return access$parsePlatformColor;
    }

    public Integer get(Integer num) {
        try {
            return ReactPlatformColorKt.parsePlatformColor(this.paths);
        } catch (Exception unused) {
            return num;
        }
    }
}
