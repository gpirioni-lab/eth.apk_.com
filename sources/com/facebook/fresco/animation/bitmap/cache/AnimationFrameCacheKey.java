package com.facebook.fresco.animation.bitmap.cache;

import android.net.Uri;
import com.facebook.cache.common.CacheKey;

public class AnimationFrameCacheKey implements CacheKey {
    private final String mAnimationUriString;
    private final boolean mDeepEquals;

    public boolean isResourceIdForDebugging() {
        return false;
    }

    public AnimationFrameCacheKey(int i, boolean z) {
        this.mAnimationUriString = "anim://" + i;
        this.mDeepEquals = z;
    }

    public boolean containsUri(Uri uri) {
        return uri.toString().startsWith(this.mAnimationUriString);
    }

    public String getUriString() {
        return this.mAnimationUriString;
    }

    public boolean equals(Object obj) {
        if (!this.mDeepEquals) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.mAnimationUriString.equals(((AnimationFrameCacheKey) obj).mAnimationUriString);
    }

    public int hashCode() {
        if (!this.mDeepEquals) {
            return super.hashCode();
        }
        return this.mAnimationUriString.hashCode();
    }
}
