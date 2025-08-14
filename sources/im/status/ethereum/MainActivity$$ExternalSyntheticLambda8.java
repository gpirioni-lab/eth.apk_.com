package im.status.ethereum;

import android.content.DialogInterface;
import java.lang.Thread;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class MainActivity$$ExternalSyntheticLambda8 implements DialogInterface.OnClickListener {
    public final /* synthetic */ Thread.UncaughtExceptionHandler f$0;
    public final /* synthetic */ Thread f$1;
    public final /* synthetic */ Throwable f$2;

    public /* synthetic */ MainActivity$$ExternalSyntheticLambda8(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        this.f$0 = uncaughtExceptionHandler;
        this.f$1 = thread;
        this.f$2 = th;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        MainActivity.registerUncaughtExceptionHandler$lambda$2$lambda$1$lambda$0(this.f$0, this.f$1, this.f$2, dialogInterface, i);
    }
}
