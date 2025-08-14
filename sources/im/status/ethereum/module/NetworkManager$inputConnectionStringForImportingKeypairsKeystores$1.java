package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: NetworkManager.kt */
final class NetworkManager$inputConnectionStringForImportingKeypairsKeystores$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NetworkManager$inputConnectionStringForImportingKeypairsKeystores$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String inputConnectionStringForImportingKeypairsKeystoresV2 = Statusgo.inputConnectionStringForImportingKeypairsKeystoresV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(inputConnectionStringForImportingKeypairsKeystoresV2, "inputConnectionStringFor…gKeypairsKeystoresV2(...)");
        return inputConnectionStringForImportingKeypairsKeystoresV2;
    }
}
