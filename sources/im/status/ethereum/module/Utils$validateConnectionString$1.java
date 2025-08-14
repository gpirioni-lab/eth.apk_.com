package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: Utils.kt */
final class Utils$validateConnectionString$1 extends Lambda implements Function0 {
    final /* synthetic */ String $connectionString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Utils$validateConnectionString$1(String str) {
        super(0);
        this.$connectionString = str;
    }

    public final String invoke() {
        String validateConnectionString = Statusgo.validateConnectionString(this.$connectionString);
        Intrinsics.checkNotNullExpressionValue(validateConnectionString, "validateConnectionString(...)");
        return validateConnectionString;
    }
}
