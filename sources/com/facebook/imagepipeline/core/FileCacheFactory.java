package com.facebook.imagepipeline.core;

import com.facebook.cache.disk.DiskCacheConfig;
import com.facebook.cache.disk.FileCache;

/* compiled from: FileCacheFactory.kt */
public interface FileCacheFactory {
    FileCache get(DiskCacheConfig diskCacheConfig);
}
