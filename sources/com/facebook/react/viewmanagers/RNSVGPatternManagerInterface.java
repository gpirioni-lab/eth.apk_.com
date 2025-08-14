package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

public interface RNSVGPatternManagerInterface {
    void setAlign(View view, String str);

    void setClipPath(View view, String str);

    void setClipRule(View view, int i);

    void setDisplay(View view, String str);

    void setFill(View view, ReadableMap readableMap);

    void setFillOpacity(View view, float f);

    void setFillRule(View view, int i);

    void setFont(View view, ReadableMap readableMap);

    void setFontSize(View view, Double d);

    void setFontSize(View view, String str);

    void setFontWeight(View view, Double d);

    void setFontWeight(View view, String str);

    void setHeight(View view, Double d);

    void setHeight(View view, String str);

    void setMarkerEnd(View view, String str);

    void setMarkerMid(View view, String str);

    void setMarkerStart(View view, String str);

    void setMask(View view, String str);

    void setMatrix(View view, ReadableArray readableArray);

    void setMeetOrSlice(View view, int i);

    void setMinX(View view, float f);

    void setMinY(View view, float f);

    void setName(View view, String str);

    void setPatternContentUnits(View view, int i);

    void setPatternTransform(View view, ReadableArray readableArray);

    void setPatternUnits(View view, int i);

    void setPointerEvents(View view, String str);

    void setPropList(View view, ReadableArray readableArray);

    void setResponsible(View view, boolean z);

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

    void setVbHeight(View view, float f);

    void setVbWidth(View view, float f);

    void setVectorEffect(View view, int i);

    void setWidth(View view, Double d);

    void setWidth(View view, String str);

    void setX(View view, Double d);

    void setX(View view, String str);

    void setY(View view, Double d);

    void setY(View view, String str);
}
