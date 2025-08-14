package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$sha3$1 extends Lambda implements Function0 {
    final /* synthetic */ String $str;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$sha3$1(String str) {
        super(0);
        this.$str = str;
    }

    public final String invoke() {
        String sha3 = Statusgo.sha3(this.$str);
        Intrinsics.checkNotNullExpressionValue(sha3, "sha3(...)");
        return sha3;
    }
}
