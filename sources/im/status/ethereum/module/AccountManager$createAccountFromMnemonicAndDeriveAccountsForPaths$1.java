package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$createAccountFromMnemonicAndDeriveAccountsForPaths$1 extends Lambda implements Function0 {
    final /* synthetic */ String $mnemonic;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$createAccountFromMnemonicAndDeriveAccountsForPaths$1(String str) {
        super(0);
        this.$mnemonic = str;
    }

    public final String invoke() {
        String createAccountFromMnemonicAndDeriveAccountsForPaths = Statusgo.createAccountFromMnemonicAndDeriveAccountsForPaths(this.$mnemonic);
        Intrinsics.checkNotNullExpressionValue(createAccountFromMnemonicAndDeriveAccountsForPaths, "createAccountFromMnemoni…riveAccountsForPaths(...)");
        return createAccountFromMnemonicAndDeriveAccountsForPaths;
    }
}
