package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.util.Log;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.resource.ImageDecoderResourceDecoder;

public final class BitmapImageDecoderResourceDecoder extends ImageDecoderResourceDecoder {
    private final BitmapPool bitmapPool = new BitmapPoolAdapter();

    /* access modifiers changed from: protected */
    public Resource decode(ImageDecoder.Source source, int i, int i2, ImageDecoder$OnHeaderDecodedListener imageDecoder$OnHeaderDecodedListener) {
        Bitmap m = ImageDecoder.decodeBitmap(source, imageDecoder$OnHeaderDecodedListener);
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + m.getWidth() + "x" + m.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new BitmapResource(m, this.bitmapPool);
    }
}
