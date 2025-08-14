package com.facebook.react.devsupport;

import android.app.Activity;
import android.view.View;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.SurfaceDelegate;
import com.facebook.react.devsupport.interfaces.DevOptionHandler;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.facebook.react.modules.debug.interfaces.DeveloperSettings;

public class DisabledDevSupportManager implements DevSupportManager {
    private final DefaultJSExceptionHandler mDefaultJSExceptionHandler = new DefaultJSExceptionHandler();

    public void addCustomDevOption(String str, DevOptionHandler devOptionHandler) {
    }

    public View createRootView(String str) {
        return null;
    }

    public SurfaceDelegate createSurfaceDelegate(String str) {
        return null;
    }

    public void destroyRootView(View view) {
    }

    public Activity getCurrentActivity() {
        return null;
    }

    public DeveloperSettings getDevSettings() {
        return null;
    }

    public boolean getDevSupportEnabled() {
        return false;
    }

    public String getDownloadedJSBundleFile() {
        return null;
    }

    public String getSourceUrl() {
        return null;
    }

    public void handleReloadJS() {
    }

    public boolean hasUpToDateJSBundleInCache() {
        return false;
    }

    public void hideRedboxDialog() {
    }

    public void onNewReactContextCreated(ReactContext reactContext) {
    }

    public void onReactInstanceDestroyed(ReactContext reactContext) {
    }

    public void setDevSupportEnabled(boolean z) {
    }

    public void setFpsDebugEnabled(boolean z) {
    }

    public void setHotModuleReplacementEnabled(boolean z) {
    }

    public void setRemoteJSDebugEnabled(boolean z) {
    }

    public void showDevOptionsDialog() {
    }

    public void startInspector() {
    }

    public void stopInspector() {
    }

    public void toggleElementInspector() {
    }

    public void updateJSError(String str, ReadableArray readableArray, int i) {
    }

    public void isPackagerRunning(PackagerStatusCallback packagerStatusCallback) {
        packagerStatusCallback.onPackagerStatusFetched(false);
    }

    public void handleException(Exception exc) {
        this.mDefaultJSExceptionHandler.handleException(exc);
    }
}
