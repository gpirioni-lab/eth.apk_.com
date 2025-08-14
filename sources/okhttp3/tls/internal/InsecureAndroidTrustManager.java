package okhttp3.tls.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InsecureAndroidTrustManager.kt */
public final class InsecureAndroidTrustManager implements X509TrustManager {
    private final Method checkServerTrustedMethod;
    private final X509TrustManager delegate;
    private final List<String> insecureHosts;

    public InsecureAndroidTrustManager(X509TrustManager x509TrustManager, List<String> list) {
        Method method;
        Class<String> cls = String.class;
        Intrinsics.checkNotNullParameter(x509TrustManager, "delegate");
        Intrinsics.checkNotNullParameter(list, "insecureHosts");
        this.delegate = x509TrustManager;
        this.insecureHosts = list;
        try {
            method = x509TrustManager.getClass().getMethod("checkServerTrusted", new Class[]{X509Certificate[].class, cls, cls});
        } catch (NoSuchMethodException unused) {
            method = null;
        }
        this.checkServerTrustedMethod = method;
    }

    public final List<Certificate> checkServerTrusted(X509Certificate[] x509CertificateArr, String str, String str2) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        Intrinsics.checkNotNullParameter(str2, "host");
        if (this.insecureHosts.contains(str2)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            Method method = this.checkServerTrustedMethod;
            if (method != null) {
                Object invoke = method.invoke(this.delegate, new Object[]{x509CertificateArr, str, str2});
                if (invoke != null) {
                    return (List) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<java.security.cert.Certificate>");
            }
            throw new CertificateException("Failed to call checkServerTrusted");
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            Intrinsics.checkNotNullExpressionValue(targetException, "e.targetException");
            throw targetException;
        }
    }

    public X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] acceptedIssuers = this.delegate.getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "delegate.acceptedIssuers");
        return acceptedIssuers;
    }

    public Void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        throw new CertificateException("Unsupported operation");
    }

    public Void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "chain");
        Intrinsics.checkNotNullParameter(str, "authType");
        throw new CertificateException("Unsupported operation");
    }
}
