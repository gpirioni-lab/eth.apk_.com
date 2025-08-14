package im.status.ethereum.module;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import statusgo.Statusgo;

/* compiled from: StatusPackage.kt */
final class StatusPackage$Companion$getImageTLSCert$1 extends Lambda implements Function0 {
    public static final StatusPackage$Companion$getImageTLSCert$1 INSTANCE = new StatusPackage$Companion$getImageTLSCert$1();

    StatusPackage$Companion$getImageTLSCert$1() {
        super(0);
    }

    public final String invoke() {
        String imageServerTLSCert = Statusgo.imageServerTLSCert();
        Intrinsics.checkNotNullExpressionValue(imageServerTLSCert, "imageServerTLSCert(...)");
        return imageServerTLSCert;
    }
}
