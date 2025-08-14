package kotlinx.coroutines;

/* compiled from: Job.kt */
public final class NonDisposableHandle implements DisposableHandle, ChildHandle {
    public static final NonDisposableHandle INSTANCE = new NonDisposableHandle();

    private NonDisposableHandle() {
    }

    public boolean childCancelled(Throwable th) {
        return false;
    }

    public void dispose() {
    }

    public String toString() {
        return "NonDisposableHandle";
    }
}
