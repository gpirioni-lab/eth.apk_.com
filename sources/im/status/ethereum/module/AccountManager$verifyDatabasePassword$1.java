package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$verifyDatabasePassword$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$verifyDatabasePassword$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String verifyDatabasePasswordV2 = Statusgo.verifyDatabasePasswordV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(verifyDatabasePasswordV2, "verifyDatabasePasswordV2(...)");
        return verifyDatabasePasswordV2;
    }
}
