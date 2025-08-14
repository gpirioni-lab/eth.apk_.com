package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$callRPC$1 extends Lambda implements Function0 {
    final /* synthetic */ String $payload;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$callRPC$1(String str) {
        super(0);
        this.$payload = str;
    }

    public final String invoke() {
        String callRPC = Statusgo.callRPC(this.$payload);
        Intrinsics.checkNotNullExpressionValue(callRPC, "callRPC(...)");
        return callRPC;
    }
}
