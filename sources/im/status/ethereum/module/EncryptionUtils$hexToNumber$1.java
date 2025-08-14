package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$hexToNumber$1 extends Lambda implements Function0 {
    final /* synthetic */ String $hex;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$hexToNumber$1(String str) {
        super(0);
        this.$hex = str;
    }

    public final String invoke() {
        String hexToNumber = Statusgo.hexToNumber(this.$hex);
        Intrinsics.checkNotNullExpressionValue(hexToNumber, "hexToNumber(...)");
        return hexToNumber;
    }
}
