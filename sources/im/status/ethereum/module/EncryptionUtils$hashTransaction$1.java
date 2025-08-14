package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$hashTransaction$1 extends Lambda implements Function0 {
    final /* synthetic */ String $txArgsJSON;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$hashTransaction$1(String str) {
        super(0);
        this.$txArgsJSON = str;
    }

    public final String invoke() {
        String hashTransaction = Statusgo.hashTransaction(this.$txArgsJSON);
        Intrinsics.checkNotNullExpressionValue(hashTransaction, "hashTransaction(...)");
        return hashTransaction;
    }
}
