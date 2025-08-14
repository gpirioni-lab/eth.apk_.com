package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$serializeLegacyKey$1 extends Lambda implements Function0 {
    final /* synthetic */ String $publicKey;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$serializeLegacyKey$1(String str) {
        super(0);
        this.$publicKey = str;
    }

    public final String invoke() {
        String serializeLegacyKey = Statusgo.serializeLegacyKey(this.$publicKey);
        Intrinsics.checkNotNullExpressionValue(serializeLegacyKey, "serializeLegacyKey(...)");
        return serializeLegacyKey;
    }
}
