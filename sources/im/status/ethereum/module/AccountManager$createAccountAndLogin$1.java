package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$createAccountAndLogin$1 extends Lambda implements Function0 {
    final /* synthetic */ String $createAccountRequest;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$createAccountAndLogin$1(String str) {
        super(0);
        this.$createAccountRequest = str;
    }

    public final String invoke() {
        String createAccountAndLogin = Statusgo.createAccountAndLogin(this.$createAccountRequest);
        Intrinsics.checkNotNullExpressionValue(createAccountAndLogin, "createAccountAndLogin(...)");
        return createAccountAndLogin;
    }
}
