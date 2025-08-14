package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$convertToKeycardAccount$1 extends Lambda implements Function0 {
    final /* synthetic */ String $keyStoreDir;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$convertToKeycardAccount$1(String str) {
        super(0);
        this.$keyStoreDir = str;
    }

    public final String invoke() {
        String initKeystore = Statusgo.initKeystore(this.$keyStoreDir);
        Intrinsics.checkNotNullExpressionValue(initKeystore, "initKeystore(...)");
        return initKeystore;
    }
}
