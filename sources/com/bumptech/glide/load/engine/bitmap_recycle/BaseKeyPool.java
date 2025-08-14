package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.util.Util;
import java.util.Queue;

abstract class BaseKeyPool {
    private final Queue keyPool = Util.createQueue(20);

    /* access modifiers changed from: package-private */
    public abstract Poolable create();

    BaseKeyPool() {
    }

    /* access modifiers changed from: package-private */
    public Poolable get() {
        Poolable poolable = (Poolable) this.keyPool.poll();
        return poolable == null ? create() : poolable;
    }

    public void offer(Poolable poolable) {
        if (this.keyPool.size() < 20) {
            this.keyPool.offer(poolable);
        }
    }
}
