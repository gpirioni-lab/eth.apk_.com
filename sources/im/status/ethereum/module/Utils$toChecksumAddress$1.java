package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: Utils.kt */
final class Utils$toChecksumAddress$1 extends Lambda implements Function0 {
    final /* synthetic */ String $address;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Utils$toChecksumAddress$1(String str) {
        super(0);
        this.$address = str;
    }

    public final String invoke() {
        String checksumAddress = Statusgo.toChecksumAddress(this.$address);
        Intrinsics.checkNotNullExpressionValue(checksumAddress, "toChecksumAddress(...)");
        return checksumAddress;
    }
}
