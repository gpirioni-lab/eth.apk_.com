package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableMap;

public interface RNSVGSvgViewAndroidManagerInterface {
    void setAccessible(View view, boolean z);

    void setAlign(View view, String str);

    void setBackfaceVisibility(View view, String str);

    void setBbHeight(View view, Double d);

    void setBbHeight(View view, String str);

    void setBbWidth(View view, Double d);

    void setBbWidth(View view, String str);

    void setBorderBottomColor(View view, Integer num);

    void setBorderBottomEndRadius(View view, float f);

    void setBorderBottomLeftRadius(View view, double d);

    void setBorderBottomRightRadius(View view, double d);

    void setBorderBottomStartRadius(View view, float f);

    void setBorderColor(View view, Integer num);

    void setBorderEndColor(View view, Integer num);

    void setBorderLeftColor(View view, Integer num);

    void setBorderRadius(View view, double d);

    void setBorderRightColor(View view, Integer num);

    void setBorderStartColor(View view, Integer num);

    void setBorderStyle(View view, String str);

    void setBorderTopColor(View view, Integer num);

    void setBorderTopEndRadius(View view, float f);

    void setBorderTopLeftRadius(View view, double d);

    void setBorderTopRightRadius(View view, double d);

    void setBorderTopStartRadius(View view, float f);

    void setColor(View view, Integer num);

    void setFocusable(View view, boolean z);

    void setHasTVPreferredFocus(View view, boolean z);

    void setHitSlop(View view, ReadableMap readableMap);

    void setMeetOrSlice(View view, int i);

    void setMinX(View view, float f);

    void setMinY(View view, float f);

    void setNativeBackgroundAndroid(View view, ReadableMap readableMap);

    void setNativeForegroundAndroid(View view, ReadableMap readableMap);

    void setNeedsOffscreenAlphaCompositing(View view, boolean z);

    void setNextFocusDown(View view, int i);

    void setNextFocusForward(View view, int i);

    void setNextFocusLeft(View view, int i);

    void setNextFocusRight(View view, int i);

    void setNextFocusUp(View view, int i);

    void setPointerEvents(View view, String str);

    void setRemoveClippedSubviews(View view, boolean z);

    void setTintColor(View view, Integer num);

    void setVbHeight(View view, float f);

    void setVbWidth(View view, float f);
}
