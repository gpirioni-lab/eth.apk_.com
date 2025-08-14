package com.facebook.react.viewmanagers;

import android.view.View;

public interface RNGestureHandlerButtonManagerInterface {
    void setBorderless(View view, boolean z);

    void setEnabled(View view, boolean z);

    void setExclusive(View view, boolean z);

    void setForeground(View view, boolean z);

    void setRippleColor(View view, Integer num);

    void setRippleRadius(View view, int i);

    void setTouchSoundDisabled(View view, boolean z);
}
