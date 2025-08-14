package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$restoreAccountAndLogin$1 extends Lambda implements Function0 {
    final /* synthetic */ String $restoreAccountRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$restoreAccountAndLogin$1(String str) {
        super(0);
        this.$restoreAccountRequest = str;
    }

    public final String invoke() {
        String restoreAccountAndLogin = Statusgo.restoreAccountAndLogin(this.$restoreAccountRequest);
        Intrinsics.checkNotNullExpressionValue(restoreAccountAndLogin, "restoreAccountAndLogin(...)");
        return restoreAccountAndLogin;
    }
}
