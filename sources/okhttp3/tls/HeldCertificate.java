package okhttp3.tls;

import java.math.BigInteger;
import java.net.InetAddress;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import okhttp3.internal.Util;
import okhttp3.tls.internal.der.AlgorithmIdentifier;
import okhttp3.tls.internal.der.AttributeTypeAndValue;
import okhttp3.tls.internal.der.BasicConstraints;
import okhttp3.tls.internal.der.BasicDerAdapter;
import okhttp3.tls.internal.der.BitString;
import okhttp3.tls.internal.der.Certificate;
import okhttp3.tls.internal.der.CertificateAdapters;
import okhttp3.tls.internal.der.Extension;
import okhttp3.tls.internal.der.ObjectIdentifiers;
import okhttp3.tls.internal.der.PrivateKeyInfo;
import okhttp3.tls.internal.der.SubjectPublicKeyInfo;
import okhttp3.tls.internal.der.TbsCertificate;
import okhttp3.tls.internal.der.Validity;
import okio.ByteString;

/* compiled from: HeldCertificate.kt */
public final class HeldCertificate {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static final Regex PEM_REGEX = new Regex("-----BEGIN ([!-,.-~ ]*)-----([^-]*)-----END \\1-----");
    private final X509Certificate certificate;
    private final KeyPair keyPair;

    public static final HeldCertificate decode(String str) {
        return Companion.decode(str);
    }

    public HeldCertificate(KeyPair keyPair2, X509Certificate x509Certificate) {
        Intrinsics.checkNotNullParameter(keyPair2, "keyPair");
        Intrinsics.checkNotNullParameter(x509Certificate, "certificate");
        this.keyPair = keyPair2;
        this.certificate = x509Certificate;
    }

    public final KeyPair keyPair() {
        return this.keyPair;
    }

    public final X509Certificate certificate() {
        return this.certificate;
    }

    /* renamed from: -deprecated_certificate  reason: not valid java name */
    public final X509Certificate m661deprecated_certificate() {
        return this.certificate;
    }

    /* renamed from: -deprecated_keyPair  reason: not valid java name */
    public final KeyPair m662deprecated_keyPair() {
        return this.keyPair;
    }

    public final String certificatePem() {
        return Certificates.certificatePem(this.certificate);
    }

    public final String privateKeyPkcs8Pem() {
        StringBuilder sb = new StringBuilder();
        sb.append("-----BEGIN PRIVATE KEY-----\n");
        ByteString.Companion companion = ByteString.Companion;
        byte[] encoded = keyPair().getPrivate().getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "keyPair.private.encoded");
        Certificates.encodeBase64Lines(sb, ByteString.Companion.of$default(companion, encoded, 0, 0, 3, (Object) null));
        sb.append("-----END PRIVATE KEY-----\n");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final String privateKeyPkcs1Pem() {
        if (this.keyPair.getPrivate() instanceof RSAPrivateKey) {
            StringBuilder sb = new StringBuilder();
            sb.append("-----BEGIN RSA PRIVATE KEY-----\n");
            Certificates.encodeBase64Lines(sb, pkcs1Bytes());
            sb.append("-----END RSA PRIVATE KEY-----\n");
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        throw new IllegalStateException("PKCS1 only supports RSA keys".toString());
    }

    private final ByteString pkcs1Bytes() {
        BasicDerAdapter<PrivateKeyInfo> privateKeyInfo$okhttp_tls = CertificateAdapters.INSTANCE.getPrivateKeyInfo$okhttp_tls();
        ByteString.Companion companion = ByteString.Companion;
        byte[] encoded = this.keyPair.getPrivate().getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "keyPair.private.encoded");
        return privateKeyInfo$okhttp_tls.fromDer(ByteString.Companion.of$default(companion, encoded, 0, 0, 3, (Object) null)).getPrivateKey();
    }

    /* compiled from: HeldCertificate.kt */
    public static final class Builder {
        public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
        private static final long DEFAULT_DURATION_MILLIS = 86400000;
        private final List<String> altNames = new ArrayList();
        private String commonName;
        private String keyAlgorithm;
        private KeyPair keyPair;
        private int keySize;
        private int maxIntermediateCas = -1;
        private long notAfter = -1;
        private long notBefore = -1;
        private String organizationalUnit;
        private BigInteger serialNumber;
        private HeldCertificate signedBy;

