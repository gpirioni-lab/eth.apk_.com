package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

public interface RNSVGEllipseManagerInterface {
    void setClipPath(View view, String str);

    void setClipRule(View view, int i);

    void setCx(View view, Double d);

    void setCx(View view, String str);

    void setCy(View view, Double d);

    void setCy(View view, String str);

    void setDisplay(View view, String str);

    void setFill(View view, ReadableMap readableMap);

    void setFillOpacity(View view, float f);

    void setFillRule(View view, int i);

    void setMarkerEnd(View view, String str);

    void setMarkerMid(View view, String str);

    void setMarkerStart(View view, String str);

    void setMask(View view, String str);

    void setMatrix(View view, ReadableArray readableArray);

    void setName(View view, String str);

    void setPointerEvents(View view, String str);

    void setPropList(View view, ReadableArray readableArray);

    void setResponsible(View view, boolean z);

    void setRx(View view, Double d);

    void setRx(View view, String str);

    void setRy(View view, Double d);

    void setRy(View view, String str);

    void setStroke(View view, ReadableMap readableMap);

    void setStrokeDasharray(View view, ReadableArray readableArray);

    void setStrokeDasharray(View view, String str);

    void setStrokeDashoffset(View view, float f);

    void setStrokeLinecap(View view, int i);

    void setStrokeLinejoin(View view, int i);

    void setStrokeMiterlimit(View view, float f);

    void setStrokeOpacity(View view, float f);

    void setStrokeWidth(View view, Double d);

    void setStrokeWidth(View view, String str);

    void setVectorEffect(View view, int i);
}
