package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: LogManager.kt */
final class LogManager$setProfileLogLevel$1 extends Lambda implements Function0 {
    final /* synthetic */ String $setProfileLogLevelRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LogManager$setProfileLogLevel$1(String str) {
        super(0);
        this.$setProfileLogLevelRequest = str;
    }

    public final String invoke() {
        String profileLogLevel = Statusgo.setProfileLogLevel(this.$setProfileLogLevelRequest);
        Intrinsics.checkNotNullExpressionValue(profileLogLevel, "setProfileLogLevel(...)");
        return profileLogLevel;
    }
}
