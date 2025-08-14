package kotlinx.coroutines;

import java.util.concurrent.Executor;

/* compiled from: Executors.kt */
public abstract class ExecutorsKt {
    public static final CoroutineDispatcher from(Executor executor) {
        return new ExecutorCoroutineDispatcherImpl(executor);
    }
}
