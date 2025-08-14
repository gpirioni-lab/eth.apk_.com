package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: AccountManager.kt */
final class AccountManager$initializeApplication$1 extends Lambda implements Function0 {
    final /* synthetic */ String $request;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccountManager$initializeApplication$1(String str) {
        super(0);
        this.$request = str;
    }

    public final String invoke() {
        String initializeApplication = Statusgo.initializeApplication(this.$request);
        Intrinsics.checkNotNullExpressionValue(initializeApplication, "initializeApplication(...)");
        return initializeApplication;
    }
}
