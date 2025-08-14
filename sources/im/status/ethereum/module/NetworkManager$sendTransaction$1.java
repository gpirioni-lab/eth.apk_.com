package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$sendTransaction$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$sendTransaction$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String sendTransactionV2 = Statusgo.sendTransactionV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(sendTransactionV2, "sendTransactionV2(...)");
        return sendTransactionV2;
    }
}
