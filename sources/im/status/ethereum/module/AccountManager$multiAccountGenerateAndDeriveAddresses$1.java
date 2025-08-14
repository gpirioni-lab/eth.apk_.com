package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$multiAccountGenerateAndDeriveAddresses$1 extends Lambda implements Function0 {
    final /* synthetic */ String $json;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$multiAccountGenerateAndDeriveAddresses$1(String str) {
        super(0);
        this.$json = str;
    }

    public final String invoke() {
        String multiAccountGenerateAndDeriveAddresses = Statusgo.multiAccountGenerateAndDeriveAddresses(this.$json);
        Intrinsics.checkNotNullExpressionValue(multiAccountGenerateAndDeriveAddresses, "multiAccountGenerateAndDeriveAddresses(...)");
        return multiAccountGenerateAndDeriveAddresses;
    }
}
