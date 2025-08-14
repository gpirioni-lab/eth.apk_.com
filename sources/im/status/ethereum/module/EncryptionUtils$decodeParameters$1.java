package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$decodeParameters$1 extends Lambda implements Function0 {
    final /* synthetic */ String $decodeParamJSON;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$decodeParameters$1(String str) {
        super(0);
        this.$decodeParamJSON = str;
    }

    public final String invoke() {
        String decodeParameters = Statusgo.decodeParameters(this.$decodeParamJSON);
        Intrinsics.checkNotNullExpressionValue(decodeParameters, "decodeParameters(...)");
        return decodeParameters;
    }
}
