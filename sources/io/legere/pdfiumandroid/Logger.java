package io.legere.pdfiumandroid;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Logger.kt */
public final class Logger implements LoggerInterface {
    public static final Logger INSTANCE = new Logger();
    private static LoggerInterface logger;

    private Logger() {
    }

    public void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        LoggerInterface loggerInterface = logger;
        if (loggerInterface != null) {
            loggerInterface.d(str, str2);
        }
    }

    public void e(String str, Throwable th, String str2) {
        Intrinsics.checkNotNullParameter(str, "tag");
        LoggerInterface loggerInterface = logger;
        if (loggerInterface != null) {
            loggerInterface.e(str, th, str2);
        }
    }

    public final void setLogger(LoggerInterface loggerInterface) {
        Intrinsics.checkNotNullParameter(loggerInterface, "logger");
        logger = loggerInterface;
    }
}
