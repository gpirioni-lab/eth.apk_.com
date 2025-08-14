package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$appStateChange$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StatusModule$appStateChange$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String appStateChangeV2 = Statusgo.appStateChangeV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(appStateChangeV2, "appStateChangeV2(...)");
        return appStateChangeV2;
    }
}