        /* compiled from: HeldCertificate.kt */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public Builder() {
            ecdsa256();
        }

        public final Builder validityInterval(long j, long j2) {
            boolean z = false;
            if (j <= j2) {
                if ((j == -1) == (j2 == -1)) {
                    z = true;
                }
            }
            if (z) {
                this.notBefore = j;
                this.notAfter = j2;
                return this;
            }
            throw new IllegalArgumentException(("invalid interval: " + j + ".." + j2).toString());
        }

        public final Builder duration(long j, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "unit");
            long currentTimeMillis = System.currentTimeMillis();
            validityInterval(currentTimeMillis, timeUnit.toMillis(j) + currentTimeMillis);
            return this;
        }

        public final Builder addSubjectAlternativeName(String str) {
            Intrinsics.checkNotNullParameter(str, "altName");
            this.altNames.add(str);
            return this;
        }

        public final Builder commonName(String str) {
            Intrinsics.checkNotNullParameter(str, "cn");
            this.commonName = str;
            return this;
        }

        public final Builder organizationalUnit(String str) {
            Intrinsics.checkNotNullParameter(str, "ou");
            this.organizationalUnit = str;
            return this;
        }

        public final Builder serialNumber(BigInteger bigInteger) {
            Intrinsics.checkNotNullParameter(bigInteger, "serialNumber");
            this.serialNumber = bigInteger;
            return this;
        }

        public final Builder serialNumber(long j) {
            BigInteger valueOf = BigInteger.valueOf(j);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(serialNumber)");
            serialNumber(valueOf);
            return this;
        }

        public final Builder keyPair(KeyPair keyPair2) {
            Intrinsics.checkNotNullParameter(keyPair2, "keyPair");
            this.keyPair = keyPair2;
            return this;
        }

        public final Builder keyPair(PublicKey publicKey, PrivateKey privateKey) {
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            Intrinsics.checkNotNullParameter(privateKey, "privateKey");
            keyPair(new KeyPair(publicKey, privateKey));
            return this;
        }

        public final Builder signedBy(HeldCertificate heldCertificate) {
            this.signedBy = heldCertificate;
            return this;
        }

        public final Builder certificateAuthority(int i) {
            if (i >= 0) {
                this.maxIntermediateCas = i;
                return this;
            }
            throw new IllegalArgumentException(Intrinsics.stringPlus("maxIntermediateCas < 0: ", Integer.valueOf(i)).toString());
        }

        public final Builder ecdsa256() {
            this.keyAlgorithm = "EC";
            this.keySize = 256;
            return this;
        }

        public final Builder rsa2048() {
            this.keyAlgorithm = "RSA";
            this.keySize = 2048;
            return this;
        }

