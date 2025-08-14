package okhttp3.tls;

import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okhttp3.tls.internal.TlsUtil;

/* compiled from: HandshakeCertificates.kt */
public final class HandshakeCertificates {
    private final X509KeyManager keyManager;
    private final X509TrustManager trustManager;

    public /* synthetic */ HandshakeCertificates(X509KeyManager x509KeyManager, X509TrustManager x509TrustManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(x509KeyManager, x509TrustManager);
    }

    private HandshakeCertificates(X509KeyManager x509KeyManager, X509TrustManager x509TrustManager) {
        this.keyManager = x509KeyManager;
        this.trustManager = x509TrustManager;
    }

    public final X509KeyManager keyManager() {
        return this.keyManager;
    }

    public final X509TrustManager trustManager() {
        return this.trustManager;
    }

    /* renamed from: -deprecated_keyManager  reason: not valid java name */
    public final X509KeyManager m659deprecated_keyManager() {
        return this.keyManager;
    }

    /* renamed from: -deprecated_trustManager  reason: not valid java name */
    public final X509TrustManager m660deprecated_trustManager() {
        return this.trustManager;
    }

    public final SSLSocketFactory sslSocketFactory() {
        SSLSocketFactory socketFactory = sslContext().getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(socketFactory, "sslContext().socketFactory");
        return socketFactory;
    }

    public final SSLContext sslContext() {
        SSLContext newSSLContext = Platform.Companion.get().newSSLContext();
        newSSLContext.init(new KeyManager[]{keyManager()}, new TrustManager[]{trustManager()}, new SecureRandom());
        return newSSLContext;
    }

    /* compiled from: HandshakeCertificates.kt */
    public static final class Builder {
        private HeldCertificate heldCertificate;
        private final List<String> insecureHosts = new ArrayList();
        private X509Certificate[] intermediates;
        private final List<X509Certificate> trustedCertificates = new ArrayList();

        public final Builder heldCertificate(HeldCertificate heldCertificate2, X509Certificate... x509CertificateArr) {
            Intrinsics.checkNotNullParameter(heldCertificate2, "heldCertificate");
            Intrinsics.checkNotNullParameter(x509CertificateArr, "intermediates");
            this.heldCertificate = heldCertificate2;
            this.intermediates = (X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length);
            return this;
        }

        public final Builder addTrustedCertificate(X509Certificate x509Certificate) {
            Intrinsics.checkNotNullParameter(x509Certificate, "certificate");
            this.trustedCertificates.add(x509Certificate);
            return this;
        }

        public final Builder addPlatformTrustedCertificates() {
            X509TrustManager platformTrustManager = Platform.Companion.get().platformTrustManager();
            List<X509Certificate> list = this.trustedCertificates;
            X509Certificate[] acceptedIssuers = platformTrustManager.getAcceptedIssuers();
            Collections.addAll(list, Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
            return this;
        }

        public final Builder addInsecureHost(String str) {
            Intrinsics.checkNotNullParameter(str, "hostname");
            this.insecureHosts.add(str);
            return this;
        }

        public final HandshakeCertificates build() {
            List<T> immutableList = Util.toImmutableList(this.insecureHosts);
            HeldCertificate heldCertificate2 = this.heldCertificate;
            X509Certificate[] x509CertificateArr = this.intermediates;
            if (x509CertificateArr == null) {
                x509CertificateArr = new X509Certificate[0];
            }
            return new HandshakeCertificates(TlsUtil.newKeyManager((String) null, heldCertificate2, (X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length)), TlsUtil.newTrustManager((String) null, this.trustedCertificates, immutableList), (DefaultConstructorMarker) null);
        }
    }
}
