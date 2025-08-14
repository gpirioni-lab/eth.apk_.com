package com.facebook.react.devsupport;

import okhttp3.OkHttpClient;

public class PackagerStatusCheck {
    private final OkHttpClient mClient;

    public PackagerStatusCheck(OkHttpClient okHttpClient) {
        this.mClient = okHttpClient;
    }
}
