package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$acceptTerms$1 extends Lambda implements Function0 {
    public static final AccountManager$acceptTerms$1 INSTANCE = new AccountManager$acceptTerms$1();

    AccountManager$acceptTerms$1() {
        super(0);
    }

    public final String invoke() {
        String acceptTerms = Statusgo.acceptTerms();
        Intrinsics.checkNotNullExpressionValue(acceptTerms, "acceptTerms(...)");
        return acceptTerms;
    }
}
