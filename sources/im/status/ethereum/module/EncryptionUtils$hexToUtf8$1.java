package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$hexToUtf8$1 extends Lambda implements Function0 {
    final /* synthetic */ String $str;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$hexToUtf8$1(String str) {
        super(0);
        this.$str = str;
    }

    public final String invoke() {
        String hexToUtf8 = Statusgo.hexToUtf8(this.$str);
        Intrinsics.checkNotNullExpressionValue(hexToUtf8, "hexToUtf8(...)");
        return hexToUtf8;
    }
}
