package androidx.camera.core.impl.utils.futures;

import androidx.arch.core.util.Function;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public class FutureChain implements ListenableFuture {
    CallbackToFutureAdapter.Completer mCompleter;
    private final ListenableFuture mDelegate;

    public static FutureChain from(ListenableFuture listenableFuture) {
        return listenableFuture instanceof FutureChain ? (FutureChain) listenableFuture : new FutureChain(listenableFuture);
    }

    public final FutureChain transformAsync(AsyncFunction asyncFunction, Executor executor) {
        return (FutureChain) Futures.transformAsync(this, asyncFunction, executor);
    }

    public final FutureChain transform(Function function, Executor executor) {
        return (FutureChain) Futures.transform(this, function, executor);
    }

    FutureChain(ListenableFuture listenableFuture) {
        this.mDelegate = (ListenableFuture) Preconditions.checkNotNull(listenableFuture);
    }

    FutureChain() {
        this.mDelegate = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() {
            public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                Preconditions.checkState(FutureChain.this.mCompleter == null, "The result can only set once!");
                FutureChain.this.mCompleter = completer;
                return "FutureChain[" + FutureChain.this + "]";
            }
        });
    }

    public void addListener(Runnable runnable, Executor executor) {
        this.mDelegate.addListener(runnable, executor);
    }

    public boolean cancel(boolean z) {
        return this.mDelegate.cancel(z);
    }

    public boolean isCancelled() {
        return this.mDelegate.isCancelled();
    }

    public boolean isDone() {
        return this.mDelegate.isDone();
    }

    public Object get() {
        return this.mDelegate.get();
    }

    public Object get(long j, TimeUnit timeUnit) {
        return this.mDelegate.get(j, timeUnit);
    }

    /* access modifiers changed from: package-private */
    public boolean set(Object obj) {
        CallbackToFutureAdapter.Completer completer = this.mCompleter;
        if (completer != null) {
            return completer.set(obj);
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean setException(Throwable th) {
        CallbackToFutureAdapter.Completer completer = this.mCompleter;
        if (completer != null) {
            return completer.setException(th);
        }
        return false;
    }
}
