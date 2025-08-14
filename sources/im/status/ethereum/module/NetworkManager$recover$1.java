package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$recover$1 extends Lambda implements Function0 {
    final /* synthetic */ String $rpcParams;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$recover$1(String str) {
        super(0);
        this.$rpcParams = str;
    }

    public final String invoke() {
        String recover = Statusgo.recover(this.$rpcParams);
        Intrinsics.checkNotNullExpressionValue(recover, "recover(...)");
        return recover;
    }
}
