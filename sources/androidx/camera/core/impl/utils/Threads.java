package androidx.camera.core.impl.utils;

import android.os.Looper;
import androidx.core.util.Preconditions;

public abstract class Threads {
    public static boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void checkMainThread() {
        Preconditions.checkState(isMainThread(), "Not in application's main thread");
    }
}
