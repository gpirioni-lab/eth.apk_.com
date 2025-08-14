package com.facebook.imagepipeline.cache;

import android.net.Uri;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BitmapMemoryCacheKey.kt */
public final class BitmapMemoryCacheKey implements CacheKey {
    private Object callerContext;
    private final int hash;
    private final ImageDecodeOptions imageDecodeOptions;
    private final long inBitmapCacheSince;
    private final CacheKey postprocessorCacheKey;
    private final String postprocessorName;
    private final ResizeOptions resizeOptions;
    private final RotationOptions rotationOptions;
    private final String sourceString;

    public boolean isResourceIdForDebugging() {
        return false;
    }

    public String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.sourceString + ", resizeOptions=" + this.resizeOptions + ", rotationOptions=" + this.rotationOptions + ", imageDecodeOptions=" + this.imageDecodeOptions + ", postprocessorCacheKey=" + this.postprocessorCacheKey + ", postprocessorName=" + this.postprocessorName + ')';
    }

    public BitmapMemoryCacheKey(String str, ResizeOptions resizeOptions2, RotationOptions rotationOptions2, ImageDecodeOptions imageDecodeOptions2, CacheKey cacheKey, String str2) {
        Intrinsics.checkNotNullParameter(str, "sourceString");
        Intrinsics.checkNotNullParameter(rotationOptions2, "rotationOptions");
        Intrinsics.checkNotNullParameter(imageDecodeOptions2, "imageDecodeOptions");
        this.sourceString = str;
        this.resizeOptions = resizeOptions2;
        this.rotationOptions = rotationOptions2;
        this.imageDecodeOptions = imageDecodeOptions2;
        this.postprocessorCacheKey = cacheKey;
        this.postprocessorName = str2;
        this.hash = (((((((((str.hashCode() * 31) + (resizeOptions2 != null ? resizeOptions2.hashCode() : 0)) * 31) + rotationOptions2.hashCode()) * 31) + imageDecodeOptions2.hashCode()) * 31) + (cacheKey != null ? cacheKey.hashCode() : 0)) * 31) + (str2 != null ? str2.hashCode() : 0);
        this.inBitmapCacheSince = RealtimeSinceBootClock.get().now();
    }

    public final void setCallerContext(Object obj) {
        this.callerContext = obj;
    }

    public int hashCode() {
        return this.hash;
    }

    public boolean containsUri(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String uriString = getUriString();
        String uri2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "uri.toString()");
        return StringsKt__StringsKt.contains$default((CharSequence) uriString, (CharSequence) uri2, false, 2, (Object) null);
    }

    public String getUriString() {
        return this.sourceString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(BitmapMemoryCacheKey.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        BitmapMemoryCacheKey bitmapMemoryCacheKey = (BitmapMemoryCacheKey) obj;
        if (!Intrinsics.areEqual(this.sourceString, bitmapMemoryCacheKey.sourceString) || !Intrinsics.areEqual(this.resizeOptions, bitmapMemoryCacheKey.resizeOptions) || !Intrinsics.areEqual(this.rotationOptions, bitmapMemoryCacheKey.rotationOptions) || !Intrinsics.areEqual(this.imageDecodeOptions, bitmapMemoryCacheKey.imageDecodeOptions) || !Intrinsics.areEqual(this.postprocessorCacheKey, bitmapMemoryCacheKey.postprocessorCacheKey) || !Intrinsics.areEqual(this.postprocessorName, bitmapMemoryCacheKey.postprocessorName)) {
            return false;
        }
        return true;
    }
}
