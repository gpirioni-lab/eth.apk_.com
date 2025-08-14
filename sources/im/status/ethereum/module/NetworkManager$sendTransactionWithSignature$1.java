package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$sendTransactionWithSignature$1 extends Lambda implements Function0 {
    final /* synthetic */ String $signature;
    final /* synthetic */ String $txArgsJSON;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$sendTransactionWithSignature$1(String str, String str2) {
        super(0);
        this.$txArgsJSON = str;
        this.$signature = str2;
    }

    public final String invoke() {
        String sendTransactionWithSignature = Statusgo.sendTransactionWithSignature(this.$txArgsJSON, this.$signature);
        Intrinsics.checkNotNullExpressionValue(sendTransactionWithSignature, "sendTransactionWithSignature(...)");
        return sendTransactionWithSignature;
    }
}
