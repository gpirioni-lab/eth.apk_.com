package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

public interface ModalHostViewManagerInterface {
    void setAnimated(View view, boolean z);

    void setAnimationType(View view, String str);

    void setHardwareAccelerated(View view, boolean z);

    void setIdentifier(View view, int i);

    void setPresentationStyle(View view, String str);

    void setStatusBarTranslucent(View view, boolean z);

    void setSupportedOrientations(View view, ReadableArray readableArray);

    void setTransparent(View view, boolean z);

    void setVisible(View view, boolean z);
}
