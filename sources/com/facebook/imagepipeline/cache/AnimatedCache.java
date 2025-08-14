package com.facebook.imagepipeline.cache;

import com.facebook.imagepipeline.cache.CountingMemoryCache;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

/* compiled from: AnimatedCache.kt */
public final class AnimatedCache {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static AnimatedCache instance;
    private final float evictionRatio;
    private final LruCountingMemoryCache lruCache;
    private final int maxCacheEntrySize;
    private final int sizeBytes;

    public /* synthetic */ AnimatedCache(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public static final AnimatedCache getInstance(int i) {
        return Companion.getInstance(i);
    }

    private AnimatedCache(int i) {
        int i2 = PKIFailureInfo.badCertTemplate * i;
        this.sizeBytes = i2;
        this.evictionRatio = i < 90 ? 0.0f : 0.3f;
        this.maxCacheEntrySize = (int) (((double) i2) * 0.1d);
        this.lruCache = new LruCountingMemoryCache(new AnimatedCache$$ExternalSyntheticLambda0(), new AnimatedCache$$ExternalSyntheticLambda1(), new AnimatedCache$$ExternalSyntheticLambda2(this), (CountingMemoryCache.EntryStateObserver) null, false, false);
    }

    /* access modifiers changed from: private */
    public static final int lruCache$lambda$0(AnimationFrames animationFrames) {
        throw null;
    }

    /* access modifiers changed from: private */
    public static final MemoryCacheParams lruCache$lambda$2(AnimatedCache animatedCache) {
        Intrinsics.checkNotNullParameter(animatedCache, "this$0");
        int i = animatedCache.sizeBytes;
        return new MemoryCacheParams(i, Integer.MAX_VALUE, (int) (((float) i) * animatedCache.evictionRatio), 50, animatedCache.maxCacheEntrySize, TimeUnit.SECONDS.toMillis(5));
    }

    /* compiled from: AnimatedCache.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AnimatedCache getInstance(int i) {
            AnimatedCache access$getInstance$cp = AnimatedCache.instance;
            if (access$getInstance$cp != null) {
                return access$getInstance$cp;
            }
            AnimatedCache animatedCache = new AnimatedCache(i, (DefaultConstructorMarker) null);
            AnimatedCache.instance = animatedCache;
            return animatedCache;
        }
    }
}
