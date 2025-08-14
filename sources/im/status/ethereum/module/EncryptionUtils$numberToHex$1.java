package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$numberToHex$1 extends Lambda implements Function0 {
    final /* synthetic */ String $numString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$numberToHex$1(String str) {
        super(0);
        this.$numString = str;
    }

    public final String invoke() {
        String numberToHex = Statusgo.numberToHex(this.$numString);
        Intrinsics.checkNotNullExpressionValue(numberToHex, "numberToHex(...)");
        return numberToHex;
    }
}
