package okhttp3.tls.internal;

import java.io.InputStream;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.platform.Platform;
import okhttp3.tls.HandshakeCertificates;
import okhttp3.tls.HeldCertificate;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* compiled from: TlsUtil.kt */
public final class TlsUtil {
    public static final TlsUtil INSTANCE = new TlsUtil();
    private static final Lazy localhost$delegate = LazyKt__LazyJVMKt.lazy(TlsUtil$localhost$2.INSTANCE);
    private static final char[] password;

    private TlsUtil() {
    }

    static {
        char[] charArray = "password".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
        password = charArray;
    }

    public final char[] getPassword() {
        return password;
    }

    private final HandshakeCertificates getLocalhost() {
        return (HandshakeCertificates) localhost$delegate.getValue();
    }

    public static final HandshakeCertificates localhost() {
        return INSTANCE.getLocalhost();
    }

    @IgnoreJRERequirement
    public static final X509TrustManager newTrustManager(String str, List<? extends X509Certificate> list, List<String> list2) {
        X509TrustManager x509TrustManager;
        Intrinsics.checkNotNullParameter(list, "trustedCertificates");
        Intrinsics.checkNotNullParameter(list2, "insecureHosts");
        KeyStore newEmptyKeyStore = INSTANCE.newEmptyKeyStore(str);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            newEmptyKeyStore.setCertificateEntry(Intrinsics.stringPlus("cert_", Integer.valueOf(i)), (Certificate) list.get(i));
        }
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        instance.init(newEmptyKeyStore);
        TrustManager[] trustManagers = instance.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                if (list2.isEmpty()) {
                    return x509TrustManager2;
                }
                if (Platform.Companion.isAndroid()) {
                    x509TrustManager = new InsecureAndroidTrustManager(x509TrustManager2, list2);
                } else {
                    x509TrustManager = new InsecureExtendedTrustManager((X509ExtendedTrustManager) x509TrustManager2, list2);
                }
                return x509TrustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        String arrays = Arrays.toString(trustManagers);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        throw new IllegalStateException(Intrinsics.stringPlus("Unexpected trust managers: ", arrays).toString());
    }

    public static final X509KeyManager newKeyManager(String str, HeldCertificate heldCertificate, X509Certificate... x509CertificateArr) {
        Intrinsics.checkNotNullParameter(x509CertificateArr, "intermediates");
        KeyStore newEmptyKeyStore = INSTANCE.newEmptyKeyStore(str);
        boolean z = true;
        if (heldCertificate != null) {
            Certificate[] certificateArr = new Certificate[(x509CertificateArr.length + 1)];
            certificateArr[0] = heldCertificate.certificate();
            Object[] unused = ArraysKt___ArraysJvmKt.copyInto$default((Object[]) x509CertificateArr, (Object[]) certificateArr, 1, 0, 0, 12, (Object) null);
            newEmptyKeyStore.setKeyEntry("private", heldCertificate.keyPair().getPrivate(), password, certificateArr);
        }
        KeyManagerFactory instance = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        instance.init(newEmptyKeyStore, password);
        KeyManager[] keyManagers = instance.getKeyManagers();
        Intrinsics.checkNotNull(keyManagers);
        if (keyManagers.length != 1 || !(keyManagers[0] instanceof X509KeyManager)) {
            z = false;
        }
        if (z) {
            KeyManager keyManager = keyManagers[0];
            if (keyManager != null) {
                return (X509KeyManager) keyManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509KeyManager");
        }
        String arrays = Arrays.toString(keyManagers);
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(this)");
        throw new IllegalStateException(Intrinsics.stringPlus("Unexpected key managers:", arrays).toString());
    }

    private final KeyStore newEmptyKeyStore(String str) {
        if (str == null) {
            str = KeyStore.getDefaultType();
        }
        KeyStore instance = KeyStore.getInstance(str);
        instance.load((InputStream) null, INSTANCE.getPassword());
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(keyStoreType…utStream, password)\n    }");
        return instance;
    }
}
