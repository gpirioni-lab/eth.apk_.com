package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;
import statusgo.Statusgo;

/* compiled from: Utils.kt */
final class Utils$migrateKeyStoreDir$1 extends Lambda implements Function0 {
    final /* synthetic */ JSONObject $jsonParams;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Utils$migrateKeyStoreDir$1(JSONObject jSONObject) {
        super(0);
        this.$jsonParams = jSONObject;
    }

    public final String invoke() {
        String migrateKeyStoreDirV2 = Statusgo.migrateKeyStoreDirV2(this.$jsonParams.toString());
        Intrinsics.checkNotNullExpressionValue(migrateKeyStoreDirV2, "migrateKeyStoreDirV2(...)");
        return migrateKeyStoreDirV2;
    }
}
