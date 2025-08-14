package com.facebook.react.common;

import com.facebook.proguard.annotations.DoNotStrip;

@DoNotStrip
public class JavascriptException extends RuntimeException {
    private String extraDataAsJson;

    public JavascriptException(String str) {
        super(str);
    }

    public JavascriptException setExtraDataAsJson(String str) {
        this.extraDataAsJson = str;
        return this;
    }
}
