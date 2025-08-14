package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$convertToKeycardAccount$2 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonParams;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$convertToKeycardAccount$2(String str) {
        super(0);
        this.$jsonParams = str;
    }

    public final String invoke() {
        String convertToKeycardAccountV2 = Statusgo.convertToKeycardAccountV2(this.$jsonParams);
        Intrinsics.checkNotNullExpressionValue(convertToKeycardAccountV2, "convertToKeycardAccountV2(...)");
        return convertToKeycardAccountV2;
    }
}
