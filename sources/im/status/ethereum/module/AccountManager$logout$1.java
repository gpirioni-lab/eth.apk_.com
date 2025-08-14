package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$logout$1 extends Lambda implements Function0 {
    public static final AccountManager$logout$1 INSTANCE = new AccountManager$logout$1();

    AccountManager$logout$1() {
        super(0);
    }

    public final String invoke() {
        String logout = Statusgo.logout();
        Intrinsics.checkNotNullExpressionValue(logout, "logout(...)");
        return logout;
    }
}
