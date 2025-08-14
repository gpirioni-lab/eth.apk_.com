package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNGestureHandlerRootViewManagerDelegate extends BaseViewManagerDelegate {
    public RNGestureHandlerRootViewManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
        super(baseViewManagerInterface);
    }

    public void setProperty(View view, String str, Object obj) {
        super.setProperty(view, str, obj);
    }
}
