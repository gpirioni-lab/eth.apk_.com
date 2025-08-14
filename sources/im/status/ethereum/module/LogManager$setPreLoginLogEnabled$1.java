package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: LogManager.kt */
final class LogManager$setPreLoginLogEnabled$1 extends Lambda implements Function0 {
    final /* synthetic */ String $setPreLoginLogEnabledRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LogManager$setPreLoginLogEnabled$1(String str) {
        super(0);
        this.$setPreLoginLogEnabledRequest = str;
    }

    public final String invoke() {
        String preLoginLogEnabled = Statusgo.setPreLoginLogEnabled(this.$setPreLoginLogEnabledRequest);
        Intrinsics.checkNotNullExpressionValue(preLoginLogEnabled, "setPreLoginLogEnabled(...)");
        return preLoginLogEnabled;
    }
}
