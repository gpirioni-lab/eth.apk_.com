package im.status.ethereum;

import android.content.Context;
import java.lang.Thread;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda6 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ Context f$0;
    public final /* synthetic */ Thread.UncaughtExceptionHandler f$1;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda6(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f$0 = context;
        this.f$1 = uncaughtExceptionHandler;
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        MainActivity.registerUncaughtExceptionHandler$lambda$2(this.f$0, this.f$1, thread, th);
    }
}
