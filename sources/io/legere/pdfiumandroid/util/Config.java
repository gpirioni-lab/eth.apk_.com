package io.legere.pdfiumandroid.util;

import io.legere.pdfiumandroid.DefaultLogger;
import io.legere.pdfiumandroid.LoggerInterface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Config.kt */
public final class Config {
    private final AlreadyClosedBehavior alreadyClosedBehavior;
    private final LoggerInterface logger;

    public Config() {
        this((LoggerInterface) null, (AlreadyClosedBehavior) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Config copy$default(Config config, LoggerInterface loggerInterface, AlreadyClosedBehavior alreadyClosedBehavior2, int i, Object obj) {
        if ((i & 1) != 0) {
            loggerInterface = config.logger;
        }
        if ((i & 2) != 0) {
            alreadyClosedBehavior2 = config.alreadyClosedBehavior;
        }
        return config.copy(loggerInterface, alreadyClosedBehavior2);
    }

    public final LoggerInterface component1() {
        return this.logger;
    }

    public final AlreadyClosedBehavior component2() {
        return this.alreadyClosedBehavior;
    }

    public final Config copy(LoggerInterface loggerInterface, AlreadyClosedBehavior alreadyClosedBehavior2) {
        Intrinsics.checkNotNullParameter(loggerInterface, "logger");
        Intrinsics.checkNotNullParameter(alreadyClosedBehavior2, "alreadyClosedBehavior");
        return new Config(loggerInterface, alreadyClosedBehavior2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        return Intrinsics.areEqual(this.logger, config.logger) && this.alreadyClosedBehavior == config.alreadyClosedBehavior;
    }

    public int hashCode() {
        return (this.logger.hashCode() * 31) + this.alreadyClosedBehavior.hashCode();
    }

    public String toString() {
        return "Config(logger=" + this.logger + ", alreadyClosedBehavior=" + this.alreadyClosedBehavior + ')';
    }

    public Config(LoggerInterface loggerInterface, AlreadyClosedBehavior alreadyClosedBehavior2) {
        Intrinsics.checkNotNullParameter(loggerInterface, "logger");
        Intrinsics.checkNotNullParameter(alreadyClosedBehavior2, "alreadyClosedBehavior");
        this.logger = loggerInterface;
        this.alreadyClosedBehavior = alreadyClosedBehavior2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Config(LoggerInterface loggerInterface, AlreadyClosedBehavior alreadyClosedBehavior2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new DefaultLogger() : loggerInterface, (i & 2) != 0 ? AlreadyClosedBehavior.EXCEPTION : alreadyClosedBehavior2);
    }

    public final LoggerInterface getLogger() {
        return this.logger;
    }

    public final AlreadyClosedBehavior getAlreadyClosedBehavior() {
        return this.alreadyClosedBehavior;
    }
}
