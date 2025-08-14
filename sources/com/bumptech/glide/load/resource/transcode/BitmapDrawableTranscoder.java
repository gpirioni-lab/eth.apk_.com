package com.bumptech.glide.load.resource.transcode;

import android.content.res.Resources;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.bitmap.LazyBitmapDrawableResource;
import com.bumptech.glide.util.Preconditions;

public class BitmapDrawableTranscoder implements ResourceTranscoder {
    private final Resources resources;

    public BitmapDrawableTranscoder(Resources resources2) {
        this.resources = (Resources) Preconditions.checkNotNull(resources2);
    }

    public Resource transcode(Resource resource, Options options) {
        return LazyBitmapDrawableResource.obtain(this.resources, resource);
    }
}
