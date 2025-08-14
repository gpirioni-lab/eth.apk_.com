package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusModule.kt */
final class StatusModule$deleteImportedKey$1 extends Lambda implements Function0 {
    final /* synthetic */ String $jsonString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StatusModule$deleteImportedKey$1(String str) {
        super(0);
        this.$jsonString = str;
    }

    public final String invoke() {
        String deleteImportedKeyV2 = Statusgo.deleteImportedKeyV2(this.$jsonString);
        Intrinsics.checkNotNullExpressionValue(deleteImportedKeyV2, "deleteImportedKeyV2(...)");
        return deleteImportedKeyV2;
    }
}
