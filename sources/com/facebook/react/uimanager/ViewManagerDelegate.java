package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

public interface ViewManagerDelegate {
    void receiveCommand(View view, String str, ReadableArray readableArray);

    void setProperty(View view, String str, Object obj);
}
