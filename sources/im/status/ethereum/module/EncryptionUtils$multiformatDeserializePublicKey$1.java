package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;
import statusgo.Statusgo;

/* compiled from: EncryptionUtils.kt */
final class EncryptionUtils$multiformatDeserializePublicKey$1 extends Lambda implements Function0 {
    final /* synthetic */ JSONObject $params;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    EncryptionUtils$multiformatDeserializePublicKey$1(JSONObject jSONObject) {
        super(0);
        this.$params = jSONObject;
    }

    public final String invoke() {
        String multiformatDeserializePublicKeyV2 = Statusgo.multiformatDeserializePublicKeyV2(this.$params.toString());
        Intrinsics.checkNotNullExpressionValue(multiformatDeserializePublicKeyV2, "multiformatDeserializePublicKeyV2(...)");
        return multiformatDeserializePublicKeyV2;
    }
}
