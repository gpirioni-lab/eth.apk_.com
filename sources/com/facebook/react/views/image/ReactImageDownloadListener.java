package com.facebook.react.views.image;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ForwardingDrawable;

public abstract class ReactImageDownloadListener extends ForwardingDrawable implements ControllerListener {
    public void onIntermediateImageFailed(String str, Throwable th) {
    }

    public void onIntermediateImageSet(String str, Object obj) {
    }

    public abstract void onProgressChange(int i, int i2);

    public void onRelease(String str) {
    }

    public ReactImageDownloadListener() {
        super(new EmptyDrawable());
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i) {
        onProgressChange(i, 10000);
        return super.onLevelChange(i);
    }

    private static final class EmptyDrawable extends Drawable {
        public void draw(Canvas canvas) {
        }

        public int getOpacity() {
            return -1;
        }

        public void setAlpha(int i) {
        }

        public void setColorFilter(ColorFilter colorFilter) {
        }

        private EmptyDrawable() {
        }
    }
}
