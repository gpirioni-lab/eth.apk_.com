package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$connectionChange$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StatusModule$connectionChange$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String connectionChangeV2 = Statusgo.connectionChangeV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(connectionChangeV2, "connectionChangeV2(...)");
        return connectionChangeV2;
    }
}
