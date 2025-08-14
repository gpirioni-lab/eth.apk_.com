package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$callPrivateRPC$1 extends Lambda implements Function0 {
    final /* synthetic */ String $payload;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$callPrivateRPC$1(String str) {
        super(0);
        this.$payload = str;
    }

    public final String invoke() {
        String callPrivateRPC = Statusgo.callPrivateRPC(this.$payload);
        Intrinsics.checkNotNullExpressionValue(callPrivateRPC, "callPrivateRPC(...)");
        return callPrivateRPC;
    }
}
