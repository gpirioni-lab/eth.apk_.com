package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$deserializeAndCompressKey$1 extends Lambda implements Function0 {
    final /* synthetic */ String $desktopKey;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$deserializeAndCompressKey$1(String str) {
        super(0);
        this.$desktopKey = str;
    }

    public final String invoke() {
        String deserializeAndCompressKey = Statusgo.deserializeAndCompressKey(this.$desktopKey);
        Intrinsics.checkNotNullExpressionValue(deserializeAndCompressKey, "deserializeAndCompressKey(...)");
        return deserializeAndCompressKey;
    }
}
