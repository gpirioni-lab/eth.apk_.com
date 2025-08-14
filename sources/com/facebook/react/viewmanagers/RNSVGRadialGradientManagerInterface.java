package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

public interface RNSVGRadialGradientManagerInterface {
    void setClipPath(View view, String str);

    void setClipRule(View view, int i);

    void setCx(View view, Double d);

    void setCx(View view, String str);

    void setCy(View view, Double d);

    void setCy(View view, String str);

    void setDisplay(View view, String str);

    void setFx(View view, Double d);

    void setFx(View view, String str);

    void setFy(View view, Double d);

    void setFy(View view, String str);

    void setGradient(View view, ReadableArray readableArray);

    void setGradientTransform(View view, ReadableArray readableArray);

    void setGradientUnits(View view, int i);

    void setMarkerEnd(View view, String str);

    void setMarkerMid(View view, String str);

    void setMarkerStart(View view, String str);

    void setMask(View view, String str);

    void setMatrix(View view, ReadableArray readableArray);

    void setName(View view, String str);

    void setPointerEvents(View view, String str);

    void setResponsible(View view, boolean z);

    void setRx(View view, Double d);

    void setRx(View view, String str);

    void setRy(View view, Double d);

    void setRy(View view, String str);
}
