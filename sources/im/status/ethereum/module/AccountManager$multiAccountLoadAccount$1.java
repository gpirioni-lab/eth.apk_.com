package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$multiAccountLoadAccount$1 extends Lambda implements Function0 {
    final /* synthetic */ String $json;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$multiAccountLoadAccount$1(String str) {
        super(0);
        this.$json = str;
    }

    public final String invoke() {
        String multiAccountLoadAccount = Statusgo.multiAccountLoadAccount(this.$json);
        Intrinsics.checkNotNullExpressionValue(multiAccountLoadAccount, "multiAccountLoadAccount(...)");
        return multiAccountLoadAccount;
    }
}
