package com.facebook.imagepipeline.animated.base;

import android.graphics.Bitmap;

public interface AnimatedImage {
    boolean doesRenderSupportScaling();

    Bitmap.Config getAnimatedBitmapConfig();

    AnimatedImageFrame getFrame(int i);

    int getFrameCount();

    int[] getFrameDurations();

    AnimatedDrawableFrameInfo getFrameInfo(int i);

    int getHeight();

    int getLoopCount();

    int getSizeInBytes();

    int getWidth();
}
