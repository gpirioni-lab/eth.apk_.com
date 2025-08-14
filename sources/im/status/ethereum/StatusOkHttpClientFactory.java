package im.status.ethereum;

import android.util.Log;
import com.facebook.react.modules.network.OkHttpClientFactory;
import com.facebook.react.modules.network.OkHttpClientProvider;
import java.io.ByteArrayInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.OkHttpClient;
import okhttp3.tls.HandshakeCertificates;

/* compiled from: StatusOKHttpClientFactory.kt */
public final class StatusOkHttpClientFactory implements OkHttpClientFactory {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* compiled from: StatusOKHttpClientFactory.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public OkHttpClient createNewNetworkModuleClient() {
        String certificatePem = getCertificatePem();
        if (!(certificatePem.length() > 0)) {
            certificatePem = null;
        }
        if (certificatePem == null) {
            return (OkHttpClient) logAndReturnNull$default(this, "Certificate is empty, cannot create OkHttpClient without a valid certificate", (Exception) null, 2, (Object) null);
        }
        try {
            induceSleep();
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            byte[] bytes = certificatePem.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Certificate generateCertificate = instance.generateCertificate(new ByteArrayInputStream(bytes));
            X509Certificate x509Certificate = generateCertificate instanceof X509Certificate ? (X509Certificate) generateCertificate : null;
            if (x509Certificate == null) {
                return (OkHttpClient) logAndReturnNull$default(this, "Certificate could not be parsed as non-null", (Exception) null, 2, (Object) null);
            }
            try {
                induceSleep();
                HandshakeCertificates build = new HandshakeCertificates.Builder().addPlatformTrustedCertificates().addTrustedCertificate(x509Certificate).build();
                try {
                    return OkHttpClientProvider.createClientBuilder().sslSocketFactory(build.sslSocketFactory(), build.trustManager()).build();
                } catch (Exception e) {
                    return (OkHttpClient) logAndReturnNull("Could not create OkHttpClient", e);
                }
            } catch (Exception e2) {
                return (OkHttpClient) logAndReturnNull("Could not build HandshakeCertificates", e2);
            }
        } catch (Exception e3) {
            return (OkHttpClient) logAndReturnNull("Could not parse certificate", e3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0017 A[Catch:{ Exception -> 0x0023 }] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0018 A[Catch:{ Exception -> 0x0023 }] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x001b A[Catch:{ Exception -> 0x0023 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String getCertificatePem() {
        /*
            r3 = this;
            im.status.ethereum.module.StatusPackage$Companion r0 = im.status.ethereum.module.StatusPackage.Companion     // Catch:{ Exception -> 0x0023 }
            java.lang.String r0 = r0.getImageTLSCert()     // Catch:{ Exception -> 0x0023 }
            r1 = 1
            if (r0 == 0) goto L_0x0012
            boolean r2 = kotlin.text.StringsKt__StringsJVMKt.isBlank(r0)     // Catch:{ Exception -> 0x0023 }
            if (r2 == 0) goto L_0x0010
            goto L_0x0012
        L_0x0010:
            r2 = 0
            goto L_0x0013
        L_0x0012:
            r2 = r1
        L_0x0013:
            r1 = r1 ^ r2
            r2 = 0
            if (r1 == 0) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r0 = r2
        L_0x0019:
            if (r0 != 0) goto L_0x002a
            java.lang.String r0 = "Certificate PEM string is null or empty"
            r1 = 2
            java.lang.String r0 = logAndReturnEmpty$default(r3, r0, r2, r1, r2)     // Catch:{ Exception -> 0x0023 }
            goto L_0x002a
        L_0x0023:
            r0 = move-exception
            java.lang.String r1 = "Could not getImageTLSCert"
            java.lang.String r0 = r3.logAndReturnEmpty(r1, r0)
        L_0x002a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.StatusOkHttpClientFactory.getCertificatePem():java.lang.String");
    }

    private final void induceSleep() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Log.e("StatusOkHttpClientFactory", "Sleep interrupted", e);
        }
    }

    static /* synthetic */ Void logAndReturnNull$default(StatusOkHttpClientFactory statusOkHttpClientFactory, String str, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            exc = null;
        }
        return statusOkHttpClientFactory.logAndReturnNull(str, exc);
    }

    private final Void logAndReturnNull(String str, Exception exc) {
        Log.e("StatusOkHttpClientFactory", str, exc);
        return null;
    }

    static /* synthetic */ String logAndReturnEmpty$default(StatusOkHttpClientFactory statusOkHttpClientFactory, String str, Exception exc, int i, Object obj) {
        if ((i & 2) != 0) {
            exc = null;
        }
        return statusOkHttpClientFactory.logAndReturnEmpty(str, exc);
    }

    private final String logAndReturnEmpty(String str, Exception exc) {
        Log.e("StatusOkHttpClientFactory", str, exc);
        return "";
    }
}
