package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$utf8ToHex$1 extends Lambda implements Function0 {
    final /* synthetic */ String $str;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$utf8ToHex$1(String str) {
        super(0);
        this.$str = str;
    }

    public final String invoke() {
        String utf8ToHex = Statusgo.utf8ToHex(this.$str);
        Intrinsics.checkNotNullExpressionValue(utf8ToHex, "utf8ToHex(...)");
        return utf8ToHex;
    }
}
