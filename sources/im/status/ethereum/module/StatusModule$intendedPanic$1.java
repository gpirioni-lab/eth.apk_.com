package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$intendedPanic$1 extends Lambda implements Function0 {
    final /* synthetic */ String $message;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StatusModule$intendedPanic$1(String str) {
        super(0);
        this.$message = str;
    }

    public final String invoke() {
        String intendedPanic = Statusgo.intendedPanic(this.$message);
        Intrinsics.checkNotNullExpressionValue(intendedPanic, "intendedPanic(...)");
        return intendedPanic;
    }
}
