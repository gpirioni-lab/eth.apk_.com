package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;

public abstract class BaseTarget implements Target {
    public void onDestroy() {
    }

    public void onLoadCleared(Drawable drawable) {
    }

    public void onLoadFailed(Drawable drawable) {
    }

    public void onLoadStarted(Drawable drawable) {
    }
}
