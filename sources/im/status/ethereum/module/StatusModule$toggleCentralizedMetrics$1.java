package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$toggleCentralizedMetrics$1 extends Lambda implements Function0 {
    final /* synthetic */ String $request;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StatusModule$toggleCentralizedMetrics$1(String str) {
        super(0);
        this.$request = str;
    }

    public final String invoke() {
        String str = Statusgo.toggleCentralizedMetrics(this.$request);
        Intrinsics.checkNotNullExpressionValue(str, "toggleCentralizedMetrics(...)");
        return str;
    }
}
