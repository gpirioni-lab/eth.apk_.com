package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: Utils.kt */
final class Utils$migrateKeyStoreDir$2 extends Lambda implements Function0 {
    final /* synthetic */ String $keydir;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Utils$migrateKeyStoreDir$2(String str) {
        super(0);
        this.$keydir = str;
    }

    public final String invoke() {
        String initKeystore = Statusgo.initKeystore(this.$keydir);
        Intrinsics.checkNotNullExpressionValue(initKeystore, "initKeystore(...)");
        return initKeystore;
    }
}