        public final HeldCertificate build() {
            List<List<AttributeTypeAndValue>> list;
            KeyPair keyPair2;
            KeyPair keyPair3 = this.keyPair;
            if (keyPair3 == null) {
                keyPair3 = generateKeyPair();
            }
            CertificateAdapters certificateAdapters = CertificateAdapters.INSTANCE;
            BasicDerAdapter<SubjectPublicKeyInfo> subjectPublicKeyInfo$okhttp_tls = certificateAdapters.getSubjectPublicKeyInfo$okhttp_tls();
            ByteString.Companion companion = ByteString.Companion;
            byte[] encoded = keyPair3.getPublic().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "subjectKeyPair.public.encoded");
            SubjectPublicKeyInfo fromDer = subjectPublicKeyInfo$okhttp_tls.fromDer(ByteString.Companion.of$default(companion, encoded, 0, 0, 3, (Object) null));
            List<List<AttributeTypeAndValue>> subject = subject();
            HeldCertificate heldCertificate = this.signedBy;
            if (heldCertificate != null) {
                Intrinsics.checkNotNull(heldCertificate);
                keyPair2 = heldCertificate.keyPair();
                BasicDerAdapter<List<List<AttributeTypeAndValue>>> rdnSequence$okhttp_tls = certificateAdapters.getRdnSequence$okhttp_tls();
                HeldCertificate heldCertificate2 = this.signedBy;
                Intrinsics.checkNotNull(heldCertificate2);
                byte[] encoded2 = heldCertificate2.certificate().getSubjectX500Principal().getEncoded();
                Intrinsics.checkNotNullExpressionValue(encoded2, "signedBy!!.certificate.s…jectX500Principal.encoded");
                list = rdnSequence$okhttp_tls.fromDer(ByteString.Companion.of$default(companion, encoded2, 0, 0, 3, (Object) null));
            } else {
                keyPair2 = keyPair3;
                list = subject;
            }
            AlgorithmIdentifier signatureAlgorithm = signatureAlgorithm(keyPair2);
            BigInteger bigInteger = this.serialNumber;
            if (bigInteger == null) {
                bigInteger = BigInteger.ONE;
            }
            BigInteger bigInteger2 = bigInteger;
            Intrinsics.checkNotNullExpressionValue(bigInteger2, "serialNumber ?: BigInteger.ONE");
            TbsCertificate tbsCertificate = new TbsCertificate(2, bigInteger2, signatureAlgorithm, list, validity(), subject, fromDer, (BitString) null, (BitString) null, extensions());
            Signature instance = Signature.getInstance(tbsCertificate.getSignatureAlgorithmName());
            instance.initSign(keyPair2.getPrivate());
            instance.update(certificateAdapters.getTbsCertificate$okhttp_tls().toDer(tbsCertificate).toByteArray());
            byte[] sign = instance.sign();
            Intrinsics.checkNotNullExpressionValue(sign, "sign()");
            return new HeldCertificate(keyPair3, new Certificate(tbsCertificate, signatureAlgorithm, new BitString(ByteString.Companion.of$default(companion, sign, 0, 0, 3, (Object) null), 0)).toX509Certificate());
        }

        private final List<List<AttributeTypeAndValue>> subject() {
            ArrayList arrayList = new ArrayList();
            String str = this.organizationalUnit;
            if (str != null) {
                arrayList.add(CollectionsKt__CollectionsJVMKt.listOf(new AttributeTypeAndValue(ObjectIdentifiers.organizationalUnitName, str)));
            }
            String str2 = this.commonName;
            if (str2 == null) {
                str2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str2, "randomUUID().toString()");
            }
            arrayList.add(CollectionsKt__CollectionsJVMKt.listOf(new AttributeTypeAndValue(ObjectIdentifiers.commonName, str2)));
            return arrayList;
        }

        private final Validity validity() {
            long j = this.notBefore;
            if (j == -1) {
                j = System.currentTimeMillis();
            }
            long j2 = this.notAfter;
            if (j2 == -1) {
                j2 = j + DEFAULT_DURATION_MILLIS;
            }
            return new Validity(j, j2);
        }

        private final List<Extension> extensions() {
            Pair pair;
            ArrayList arrayList = new ArrayList();
            int i = this.maxIntermediateCas;
            if (i != -1) {
                arrayList.add(new Extension(ObjectIdentifiers.basicConstraints, true, new BasicConstraints(true, Long.valueOf((long) i))));
            }
            if (!this.altNames.isEmpty()) {
                List<String> list = this.altNames;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    if (Util.canParseAsIpAddress(str)) {
                        BasicDerAdapter<ByteString> generalNameIpAddress$okhttp_tls = CertificateAdapters.INSTANCE.getGeneralNameIpAddress$okhttp_tls();
                        ByteString.Companion companion = ByteString.Companion;
                        byte[] address = InetAddress.getByName(str).getAddress();
                        Intrinsics.checkNotNullExpressionValue(address, "getByName(it).address");
                        pair = TuplesKt.to(generalNameIpAddress$okhttp_tls, ByteString.Companion.of$default(companion, address, 0, 0, 3, (Object) null));
                    } else {
                        pair = TuplesKt.to(CertificateAdapters.INSTANCE.getGeneralNameDnsName$okhttp_tls(), str);
                    }
                    arrayList2.add(pair);
                }
                arrayList.add(new Extension(ObjectIdentifiers.subjectAlternativeName, true, arrayList2));
            }
            return arrayList;
        }

        private final AlgorithmIdentifier signatureAlgorithm(KeyPair keyPair2) {
            if (keyPair2.getPrivate() instanceof RSAPrivateKey) {
                return new AlgorithmIdentifier(ObjectIdentifiers.sha256WithRSAEncryption, (Object) null);
            }
            return new AlgorithmIdentifier(ObjectIdentifiers.sha256withEcdsa, ByteString.EMPTY);
        }

        private final KeyPair generateKeyPair() {
            KeyPairGenerator instance = KeyPairGenerator.getInstance(this.keyAlgorithm);
            instance.initialize(this.keySize, new SecureRandom());
            KeyPair generateKeyPair = instance.generateKeyPair();
            Intrinsics.checkNotNullExpressionValue(generateKeyPair, "getInstance(keyAlgorithm…generateKeyPair()\n      }");
            return generateKeyPair;
        }
    }

    /* compiled from: HeldCertificate.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HeldCertificate decode(String str) {
            Intrinsics.checkNotNullParameter(str, "certificateAndPrivateKeyPem");
            boolean z = false;
            String str2 = null;
            Iterator it = Regex.findAll$default(HeldCertificate.PEM_REGEX, str, 0, 2, (Object) null).iterator();
            String str3 = null;
            while (true) {
                boolean z2 = true;
                if (it.hasNext()) {
                    MatchResult matchResult = (MatchResult) it.next();
                    MatchGroup matchGroup = matchResult.getGroups().get(1);
                    Intrinsics.checkNotNull(matchGroup);
                    String value = matchGroup.getValue();
                    if (Intrinsics.areEqual(value, "CERTIFICATE")) {
                        if (str2 != null) {
                            z2 = false;
                        }
                        if (z2) {
                            MatchGroup matchGroup2 = matchResult.getGroups().get(0);
                            Intrinsics.checkNotNull(matchGroup2);
                            str2 = matchGroup2.getValue();
                        } else {
                            throw new IllegalArgumentException("string includes multiple certificates".toString());
                        }
                    } else if (Intrinsics.areEqual(value, "PRIVATE KEY")) {
                        if (str3 != null) {
                            z2 = false;
                        }
                        if (z2) {
                            MatchGroup matchGroup3 = matchResult.getGroups().get(2);
                            Intrinsics.checkNotNull(matchGroup3);
                            str3 = matchGroup3.getValue();
                        } else {
                            throw new IllegalArgumentException("string includes multiple private keys".toString());
                        }
                    } else {
                        throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected type: ", value));
                    }
                } else {
                    if (str2 != null) {
                        if (str3 != null) {
                            z = true;
                        }
                        if (z) {
                            return decode(str2, str3);
                        }
                        throw new IllegalArgumentException("string does not include a private key".toString());
                    }
                    throw new IllegalArgumentException("string does not include a certificate".toString());
                }
            }
        }

        private final HeldCertificate decode(String str, String str2) {
            String str3;
            X509Certificate decodeCertificatePem = Certificates.decodeCertificatePem(str);
            ByteString decodeBase64 = ByteString.Companion.decodeBase64(str2);
            if (decodeBase64 != null) {
                PublicKey publicKey = decodeCertificatePem.getPublicKey();
                if (publicKey instanceof ECPublicKey) {
                    str3 = "EC";
                } else if (publicKey instanceof RSAPublicKey) {
                    str3 = "RSA";
                } else {
                    throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected key type: ", decodeCertificatePem.getPublicKey()));
                }
                return new HeldCertificate(new KeyPair(decodeCertificatePem.getPublicKey(), decodePkcs8(decodeBase64, str3)), decodeCertificatePem);
            }
            throw new IllegalArgumentException("failed to decode private key");
        }

        private final PrivateKey decodePkcs8(ByteString byteString, String str) {
            try {
                PrivateKey generatePrivate = KeyFactory.getInstance(str).generatePrivate(new PKCS8EncodedKeySpec(byteString.toByteArray()));
                Intrinsics.checkNotNullExpressionValue(generatePrivate, "keyFactory.generatePriva…Spec(data.toByteArray()))");
                return generatePrivate;
            } catch (GeneralSecurityException e) {
                throw new IllegalArgumentException("failed to decode private key", e);
            }
        }
    }
}
