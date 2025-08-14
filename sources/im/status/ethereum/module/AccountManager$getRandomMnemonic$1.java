package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$getRandomMnemonic$1 extends Lambda implements Function0 {
    public static final AccountManager$getRandomMnemonic$1 INSTANCE = new AccountManager$getRandomMnemonic$1();

    AccountManager$getRandomMnemonic$1() {
        super(0);
    }

    public final String invoke() {
        String randomMnemonic = Statusgo.getRandomMnemonic();
        Intrinsics.checkNotNullExpressionValue(randomMnemonic, "getRandomMnemonic(...)");
        return randomMnemonic;
    }
}
