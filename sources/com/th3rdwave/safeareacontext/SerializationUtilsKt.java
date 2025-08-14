package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SerializationUtils.kt */
public abstract class SerializationUtilsKt {
    public static final WritableMap edgeInsetsToJsMap(EdgeInsets edgeInsets) {
        Intrinsics.checkNotNullParameter(edgeInsets, "insets");
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("top", (double) PixelUtil.toDIPFromPixel(edgeInsets.getTop()));
        createMap.putDouble("right", (double) PixelUtil.toDIPFromPixel(edgeInsets.getRight()));
        createMap.putDouble("bottom", (double) PixelUtil.toDIPFromPixel(edgeInsets.getBottom()));
        createMap.putDouble("left", (double) PixelUtil.toDIPFromPixel(edgeInsets.getLeft()));
        Intrinsics.checkNotNull(createMap);
        return createMap;
    }

    public static final Map edgeInsetsToJavaMap(EdgeInsets edgeInsets) {
        Intrinsics.checkNotNullParameter(edgeInsets, "insets");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("top", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getTop()))), TuplesKt.to("right", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getRight()))), TuplesKt.to("bottom", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getBottom()))), TuplesKt.to("left", Float.valueOf(PixelUtil.toDIPFromPixel(edgeInsets.getLeft()))));
    }

    public static final WritableMap rectToJsMap(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("x", (double) PixelUtil.toDIPFromPixel(rect.getX()));
        createMap.putDouble("y", (double) PixelUtil.toDIPFromPixel(rect.getY()));
        createMap.putDouble(Snapshot.WIDTH, (double) PixelUtil.toDIPFromPixel(rect.getWidth()));
        createMap.putDouble(Snapshot.HEIGHT, (double) PixelUtil.toDIPFromPixel(rect.getHeight()));
        Intrinsics.checkNotNull(createMap);
        return createMap;
    }

    public static final Map rectToJavaMap(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("x", Float.valueOf(PixelUtil.toDIPFromPixel(rect.getX()))), TuplesKt.to("y", Float.valueOf(PixelUtil.toDIPFromPixel(rect.getY()))), TuplesKt.to(Snapshot.WIDTH, Float.valueOf(PixelUtil.toDIPFromPixel(rect.getWidth()))), TuplesKt.to(Snapshot.HEIGHT, Float.valueOf(PixelUtil.toDIPFromPixel(rect.getHeight()))));
    }
}
