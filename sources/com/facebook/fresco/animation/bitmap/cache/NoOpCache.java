package com.facebook.fresco.animation.bitmap.cache;

import com.facebook.common.references.CloseableReference;
import com.facebook.fresco.animation.bitmap.BitmapFrameCache;

public class NoOpCache implements BitmapFrameCache {
    public void clear() {
    }

    public boolean contains(int i) {
        return false;
    }

    public CloseableReference getBitmapToReuseForFrame(int i, int i2, int i3) {
        return null;
    }

    public CloseableReference getCachedFrame(int i) {
        return null;
    }

    public CloseableReference getFallbackFrame(int i) {
        return null;
    }

    public void onFramePrepared(int i, CloseableReference closeableReference, int i2) {
    }

    public void onFrameRendered(int i, CloseableReference closeableReference, int i2) {
    }
}
