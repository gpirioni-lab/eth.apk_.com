package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$getConnectionStringForExportingKeypairsKeystores$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$getConnectionStringForExportingKeypairsKeystores$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String connectionStringForExportingKeypairsKeystores = Statusgo.getConnectionStringForExportingKeypairsKeystores(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(connectionStringForExportingKeypairsKeystores, "getConnectionStringForEx…ingKeypairsKeystores(...)");
        return connectionStringForExportingKeypairsKeystores;
    }
}
