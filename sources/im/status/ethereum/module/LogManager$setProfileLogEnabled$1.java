package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: LogManager.kt */
final class LogManager$setProfileLogEnabled$1 extends Lambda implements Function0 {
    final /* synthetic */ String $setProfileLogEnabledRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LogManager$setProfileLogEnabled$1(String str) {
        super(0);
        this.$setProfileLogEnabledRequest = str;
    }

    public final String invoke() {
        String profileLogEnabled = Statusgo.setProfileLogEnabled(this.$setProfileLogEnabledRequest);
        Intrinsics.checkNotNullExpressionValue(profileLogEnabled, "setProfileLogEnabled(...)");
        return profileLogEnabled;
    }
}
