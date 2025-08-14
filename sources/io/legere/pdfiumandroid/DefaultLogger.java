package io.legere.pdfiumandroid;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Logger.kt */
public final class DefaultLogger implements LoggerInterface {
    public void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        if (str2 != null) {
            Log.d(str, str2);
        }
    }

    public void e(String str, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        Log.e(str, str2, th);
    }
}
