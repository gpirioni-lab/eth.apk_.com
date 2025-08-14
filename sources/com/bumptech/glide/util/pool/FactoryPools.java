package com.bumptech.glide.util.pool;

import android.util.Log;
import androidx.core.util.Pools$Pool;
import androidx.core.util.Pools$SynchronizedPool;
import java.util.ArrayList;
import java.util.List;

public abstract class FactoryPools {
    private static final Resetter EMPTY_RESETTER = new Resetter() {
        public void reset(Object obj) {
        }
    };

    public interface Factory {
        Object create();
    }

    public interface Poolable {
        StateVerifier getVerifier();
    }

    public interface Resetter {
        void reset(Object obj);
    }

    public static Pools$Pool threadSafe(int i, Factory factory) {
        return build(new Pools$SynchronizedPool(i), factory);
    }

    public static Pools$Pool threadSafeList() {
        return threadSafeList(20);
    }

    public static Pools$Pool threadSafeList(int i) {
        return build(new Pools$SynchronizedPool(i), new Factory() {
            public List create() {
                return new ArrayList();
            }
        }, new Resetter() {
            public void reset(List list) {
                list.clear();
            }
        });
    }

    private static Pools$Pool build(Pools$Pool pools$Pool, Factory factory) {
        return build(pools$Pool, factory, emptyResetter());
    }

    private static Pools$Pool build(Pools$Pool pools$Pool, Factory factory, Resetter resetter) {
        return new FactoryPool(pools$Pool, factory, resetter);
    }

    private static Resetter emptyResetter() {
        return EMPTY_RESETTER;
    }

    private static final class FactoryPool implements Pools$Pool {
        private final Factory factory;
        private final Pools$Pool pool;
        private final Resetter resetter;

        FactoryPool(Pools$Pool pools$Pool, Factory factory2, Resetter resetter2) {
            this.pool = pools$Pool;
            this.factory = factory2;
            this.resetter = resetter2;
        }

        public Object acquire() {
            Object acquire = this.pool.acquire();
            if (acquire == null) {
                acquire = this.factory.create();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + acquire.getClass());
                }
            }
            if (acquire instanceof Poolable) {
                ((Poolable) acquire).getVerifier().setRecycled(false);
            }
            return acquire;
        }

        public boolean release(Object obj) {
            if (obj instanceof Poolable) {
                ((Poolable) obj).getVerifier().setRecycled(true);
            }
            this.resetter.reset(obj);
            return this.pool.release(obj);
        }
    }
}
