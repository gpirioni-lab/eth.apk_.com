package com.facebook.imagepipeline.cache;

import android.os.SystemClock;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.Predicate;
import com.facebook.common.internal.Supplier;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.references.ResourceReleaser;
import com.facebook.imagepipeline.cache.CountingMemoryCache;
import com.facebook.imagepipeline.cache.MemoryCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class LruCountingMemoryCache implements CountingMemoryCache, MemoryCache {
    private final MemoryCache.CacheTrimStrategy mCacheTrimStrategy;
    final CountingLruMap mCachedEntries;
    private final CountingMemoryCache.EntryStateObserver mEntryStateObserver;
    final CountingLruMap mExclusiveEntries;
    private final boolean mIgnoreSizeMismatch;
    private long mLastCacheParamsCheck;
    protected MemoryCacheParams mMemoryCacheParams;
    private final Supplier mMemoryCacheParamsSupplier;
    final Map mOtherEntries = new WeakHashMap();
    /* access modifiers changed from: private */
    public final boolean mStoreEntrySize;
    private final ValueDescriptor mValueDescriptor;

    public LruCountingMemoryCache(ValueDescriptor valueDescriptor, MemoryCache.CacheTrimStrategy cacheTrimStrategy, Supplier supplier, CountingMemoryCache.EntryStateObserver entryStateObserver, boolean z, boolean z2) {
        this.mValueDescriptor = valueDescriptor;
        this.mExclusiveEntries = new CountingLruMap(wrapValueDescriptor(valueDescriptor));
        this.mCachedEntries = new CountingLruMap(wrapValueDescriptor(valueDescriptor));
        this.mCacheTrimStrategy = cacheTrimStrategy;
        this.mMemoryCacheParamsSupplier = supplier;
        this.mMemoryCacheParams = (MemoryCacheParams) Preconditions.checkNotNull((MemoryCacheParams) supplier.get(), "mMemoryCacheParamsSupplier returned null");
        this.mLastCacheParamsCheck = SystemClock.uptimeMillis();
        this.mEntryStateObserver = entryStateObserver;
        this.mStoreEntrySize = z;
        this.mIgnoreSizeMismatch = z2;
    }

    private ValueDescriptor wrapValueDescriptor(final ValueDescriptor valueDescriptor) {
        return new ValueDescriptor() {
            public int getSizeInBytes(CountingMemoryCache.Entry entry) {
                if (LruCountingMemoryCache.this.mStoreEntrySize) {
                    return entry.size;
                }
                return valueDescriptor.getSizeInBytes(entry.valueRef.get());
            }
        };
    }

    public CloseableReference cache(Object obj, CloseableReference closeableReference) {
        return cache(obj, closeableReference, this.mEntryStateObserver);
    }

    public CloseableReference cache(Object obj, CloseableReference closeableReference, CountingMemoryCache.EntryStateObserver entryStateObserver) {
        CountingMemoryCache.Entry entry;
        CloseableReference closeableReference2;
        CloseableReference closeableReference3;
        CountingMemoryCache.Entry entry2;
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(closeableReference);
        maybeUpdateCacheParams();
        synchronized (this) {
            entry = (CountingMemoryCache.Entry) this.mExclusiveEntries.remove(obj);
            CountingMemoryCache.Entry entry3 = (CountingMemoryCache.Entry) this.mCachedEntries.remove(obj);
            closeableReference2 = null;
            if (entry3 != null) {
                makeOrphan(entry3);
                closeableReference3 = referenceToClose(entry3);
            } else {
                closeableReference3 = null;
            }
            int sizeInBytes = this.mValueDescriptor.getSizeInBytes(closeableReference.get());
            if (canCacheNewValueOfSize(sizeInBytes)) {
                if (this.mStoreEntrySize) {
                    entry2 = CountingMemoryCache.Entry.of(obj, closeableReference, sizeInBytes, entryStateObserver);
                } else {
                    entry2 = CountingMemoryCache.Entry.of(obj, closeableReference, entryStateObserver);
                }
                this.mCachedEntries.put(obj, entry2);
                closeableReference2 = newClientReference(entry2);
            }
        }
        CloseableReference.closeSafely(closeableReference3);
        maybeNotifyExclusiveEntryRemoval(entry);
        maybeEvictEntries();
        return closeableReference2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
        if (getInUseSizeInBytes() <= (r3.mMemoryCacheParams.maxCacheSize - r4)) goto L_0x0020;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized boolean canCacheNewValueOfSize(int r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.facebook.imagepipeline.cache.MemoryCacheParams r0 = r3.mMemoryCacheParams     // Catch:{ all -> 0x0022 }
            int r0 = r0.maxCacheEntrySize     // Catch:{ all -> 0x0022 }
            if (r4 > r0) goto L_0x001f
            int r0 = r3.getInUseCount()     // Catch:{ all -> 0x0022 }
            com.facebook.imagepipeline.cache.MemoryCacheParams r1 = r3.mMemoryCacheParams     // Catch:{ all -> 0x0022 }
            int r1 = r1.maxCacheEntries     // Catch:{ all -> 0x0022 }
            r2 = 1
            int r1 = r1 - r2
            if (r0 > r1) goto L_0x001f
            int r0 = r3.getInUseSizeInBytes()     // Catch:{ all -> 0x0022 }
            com.facebook.imagepipeline.cache.MemoryCacheParams r1 = r3.mMemoryCacheParams     // Catch:{ all -> 0x0022 }
            int r1 = r1.maxCacheSize     // Catch:{ all -> 0x0022 }
            int r1 = r1 - r4
            if (r0 > r1) goto L_0x001f
            goto L_0x0020
        L_0x001f:
            r2 = 0
        L_0x0020:
            monitor-exit(r3)
            return r2
        L_0x0022:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.cache.LruCountingMemoryCache.canCacheNewValueOfSize(int):boolean");
    }

    public CloseableReference get(Object obj) {
        CountingMemoryCache.Entry entry;
        CloseableReference newClientReference;
        Preconditions.checkNotNull(obj);
        synchronized (this) {
            entry = (CountingMemoryCache.Entry) this.mExclusiveEntries.remove(obj);
            CountingMemoryCache.Entry entry2 = (CountingMemoryCache.Entry) this.mCachedEntries.get(obj);
            newClientReference = entry2 != null ? newClientReference(entry2) : null;
        }
        maybeNotifyExclusiveEntryRemoval(entry);
        maybeUpdateCacheParams();
        maybeEvictEntries();
        return newClientReference;
    }

    public void probe(Object obj) {
        Preconditions.checkNotNull(obj);
        synchronized (this) {
            CountingMemoryCache.Entry entry = (CountingMemoryCache.Entry) this.mExclusiveEntries.remove(obj);
            if (entry != null) {
                this.mExclusiveEntries.put(obj, entry);
            }
        }
    }

    private synchronized CloseableReference newClientReference(final CountingMemoryCache.Entry entry) {
        increaseClientCount(entry);
        return CloseableReference.of(entry.valueRef.get(), (ResourceReleaser) new ResourceReleaser() {
            public void release(Object obj) {
                LruCountingMemoryCache.this.releaseClientReference(entry);
            }
        });
    }

    /* access modifiers changed from: private */
    public void releaseClientReference(CountingMemoryCache.Entry entry) {
        boolean maybeAddToExclusives;
        CloseableReference referenceToClose;
        Preconditions.checkNotNull(entry);
        synchronized (this) {
            decreaseClientCount(entry);
            maybeAddToExclusives = maybeAddToExclusives(entry);
            referenceToClose = referenceToClose(entry);
        }
        CloseableReference.closeSafely(referenceToClose);
        if (!maybeAddToExclusives) {
            entry = null;
        }
        maybeNotifyExclusiveEntryInsertion(entry);
        maybeUpdateCacheParams();
        maybeEvictEntries();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0014, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized boolean maybeAddToExclusives(com.facebook.imagepipeline.cache.CountingMemoryCache.Entry r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r3.isOrphan     // Catch:{ all -> 0x0016 }
            if (r0 != 0) goto L_0x0013
            int r0 = r3.clientCount     // Catch:{ all -> 0x0016 }
            if (r0 != 0) goto L_0x0013
            com.facebook.imagepipeline.cache.CountingLruMap r0 = r2.mExclusiveEntries     // Catch:{ all -> 0x0016 }
            java.lang.Object r1 = r3.key     // Catch:{ all -> 0x0016 }
            r0.put(r1, r3)     // Catch:{ all -> 0x0016 }
            monitor-exit(r2)
            r3 = 1
            return r3
        L_0x0013:
            monitor-exit(r2)
            r3 = 0
            return r3
        L_0x0016:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.cache.LruCountingMemoryCache.maybeAddToExclusives(com.facebook.imagepipeline.cache.CountingMemoryCache$Entry):boolean");
    }

    public CloseableReference reuse(Object obj) {
        CountingMemoryCache.Entry entry;
        boolean z;
        CloseableReference closeableReference;
        Preconditions.checkNotNull(obj);
        synchronized (this) {
            entry = (CountingMemoryCache.Entry) this.mExclusiveEntries.remove(obj);
            z = false;
            if (entry != null) {
                CountingMemoryCache.Entry entry2 = (CountingMemoryCache.Entry) this.mCachedEntries.remove(obj);
                Preconditions.checkNotNull(entry2);
                if (entry2.clientCount == 0) {
                    z = true;
                }
                Preconditions.checkState(z);
                closeableReference = entry2.valueRef;
                z = true;
            } else {
                closeableReference = null;
            }
        }
        if (z) {
            maybeNotifyExclusiveEntryRemoval(entry);
        }
        return closeableReference;
    }

    public int removeAll(Predicate predicate) {
        ArrayList removeAll;
        ArrayList removeAll2;
        synchronized (this) {
            removeAll = this.mExclusiveEntries.removeAll(predicate);
            removeAll2 = this.mCachedEntries.removeAll(predicate);
            makeOrphans(removeAll2);
        }
        maybeClose(removeAll2);
        maybeNotifyExclusiveEntryRemoval(removeAll);
        maybeUpdateCacheParams();
        maybeEvictEntries();
        return removeAll2.size();
    }

    public synchronized boolean contains(Predicate predicate) {
        return !this.mCachedEntries.getMatchingEntries(predicate).isEmpty();
    }

    public synchronized boolean contains(Object obj) {
        return this.mCachedEntries.contains(obj);
    }

    private synchronized void maybeUpdateCacheParams() {
        if (this.mLastCacheParamsCheck + this.mMemoryCacheParams.paramsCheckIntervalMs <= SystemClock.uptimeMillis()) {
            this.mLastCacheParamsCheck = SystemClock.uptimeMillis();
            this.mMemoryCacheParams = (MemoryCacheParams) Preconditions.checkNotNull((MemoryCacheParams) this.mMemoryCacheParamsSupplier.get(), "mMemoryCacheParamsSupplier returned null");
        }
    }

    public void maybeEvictEntries() {
        ArrayList trimExclusivelyOwnedEntries;
        synchronized (this) {
            MemoryCacheParams memoryCacheParams = this.mMemoryCacheParams;
            int min = Math.min(memoryCacheParams.maxEvictionQueueEntries, memoryCacheParams.maxCacheEntries - getInUseCount());
            MemoryCacheParams memoryCacheParams2 = this.mMemoryCacheParams;
            trimExclusivelyOwnedEntries = trimExclusivelyOwnedEntries(min, Math.min(memoryCacheParams2.maxEvictionQueueSize, memoryCacheParams2.maxCacheSize - getInUseSizeInBytes()));
            makeOrphans(trimExclusivelyOwnedEntries);
        }
        maybeClose(trimExclusivelyOwnedEntries);
        maybeNotifyExclusiveEntryRemoval(trimExclusivelyOwnedEntries);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r4.mIgnoreSizeMismatch == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003e, code lost:
        r4.mExclusiveEntries.resetSize();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0044, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x006c, code lost:
        throw new java.lang.IllegalStateException(java.lang.String.format("key is null, but exclusiveEntries count: %d, size: %d", new java.lang.Object[]{java.lang.Integer.valueOf(r4.mExclusiveEntries.getCount()), java.lang.Integer.valueOf(r4.mExclusiveEntries.getSizeInBytes())}));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private synchronized java.util.ArrayList trimExclusivelyOwnedEntries(int r5, int r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            int r5 = java.lang.Math.max(r5, r0)     // Catch:{ all -> 0x007e }
            int r6 = java.lang.Math.max(r6, r0)     // Catch:{ all -> 0x007e }
            com.facebook.imagepipeline.cache.CountingLruMap r1 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            int r1 = r1.getCount()     // Catch:{ all -> 0x007e }
            if (r1 > r5) goto L_0x001d
            com.facebook.imagepipeline.cache.CountingLruMap r1 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            int r1 = r1.getSizeInBytes()     // Catch:{ all -> 0x007e }
            if (r1 > r6) goto L_0x001d
            monitor-exit(r4)
            r5 = 0
            return r5
        L_0x001d:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x007e }
            r1.<init>()     // Catch:{ all -> 0x007e }
        L_0x0022:
            com.facebook.imagepipeline.cache.CountingLruMap r2 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            int r2 = r2.getCount()     // Catch:{ all -> 0x007e }
            if (r2 > r5) goto L_0x0032
            com.facebook.imagepipeline.cache.CountingLruMap r2 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            int r2 = r2.getSizeInBytes()     // Catch:{ all -> 0x007e }
            if (r2 <= r6) goto L_0x0043
        L_0x0032:
            com.facebook.imagepipeline.cache.CountingLruMap r2 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            java.lang.Object r2 = r2.getFirstKey()     // Catch:{ all -> 0x007e }
            if (r2 != 0) goto L_0x006d
            boolean r5 = r4.mIgnoreSizeMismatch     // Catch:{ all -> 0x007e }
            if (r5 == 0) goto L_0x0045
            com.facebook.imagepipeline.cache.CountingLruMap r5 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            r5.resetSize()     // Catch:{ all -> 0x007e }
        L_0x0043:
            monitor-exit(r4)
            return r1
        L_0x0045:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007e }
            java.lang.String r6 = "key is null, but exclusiveEntries count: %d, size: %d"
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x007e }
            com.facebook.imagepipeline.cache.CountingLruMap r2 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            int r2 = r2.getCount()     // Catch:{ all -> 0x007e }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x007e }
            r1[r0] = r2     // Catch:{ all -> 0x007e }
            com.facebook.imagepipeline.cache.CountingLruMap r0 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            int r0 = r0.getSizeInBytes()     // Catch:{ all -> 0x007e }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ all -> 0x007e }
            r2 = 1
            r1[r2] = r0     // Catch:{ all -> 0x007e }
            java.lang.String r6 = java.lang.String.format(r6, r1)     // Catch:{ all -> 0x007e }
            r5.<init>(r6)     // Catch:{ all -> 0x007e }
            throw r5     // Catch:{ all -> 0x007e }
        L_0x006d:
            com.facebook.imagepipeline.cache.CountingLruMap r3 = r4.mExclusiveEntries     // Catch:{ all -> 0x007e }
            r3.remove(r2)     // Catch:{ all -> 0x007e }
            com.facebook.imagepipeline.cache.CountingLruMap r3 = r4.mCachedEntries     // Catch:{ all -> 0x007e }
            java.lang.Object r2 = r3.remove(r2)     // Catch:{ all -> 0x007e }
            com.facebook.imagepipeline.cache.CountingMemoryCache$Entry r2 = (com.facebook.imagepipeline.cache.CountingMemoryCache.Entry) r2     // Catch:{ all -> 0x007e }
            r1.add(r2)     // Catch:{ all -> 0x007e }
            goto L_0x0022
        L_0x007e:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.cache.LruCountingMemoryCache.trimExclusivelyOwnedEntries(int, int):java.util.ArrayList");
    }

    private void maybeClose(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CloseableReference.closeSafely(referenceToClose((CountingMemoryCache.Entry) it.next()));
            }
        }
    }

    private void maybeNotifyExclusiveEntryRemoval(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                maybeNotifyExclusiveEntryRemoval((CountingMemoryCache.Entry) it.next());
            }
        }
    }

    private static void maybeNotifyExclusiveEntryRemoval(CountingMemoryCache.Entry entry) {
        CountingMemoryCache.EntryStateObserver entryStateObserver;
        if (entry != null && (entryStateObserver = entry.observer) != null) {
            entryStateObserver.onExclusivityChanged(entry.key, false);
        }
    }

    private static void maybeNotifyExclusiveEntryInsertion(CountingMemoryCache.Entry entry) {
        CountingMemoryCache.EntryStateObserver entryStateObserver;
        if (entry != null && (entryStateObserver = entry.observer) != null) {
            entryStateObserver.onExclusivityChanged(entry.key, true);
        }
    }

    private synchronized void makeOrphans(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                makeOrphan((CountingMemoryCache.Entry) it.next());
            }
        }
    }

    private synchronized void makeOrphan(CountingMemoryCache.Entry entry) {
        Preconditions.checkNotNull(entry);
        Preconditions.checkState(!entry.isOrphan);
        entry.isOrphan = true;
    }

    private synchronized void increaseClientCount(CountingMemoryCache.Entry entry) {
        Preconditions.checkNotNull(entry);
        Preconditions.checkState(!entry.isOrphan);
        entry.clientCount++;
    }

    private synchronized void decreaseClientCount(CountingMemoryCache.Entry entry) {
        Preconditions.checkNotNull(entry);
        Preconditions.checkState(entry.clientCount > 0);
        entry.clientCount--;
    }

    private synchronized CloseableReference referenceToClose(CountingMemoryCache.Entry entry) {
        Preconditions.checkNotNull(entry);
        return (!entry.isOrphan || entry.clientCount != 0) ? null : entry.valueRef;
    }

    public synchronized int getInUseCount() {
        return this.mCachedEntries.getCount() - this.mExclusiveEntries.getCount();
    }

    public synchronized int getInUseSizeInBytes() {
        return this.mCachedEntries.getSizeInBytes() - this.mExclusiveEntries.getSizeInBytes();
    }
}
