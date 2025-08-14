package im.status.ethereum;

import android.content.Context;
import java.lang.Thread;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ Throwable f$1;
    public final /* synthetic */ Thread.UncaughtExceptionHandler f$2;
    public final /* synthetic */ Thread f$3;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda7(Context context, Throwable th, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread) {
        this.f$0 = context;
        this.f$1 = th;
        this.f$2 = uncaughtExceptionHandler;
        this.f$3 = thread;
    }

    public final void run() {
        MainActivity.registerUncaughtExceptionHandler$lambda$2$lambda$1(this.f$0, this.f$1, this.f$2, this.f$3);
    }
}
