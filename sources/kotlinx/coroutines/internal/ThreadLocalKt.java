package kotlinx.coroutines.internal;

/* compiled from: ThreadLocal.kt */
public abstract class ThreadLocalKt {
    public static final ThreadLocal commonThreadLocal(Symbol symbol) {
        return new ThreadLocal();
    }
}
