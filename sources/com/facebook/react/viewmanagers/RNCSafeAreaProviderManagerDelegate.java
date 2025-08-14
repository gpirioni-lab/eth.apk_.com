package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNCSafeAreaProviderManagerDelegate extends BaseViewManagerDelegate {
    public RNCSafeAreaProviderManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
        super(baseViewManagerInterface);
    }

    public void setProperty(View view, String str, Object obj) {
        super.setProperty(view, str, obj);
    }
}
