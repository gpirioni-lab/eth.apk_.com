package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$createAccountFromPrivateKey$1 extends Lambda implements Function0 {
    final /* synthetic */ String $json;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$createAccountFromPrivateKey$1(String str) {
        super(0);
        this.$json = str;
    }

    public final String invoke() {
        String createAccountFromPrivateKey = Statusgo.createAccountFromPrivateKey(this.$json);
        Intrinsics.checkNotNullExpressionValue(createAccountFromPrivateKey, "createAccountFromPrivateKey(...)");
        return createAccountFromPrivateKey;
    }
}
