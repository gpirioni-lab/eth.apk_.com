package im.status.ethereum.module;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatusThreadPoolExecutor.kt */
public final class StatusThreadPoolExecutor {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final int KEEP_ALIVE_TIME;
    private final TimeUnit KEEP_ALIVE_TIME_UNIT;
    private final int NUMBER_OF_CORES;
    private final int THREADS_TO_CORES_RATIO;
    private final BlockingQueue mQueue;
    private final ThreadPoolExecutor mThreadPool;

    public /* synthetic */ StatusThreadPoolExecutor(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private StatusThreadPoolExecutor() {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        this.NUMBER_OF_CORES = availableProcessors;
        this.THREADS_TO_CORES_RATIO = 100;
        this.KEEP_ALIVE_TIME = 1;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.KEEP_ALIVE_TIME_UNIT = timeUnit;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.mQueue = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(100 * availableProcessors, 100 * availableProcessors, (long) 1, timeUnit, linkedBlockingQueue);
        this.mThreadPool = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* compiled from: StatusThreadPoolExecutor.kt */
    private static final class Holder {
        public static final Holder INSTANCE = new Holder();
        private static final StatusThreadPoolExecutor instance = new StatusThreadPoolExecutor((DefaultConstructorMarker) null);

        private Holder() {
        }

        public final StatusThreadPoolExecutor getInstance() {
            return instance;
        }
    }

    /* compiled from: StatusThreadPoolExecutor.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StatusThreadPoolExecutor getInstance() {
            return Holder.INSTANCE.getInstance();
        }
    }

    public final void execute(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "r");
        this.mThreadPool.execute(runnable);
    }
}
