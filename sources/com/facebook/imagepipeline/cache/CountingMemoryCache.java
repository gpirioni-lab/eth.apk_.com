package com.facebook.imagepipeline.cache;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.memory.MemoryTrimmable;
import com.facebook.common.references.CloseableReference;

public interface CountingMemoryCache extends MemoryCache, MemoryTrimmable {

    public interface EntryStateObserver {
        void onExclusivityChanged(Object obj, boolean z);
    }

    CloseableReference cache(Object obj, CloseableReference closeableReference, EntryStateObserver entryStateObserver);

    CloseableReference reuse(Object obj);

    public static class Entry {
        public int accessCount;
        public int clientCount = 0;
        public boolean isOrphan = false;
        public final Object key;
        public final EntryStateObserver observer;
        public int size;
        public final CloseableReference valueRef;

        private Entry(Object obj, CloseableReference closeableReference, EntryStateObserver entryStateObserver, int i) {
            this.key = Preconditions.checkNotNull(obj);
            this.valueRef = (CloseableReference) Preconditions.checkNotNull(CloseableReference.cloneOrNull(closeableReference));
            this.observer = entryStateObserver;
            this.accessCount = 0;
            this.size = i;
        }

        public static Entry of(Object obj, CloseableReference closeableReference, EntryStateObserver entryStateObserver) {
            return of(obj, closeableReference, -1, entryStateObserver);
        }

        public static Entry of(Object obj, CloseableReference closeableReference, int i, EntryStateObserver entryStateObserver) {
            return new Entry(obj, closeableReference, entryStateObserver, i);
        }
    }
}
