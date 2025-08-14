package com.facebook.react.devsupport;

import okhttp3.OkHttpClient;

public class BundleDownloader {
    private final OkHttpClient mClient;

    public BundleDownloader(OkHttpClient okHttpClient) {
        this.mClient = okHttpClient;
    }
}
