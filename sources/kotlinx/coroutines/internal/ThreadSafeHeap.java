package kotlinx.coroutines.internal;

/* compiled from: ThreadSafeHeap.kt */
public abstract class ThreadSafeHeap {
    public abstract ThreadSafeHeapNode firstImpl();

    public abstract boolean isEmpty();

    public abstract ThreadSafeHeapNode peek();

    public abstract ThreadSafeHeapNode removeFirstOrNull();
}
