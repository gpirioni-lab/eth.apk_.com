package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$addCentralizedMetric$1 extends Lambda implements Function0 {
    final /* synthetic */ String $request;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StatusModule$addCentralizedMetric$1(String str) {
        super(0);
        this.$request = str;
    }

    public final String invoke() {
        String addCentralizedMetric = Statusgo.addCentralizedMetric(this.$request);
        Intrinsics.checkNotNullExpressionValue(addCentralizedMetric, "addCentralizedMetric(...)");
        return addCentralizedMetric;
    }
}
