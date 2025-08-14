package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$multiAccountStoreDerived$1 extends Lambda implements Function0 {
    final /* synthetic */ String $json;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$multiAccountStoreDerived$1(String str) {
        super(0);
        this.$json = str;
    }

    public final String invoke() {
        String multiAccountStoreDerivedAccounts = Statusgo.multiAccountStoreDerivedAccounts(this.$json);
        Intrinsics.checkNotNullExpressionValue(multiAccountStoreDerivedAccounts, "multiAccountStoreDerivedAccounts(...)");
        return multiAccountStoreDerivedAccounts;
    }
}
