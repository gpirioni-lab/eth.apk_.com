package com.facebook.imagepipeline.transformation;

import android.graphics.Bitmap;

/* compiled from: BitmapTransformation.kt */
public interface BitmapTransformation {
    boolean modifiesTransparency();

    void transform(Bitmap bitmap);
}
