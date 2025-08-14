package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: DatabaseManager.kt */
final class DatabaseManager$exportUnencryptedDatabase$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonParams;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DatabaseManager$exportUnencryptedDatabase$1(String str) {
        super(0);
        this.$jsonParams = str;
    }

    public final String invoke() {
        String exportUnencryptedDatabaseV2 = Statusgo.exportUnencryptedDatabaseV2(this.$jsonParams);
        Intrinsics.checkNotNullExpressionValue(exportUnencryptedDatabaseV2, "exportUnencryptedDatabaseV2(...)");
        return exportUnencryptedDatabaseV2;
    }
}
