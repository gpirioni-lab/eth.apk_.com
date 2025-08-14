package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: LogManager.kt */
final class LogManager$setPreLoginLogLevel$1 extends Lambda implements Function0 {
    final /* synthetic */ String $setPreLoginLogLevelRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LogManager$setPreLoginLogLevel$1(String str) {
        super(0);
        this.$setPreLoginLogLevelRequest = str;
    }

    public final String invoke() {
        String preLoginLogLevel = Statusgo.setPreLoginLogLevel(this.$setPreLoginLogLevelRequest);
        Intrinsics.checkNotNullExpressionValue(preLoginLogLevel, "setPreLoginLogLevel(...)");
        return preLoginLogLevel;
    }
}
