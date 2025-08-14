package okhttp3.tls.internal;

import java.net.Socket;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.X509ExtendedTrustManager;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

@IgnoreJRERequirement
/* compiled from: InsecureExtendedTrustManager.kt */
public final class InsecureExtendedTrustManager extends X509ExtendedTrustManager {
    private final X509ExtendedTrustManager delegate;
    private final List<String> insecureHosts;

    public InsecureExtendedTrustManager(X509ExtendedTrustManager x509ExtendedTrustManager, List<String> list) {
        Intrinsics.checkNotNullParameter(x509ExtendedTrustManager, "delegate");
        Intrinsics.checkNotNullParameter(list, "insecureHosts");
        this.delegate = x509ExtendedTrustManager;
        this.insecureHosts = list;
    }

    public X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] acceptedIssuers = this.delegate.getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "delegate.acceptedIssuers");
        return acceptedIssuers;
    }

    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        Intrinsics.checkNotNullParameter(socket, "socket");
        if (!this.insecureHosts.contains(Util.peerName(socket))) {
            this.delegate.checkServerTrusted(x509CertificateArr, str, socket);
        }
    }

    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        Intrinsics.checkNotNullParameter(sSLEngine, "engine");
        if (!this.insecureHosts.contains(sSLEngine.getPeerHost())) {
            this.delegate.checkServerTrusted(x509CertificateArr, str, sSLEngine);
        }
    }

    public Void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        throw new CertificateException("Unsupported operation");
    }

    public Void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        throw new CertificateException("Unsupported operation");
    }

    public Void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        throw new CertificateException("Unsupported operation");
    }

    public Void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        throw new CertificateException("Unsupported operation");
    }
}
