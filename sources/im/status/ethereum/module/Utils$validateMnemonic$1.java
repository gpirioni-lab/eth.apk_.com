package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: Utils.kt */
final class Utils$validateMnemonic$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Utils$validateMnemonic$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String validateMnemonicV2 = Statusgo.validateMnemonicV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(validateMnemonicV2, "validateMnemonicV2(...)");
        return validateMnemonicV2;
    }
}
