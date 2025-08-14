package com.reactnativenavigation.react;

import com.facebook.react.devsupport.interfaces.DevBundleDownloadListener;

public class JsDevReloadHandlerFacade implements DevBundleDownloadListener, NavigationDevBundleDownloadListener {
    public void onFailure(Exception exc) {
    }

    public void onProgress(String str, Integer num, Integer num2) {
    }

    public void onSuccess() {
        onSuccess();
    }
}
