package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$signMessage$1 extends Lambda implements Function0 {
    final /* synthetic */ String $rpcParams;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$signMessage$1(String str) {
        super(0);
        this.$rpcParams = str;
    }

    public final String invoke() {
        String signMessage = Statusgo.signMessage(this.$rpcParams);
        Intrinsics.checkNotNullExpressionValue(signMessage, "signMessage(...)");
        return signMessage;
    }
}
