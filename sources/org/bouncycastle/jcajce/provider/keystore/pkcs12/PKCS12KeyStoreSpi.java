package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.GOST28147Parameters;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.ntt.NTTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PBES2Parameters;
import org.bouncycastle.asn1.pkcs.PBKDF2Params;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectKeyIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.util.DigestFactory;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.PKCS12StoreParameter;
import org.bouncycastle.jcajce.spec.GOST28147ParameterSpec;
import org.bouncycastle.jcajce.spec.PBKDF2KeySpec;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.jce.interfaces.BCKeyStore;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.JDKPKCS12StoreParameter;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;

public class PKCS12KeyStoreSpi extends KeyStoreSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers, BCKeyStore {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 51200;
    static final int NULL = 0;
    static final String PKCS12_MAX_IT_COUNT_PROPERTY = "org.bouncycastle.pkcs12.max_it_count";
    private static final int SALT_SIZE = 20;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final DefaultSecretKeyProvider keySizeProvider = new DefaultSecretKeyProvider();
    private static Provider provider = null;
    private ASN1ObjectIdentifier certAlgorithm;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs = new IgnoresCaseHashtable();
    private Hashtable chainCerts = new Hashtable();
    private final JcaJceHelper helper = new BCJcaJceHelper();
    private int itCount = 102400;
    private ASN1ObjectIdentifier keyAlgorithm;
    private Hashtable keyCerts = new Hashtable();
    private IgnoresCaseHashtable keys = new IgnoresCaseHashtable();
    private Hashtable localIds = new Hashtable();
    private AlgorithmIdentifier macAlgorithm = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
    protected SecureRandom random = CryptoServicesRegistrar.getSecureRandom();
    private int saltLength = 20;

    public static class BCPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public BCPKCS12KeyStore() {
            super(PKCS12KeyStoreSpi.getBouncyCastleProvider(), PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    public static class BCPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public BCPKCS12KeyStore3DES() {
            /*
                r2 = this;
                java.security.Provider r0 = org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.getBouncyCastleProvider()
                org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC
                r2.<init>(r0, r1, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.BCPKCS12KeyStore3DES.<init>():void");
        }
    }

    private class CertId {
        byte[] id;

        CertId(PublicKey publicKey) {
            this.id = PKCS12KeyStoreSpi.this.createSubjectKeyId(publicKey).getKeyIdentifier();
        }

        CertId(byte[] bArr) {
            this.id = bArr;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CertId)) {
                return false;
            }
            return Arrays.areEqual(this.id, ((CertId) obj).id);
        }

        public int hashCode() {
            return Arrays.hashCode(this.id);
        }
    }

    public static class DefPKCS12KeyStore extends PKCS12KeyStoreSpi {
        public DefPKCS12KeyStore() {
            super((Provider) null, PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC);
        }
    }

    public static class DefPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public DefPKCS12KeyStore3DES() {
            /*
                r2 = this;
                r0 = 0
                org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC
                r2.<init>(r0, r1, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.DefPKCS12KeyStore3DES.<init>():void");
        }
    }

    private static class DefaultSecretKeyProvider {
        private final Map KEY_SIZES;

        DefaultSecretKeyProvider() {
            HashMap hashMap = new HashMap();
            hashMap.put(new ASN1ObjectIdentifier("1.2.840.113533.7.66.10"), Integers.valueOf(128));
            hashMap.put(PKCSObjectIdentifiers.des_EDE3_CBC, Integers.valueOf(192));
            hashMap.put(NISTObjectIdentifiers.id_aes128_CBC, Integers.valueOf(128));
            hashMap.put(NISTObjectIdentifiers.id_aes192_CBC, Integers.valueOf(192));
            hashMap.put(NISTObjectIdentifiers.id_aes256_CBC, Integers.valueOf(256));
            hashMap.put(NTTObjectIdentifiers.id_camellia128_cbc, Integers.valueOf(128));
            hashMap.put(NTTObjectIdentifiers.id_camellia192_cbc, Integers.valueOf(192));
            hashMap.put(NTTObjectIdentifiers.id_camellia256_cbc, Integers.valueOf(256));
            hashMap.put(CryptoProObjectIdentifiers.gostR28147_gcfb, Integers.valueOf(256));
            this.KEY_SIZES = Collections.unmodifiableMap(hashMap);
        }

        public int getKeySize(AlgorithmIdentifier algorithmIdentifier) {
            Integer num = (Integer) this.KEY_SIZES.get(algorithmIdentifier.getAlgorithm());
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    private static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        private IgnoresCaseHashtable() {
            this.orig = new Hashtable();
            this.keys = new Hashtable();
        }

        public Enumeration elements() {
            return this.orig.elements();
        }

        public Object get(String str) {
            String str2 = (String) this.keys.get(str == null ? null : Strings.toLowerCase(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.get(str2);
        }

        public Enumeration keys() {
            return this.orig.keys();
        }

        public void put(String str, Object obj) {
            String lowerCase = str == null ? null : Strings.toLowerCase(str);
            String str2 = (String) this.keys.get(lowerCase);
            if (str2 != null) {
                this.orig.remove(str2);
            }
            this.keys.put(lowerCase, str);
            this.orig.put(str, obj);
        }

        public Object remove(String str) {
            String str2 = (String) this.keys.remove(str == null ? null : Strings.toLowerCase(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.remove(str2);
        }
    }

    public PKCS12KeyStoreSpi(Provider provider2, ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1ObjectIdentifier aSN1ObjectIdentifier2) {
        CertificateFactory instance;
        this.keyAlgorithm = aSN1ObjectIdentifier;
        this.certAlgorithm = aSN1ObjectIdentifier2;
        if (provider2 != null) {
            try {
                instance = CertificateFactory.getInstance("X.509", provider2);
            } catch (Exception e) {
                throw new IllegalArgumentException("can't create cert factory - " + e.toString());
            }
        } else {
            instance = CertificateFactory.getInstance("X.509");
        }
        this.certFact = instance;
    }

    private byte[] calculatePbeMac(ASN1ObjectIdentifier aSN1ObjectIdentifier, byte[] bArr, int i, char[] cArr, boolean z, byte[] bArr2) {
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i);
        Mac createMac = this.helper.createMac(aSN1ObjectIdentifier.getId());
        createMac.init(new PKCS12Key(cArr, z), pBEParameterSpec);
        createMac.update(bArr2);
        return createMac.doFinal();
    }

    private Cipher createCipher(int i, char[] cArr, AlgorithmIdentifier algorithmIdentifier) {
        SecretKey secretKey;
        AlgorithmParameterSpec algorithmParameterSpec;
        PBES2Parameters instance = PBES2Parameters.getInstance(algorithmIdentifier.getParameters());
        PBKDF2Params instance2 = PBKDF2Params.getInstance(instance.getKeyDerivationFunc().getParameters());
        AlgorithmIdentifier instance3 = AlgorithmIdentifier.getInstance(instance.getEncryptionScheme());
        SecretKeyFactory createSecretKeyFactory = this.helper.createSecretKeyFactory(instance.getKeyDerivationFunc().getAlgorithm().getId());
        if (instance2.isDefaultPrf()) {
            secretKey = createSecretKeyFactory.generateSecret(new PBEKeySpec(cArr, instance2.getSalt(), validateIterationCount(instance2.getIterationCount()), keySizeProvider.getKeySize(instance3)));
        } else {
            secretKey = createSecretKeyFactory.generateSecret(new PBKDF2KeySpec(cArr, instance2.getSalt(), validateIterationCount(instance2.getIterationCount()), keySizeProvider.getKeySize(instance3), instance2.getPrf()));
        }
        Cipher instance4 = Cipher.getInstance(instance.getEncryptionScheme().getAlgorithm().getId());
        ASN1Encodable parameters = instance.getEncryptionScheme().getParameters();
        if (parameters instanceof ASN1OctetString) {
            algorithmParameterSpec = new IvParameterSpec(ASN1OctetString.getInstance(parameters).getOctets());
        } else {
            GOST28147Parameters instance5 = GOST28147Parameters.getInstance(parameters);
            algorithmParameterSpec = new GOST28147ParameterSpec(instance5.getEncryptionParamSet(), instance5.getIV());
        }
        instance4.init(i, secretKey, algorithmParameterSpec);
        return instance4;
    }

    /* access modifiers changed from: private */
    public SubjectKeyIdentifier createSubjectKeyId(PublicKey publicKey) {
        try {
            return new SubjectKeyIdentifier(getDigest(SubjectPublicKeyInfo.getInstance(publicKey.getEncoded())));
        } catch (Exception unused) {
            throw new RuntimeException("error creating key");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x01aa A[Catch:{ CertificateEncodingException -> 0x024c }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x01c0 A[Catch:{ CertificateEncodingException -> 0x024c }, LOOP:3: B:40:0x01ba->B:42:0x01c0, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void doStore(java.io.OutputStream r19, char[] r20, boolean r21) {
        /*
            r18 = this;
            r8 = r18
            r0 = r19
            r7 = r20
            if (r7 == 0) goto L_0x04dc
            org.bouncycastle.asn1.ASN1EncodableVector r1 = new org.bouncycastle.asn1.ASN1EncodableVector
            r1.<init>()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r2 = r8.keys
            java.util.Enumeration r2 = r2.keys()
        L_0x0013:
            boolean r3 = r2.hasMoreElements()
            r4 = 51200(0xc800, float:7.1746E-41)
            r5 = 20
            if (r3 == 0) goto L_0x011c
            byte[] r3 = new byte[r5]
            java.security.SecureRandom r5 = r8.random
            r5.nextBytes(r3)
            java.lang.Object r5 = r2.nextElement()
            java.lang.String r5 = (java.lang.String) r5
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r6 = r8.keys
            java.lang.Object r6 = r6.get(r5)
            java.security.PrivateKey r6 = (java.security.PrivateKey) r6
            org.bouncycastle.asn1.pkcs.PKCS12PBEParams r11 = new org.bouncycastle.asn1.pkcs.PKCS12PBEParams
            r11.<init>(r3, r4)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r8.keyAlgorithm
            java.lang.String r3 = r3.getId()
            byte[] r3 = r8.wrapKey(r3, r6, r11, r7)
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier
            org.bouncycastle.asn1.ASN1ObjectIdentifier r12 = r8.keyAlgorithm
            org.bouncycastle.asn1.ASN1Primitive r11 = r11.toASN1Primitive()
            r4.<init>(r12, r11)
            org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo r11 = new org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo
            r11.<init>(r4, r3)
            org.bouncycastle.asn1.ASN1EncodableVector r3 = new org.bouncycastle.asn1.ASN1EncodableVector
            r3.<init>()
            boolean r4 = r6 instanceof org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
            if (r4 == 0) goto L_0x00bf
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r6 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r6
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName
            org.bouncycastle.asn1.ASN1Encodable r12 = r6.getBagAttribute(r4)
            org.bouncycastle.asn1.DERBMPString r12 = (org.bouncycastle.asn1.DERBMPString) r12
            if (r12 == 0) goto L_0x0071
            java.lang.String r12 = r12.getString()
            boolean r12 = r12.equals(r5)
            if (r12 != 0) goto L_0x0079
        L_0x0071:
            org.bouncycastle.asn1.DERBMPString r12 = new org.bouncycastle.asn1.DERBMPString
            r12.<init>((java.lang.String) r5)
            r6.setBagAttribute(r4, r12)
        L_0x0079:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId
            org.bouncycastle.asn1.ASN1Encodable r12 = r6.getBagAttribute(r4)
            if (r12 != 0) goto L_0x0090
            java.security.cert.Certificate r12 = r8.engineGetCertificate(r5)
            java.security.PublicKey r12 = r12.getPublicKey()
            org.bouncycastle.asn1.x509.SubjectKeyIdentifier r12 = r8.createSubjectKeyId(r12)
            r6.setBagAttribute(r4, r12)
        L_0x0090:
            java.util.Enumeration r4 = r6.getBagAttributeKeys()
            r10 = 0
        L_0x0095:
            boolean r12 = r4.hasMoreElements()
            if (r12 == 0) goto L_0x00c0
            java.lang.Object r10 = r4.nextElement()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r10 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r10
            org.bouncycastle.asn1.ASN1EncodableVector r12 = new org.bouncycastle.asn1.ASN1EncodableVector
            r12.<init>()
            r12.add(r10)
            org.bouncycastle.asn1.DERSet r13 = new org.bouncycastle.asn1.DERSet
            org.bouncycastle.asn1.ASN1Encodable r10 = r6.getBagAttribute(r10)
            r13.<init>((org.bouncycastle.asn1.ASN1Encodable) r10)
            r12.add(r13)
            org.bouncycastle.asn1.DERSequence r10 = new org.bouncycastle.asn1.DERSequence
            r10.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r12)
            r3.add(r10)
            r10 = 1
            goto L_0x0095
        L_0x00bf:
            r10 = 0
        L_0x00c0:
            if (r10 != 0) goto L_0x0107
            org.bouncycastle.asn1.ASN1EncodableVector r4 = new org.bouncycastle.asn1.ASN1EncodableVector
            r4.<init>()
            java.security.cert.Certificate r6 = r8.engineGetCertificate(r5)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r9 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId
            r4.add(r9)
            org.bouncycastle.asn1.DERSet r9 = new org.bouncycastle.asn1.DERSet
            java.security.PublicKey r6 = r6.getPublicKey()
            org.bouncycastle.asn1.x509.SubjectKeyIdentifier r6 = r8.createSubjectKeyId(r6)
            r9.<init>((org.bouncycastle.asn1.ASN1Encodable) r6)
            r4.add(r9)
            org.bouncycastle.asn1.DERSequence r6 = new org.bouncycastle.asn1.DERSequence
            r6.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r4)
            r3.add(r6)
            org.bouncycastle.asn1.ASN1EncodableVector r4 = new org.bouncycastle.asn1.ASN1EncodableVector
            r4.<init>()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r6 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName
            r4.add(r6)
            org.bouncycastle.asn1.DERSet r6 = new org.bouncycastle.asn1.DERSet
            org.bouncycastle.asn1.DERBMPString r9 = new org.bouncycastle.asn1.DERBMPString
            r9.<init>((java.lang.String) r5)
            r6.<init>((org.bouncycastle.asn1.ASN1Encodable) r9)
            r4.add(r6)
            org.bouncycastle.asn1.DERSequence r5 = new org.bouncycastle.asn1.DERSequence
            r5.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r4)
            r3.add(r5)
        L_0x0107:
            org.bouncycastle.asn1.pkcs.SafeBag r4 = new org.bouncycastle.asn1.pkcs.SafeBag
            org.bouncycastle.asn1.ASN1ObjectIdentifier r5 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs8ShroudedKeyBag
            org.bouncycastle.asn1.ASN1Primitive r6 = r11.toASN1Primitive()
            org.bouncycastle.asn1.DERSet r9 = new org.bouncycastle.asn1.DERSet
            r9.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r3)
            r4.<init>(r5, r6, r9)
            r1.add(r4)
            goto L_0x0013
        L_0x011c:
            org.bouncycastle.asn1.DERSequence r2 = new org.bouncycastle.asn1.DERSequence
            r2.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r1)
            java.lang.String r1 = "DER"
            byte[] r2 = r2.getEncoded(r1)
            org.bouncycastle.asn1.BEROctetString r11 = new org.bouncycastle.asn1.BEROctetString
            r11.<init>((byte[]) r2)
            byte[] r2 = new byte[r5]
            java.security.SecureRandom r3 = r8.random
            r3.nextBytes(r2)
            org.bouncycastle.asn1.ASN1EncodableVector r3 = new org.bouncycastle.asn1.ASN1EncodableVector
            r3.<init>()
            org.bouncycastle.asn1.pkcs.PKCS12PBEParams r5 = new org.bouncycastle.asn1.pkcs.PKCS12PBEParams
            r5.<init>(r2, r4)
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r12 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r8.certAlgorithm
            org.bouncycastle.asn1.ASN1Primitive r4 = r5.toASN1Primitive()
            r12.<init>(r2, r4)
            java.util.Hashtable r2 = new java.util.Hashtable
            r2.<init>()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r4 = r8.keys
            java.util.Enumeration r4 = r4.keys()
        L_0x0153:
            boolean r5 = r4.hasMoreElements()
            java.lang.String r6 = "Error encoding certificate: "
            if (r5 == 0) goto L_0x0266
            java.lang.Object r5 = r4.nextElement()     // Catch:{ CertificateEncodingException -> 0x024c }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ CertificateEncodingException -> 0x024c }
            java.security.cert.Certificate r13 = r8.engineGetCertificate(r5)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.pkcs.CertBag r14 = new org.bouncycastle.asn1.pkcs.CertBag     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r15 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.x509Certificate     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DEROctetString r9 = new org.bouncycastle.asn1.DEROctetString     // Catch:{ CertificateEncodingException -> 0x024c }
            byte[] r10 = r13.getEncoded()     // Catch:{ CertificateEncodingException -> 0x024c }
            r9.<init>((byte[]) r10)     // Catch:{ CertificateEncodingException -> 0x024c }
            r14.<init>(r15, r9)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1EncodableVector r9 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x024c }
            r9.<init>()     // Catch:{ CertificateEncodingException -> 0x024c }
            boolean r10 = r13 instanceof org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier     // Catch:{ CertificateEncodingException -> 0x024c }
            if (r10 == 0) goto L_0x01ea
            r10 = r13
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r10 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r10     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r15 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1Encodable r16 = r10.getBagAttribute(r15)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERBMPString r16 = (org.bouncycastle.asn1.DERBMPString) r16     // Catch:{ CertificateEncodingException -> 0x024c }
            if (r16 == 0) goto L_0x0198
            r17 = r4
            java.lang.String r4 = r16.getString()     // Catch:{ CertificateEncodingException -> 0x024c }
            boolean r4 = r4.equals(r5)     // Catch:{ CertificateEncodingException -> 0x024c }
            if (r4 != 0) goto L_0x01a2
            goto L_0x019a
        L_0x0198:
            r17 = r4
        L_0x019a:
            org.bouncycastle.asn1.DERBMPString r4 = new org.bouncycastle.asn1.DERBMPString     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.<init>((java.lang.String) r5)     // Catch:{ CertificateEncodingException -> 0x024c }
            r10.setBagAttribute(r15, r4)     // Catch:{ CertificateEncodingException -> 0x024c }
        L_0x01a2:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1Encodable r15 = r10.getBagAttribute(r4)     // Catch:{ CertificateEncodingException -> 0x024c }
            if (r15 != 0) goto L_0x01b5
            java.security.PublicKey r15 = r13.getPublicKey()     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.x509.SubjectKeyIdentifier r15 = r8.createSubjectKeyId(r15)     // Catch:{ CertificateEncodingException -> 0x024c }
            r10.setBagAttribute(r4, r15)     // Catch:{ CertificateEncodingException -> 0x024c }
        L_0x01b5:
            java.util.Enumeration r4 = r10.getBagAttributeKeys()     // Catch:{ CertificateEncodingException -> 0x024c }
            r15 = 0
        L_0x01ba:
            boolean r16 = r4.hasMoreElements()     // Catch:{ CertificateEncodingException -> 0x024c }
            if (r16 == 0) goto L_0x01ed
            java.lang.Object r15 = r4.nextElement()     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r15 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r15     // Catch:{ CertificateEncodingException -> 0x024c }
            r16 = r4
            org.bouncycastle.asn1.ASN1EncodableVector r4 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.<init>()     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.add(r15)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSet r7 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1Encodable r15 = r10.getBagAttribute(r15)     // Catch:{ CertificateEncodingException -> 0x024c }
            r7.<init>((org.bouncycastle.asn1.ASN1Encodable) r15)     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSequence r7 = new org.bouncycastle.asn1.DERSequence     // Catch:{ CertificateEncodingException -> 0x024c }
            r7.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r4)     // Catch:{ CertificateEncodingException -> 0x024c }
            r9.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            r7 = r20
            r4 = r16
            r15 = 1
            goto L_0x01ba
        L_0x01ea:
            r17 = r4
            r15 = 0
        L_0x01ed:
            if (r15 != 0) goto L_0x0230
            org.bouncycastle.asn1.ASN1EncodableVector r4 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.<init>()     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r7 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSet r7 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x024c }
            java.security.PublicKey r10 = r13.getPublicKey()     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.x509.SubjectKeyIdentifier r10 = r8.createSubjectKeyId(r10)     // Catch:{ CertificateEncodingException -> 0x024c }
            r7.<init>((org.bouncycastle.asn1.ASN1Encodable) r10)     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSequence r7 = new org.bouncycastle.asn1.DERSequence     // Catch:{ CertificateEncodingException -> 0x024c }
            r7.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r4)     // Catch:{ CertificateEncodingException -> 0x024c }
            r9.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1EncodableVector r4 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.<init>()     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r7 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSet r7 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERBMPString r10 = new org.bouncycastle.asn1.DERBMPString     // Catch:{ CertificateEncodingException -> 0x024c }
            r10.<init>((java.lang.String) r5)     // Catch:{ CertificateEncodingException -> 0x024c }
            r7.<init>((org.bouncycastle.asn1.ASN1Encodable) r10)     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.add(r7)     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSequence r5 = new org.bouncycastle.asn1.DERSequence     // Catch:{ CertificateEncodingException -> 0x024c }
            r5.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r4)     // Catch:{ CertificateEncodingException -> 0x024c }
            r9.add(r5)     // Catch:{ CertificateEncodingException -> 0x024c }
        L_0x0230:
            org.bouncycastle.asn1.pkcs.SafeBag r4 = new org.bouncycastle.asn1.pkcs.SafeBag     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r5 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.certBag     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.ASN1Primitive r7 = r14.toASN1Primitive()     // Catch:{ CertificateEncodingException -> 0x024c }
            org.bouncycastle.asn1.DERSet r10 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x024c }
            r10.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r9)     // Catch:{ CertificateEncodingException -> 0x024c }
            r4.<init>(r5, r7, r10)     // Catch:{ CertificateEncodingException -> 0x024c }
            r3.add(r4)     // Catch:{ CertificateEncodingException -> 0x024c }
            r2.put(r13, r13)     // Catch:{ CertificateEncodingException -> 0x024c }
            r7 = r20
            r4 = r17
            goto L_0x0153
        L_0x024c:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0266:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r4 = r8.certs
            java.util.Enumeration r4 = r4.keys()
        L_0x026c:
            boolean r5 = r4.hasMoreElements()
            if (r5 == 0) goto L_0x0362
            java.lang.Object r5 = r4.nextElement()     // Catch:{ CertificateEncodingException -> 0x0348 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r7 = r8.certs     // Catch:{ CertificateEncodingException -> 0x0348 }
            java.lang.Object r7 = r7.get(r5)     // Catch:{ CertificateEncodingException -> 0x0348 }
            java.security.cert.Certificate r7 = (java.security.cert.Certificate) r7     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r9 = r8.keys     // Catch:{ CertificateEncodingException -> 0x0348 }
            java.lang.Object r9 = r9.get(r5)     // Catch:{ CertificateEncodingException -> 0x0348 }
            if (r9 == 0) goto L_0x0289
            goto L_0x026c
        L_0x0289:
            org.bouncycastle.asn1.pkcs.CertBag r9 = new org.bouncycastle.asn1.pkcs.CertBag     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r10 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.x509Certificate     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DEROctetString r13 = new org.bouncycastle.asn1.DEROctetString     // Catch:{ CertificateEncodingException -> 0x0348 }
            byte[] r14 = r7.getEncoded()     // Catch:{ CertificateEncodingException -> 0x0348 }
            r13.<init>((byte[]) r14)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r9.<init>(r10, r13)     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1EncodableVector r10 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x0348 }
            r10.<init>()     // Catch:{ CertificateEncodingException -> 0x0348 }
            boolean r13 = r7 instanceof org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier     // Catch:{ CertificateEncodingException -> 0x0348 }
            if (r13 == 0) goto L_0x030a
            r13 = r7
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r13 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r13     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r14 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1Encodable r15 = r13.getBagAttribute(r14)     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERBMPString r15 = (org.bouncycastle.asn1.DERBMPString) r15     // Catch:{ CertificateEncodingException -> 0x0348 }
            if (r15 == 0) goto L_0x02b9
            java.lang.String r15 = r15.getString()     // Catch:{ CertificateEncodingException -> 0x0348 }
            boolean r15 = r15.equals(r5)     // Catch:{ CertificateEncodingException -> 0x0348 }
            if (r15 != 0) goto L_0x02c1
        L_0x02b9:
            org.bouncycastle.asn1.DERBMPString r15 = new org.bouncycastle.asn1.DERBMPString     // Catch:{ CertificateEncodingException -> 0x0348 }
            r15.<init>((java.lang.String) r5)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r13.setBagAttribute(r14, r15)     // Catch:{ CertificateEncodingException -> 0x0348 }
        L_0x02c1:
            java.util.Enumeration r14 = r13.getBagAttributeKeys()     // Catch:{ CertificateEncodingException -> 0x0348 }
            r15 = 0
        L_0x02c6:
            boolean r16 = r14.hasMoreElements()     // Catch:{ CertificateEncodingException -> 0x0348 }
            if (r16 == 0) goto L_0x0307
            java.lang.Object r16 = r14.nextElement()     // Catch:{ CertificateEncodingException -> 0x0348 }
            r17 = r4
            r4 = r16
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r4     // Catch:{ CertificateEncodingException -> 0x0348 }
            r16 = r14
            org.bouncycastle.asn1.ASN1ObjectIdentifier r14 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId     // Catch:{ CertificateEncodingException -> 0x0348 }
            boolean r14 = r4.equals(r14)     // Catch:{ CertificateEncodingException -> 0x0348 }
            if (r14 == 0) goto L_0x02e5
            r14 = r16
            r4 = r17
            goto L_0x02c6
        L_0x02e5:
            org.bouncycastle.asn1.ASN1EncodableVector r14 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x0348 }
            r14.<init>()     // Catch:{ CertificateEncodingException -> 0x0348 }
            r14.add(r4)     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERSet r15 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1Encodable r4 = r13.getBagAttribute(r4)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r15.<init>((org.bouncycastle.asn1.ASN1Encodable) r4)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r14.add(r15)     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERSequence r4 = new org.bouncycastle.asn1.DERSequence     // Catch:{ CertificateEncodingException -> 0x0348 }
            r4.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r14)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r10.add(r4)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r14 = r16
            r4 = r17
            r15 = 1
            goto L_0x02c6
        L_0x0307:
            r17 = r4
            goto L_0x030d
        L_0x030a:
            r17 = r4
            r15 = 0
        L_0x030d:
            if (r15 != 0) goto L_0x032e
            org.bouncycastle.asn1.ASN1EncodableVector r4 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x0348 }
            r4.<init>()     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r13 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName     // Catch:{ CertificateEncodingException -> 0x0348 }
            r4.add(r13)     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERSet r13 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERBMPString r14 = new org.bouncycastle.asn1.DERBMPString     // Catch:{ CertificateEncodingException -> 0x0348 }
            r14.<init>((java.lang.String) r5)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r13.<init>((org.bouncycastle.asn1.ASN1Encodable) r14)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r4.add(r13)     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERSequence r5 = new org.bouncycastle.asn1.DERSequence     // Catch:{ CertificateEncodingException -> 0x0348 }
            r5.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r4)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r10.add(r5)     // Catch:{ CertificateEncodingException -> 0x0348 }
        L_0x032e:
            org.bouncycastle.asn1.pkcs.SafeBag r4 = new org.bouncycastle.asn1.pkcs.SafeBag     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r5 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.certBag     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.ASN1Primitive r9 = r9.toASN1Primitive()     // Catch:{ CertificateEncodingException -> 0x0348 }
            org.bouncycastle.asn1.DERSet r13 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x0348 }
            r13.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r10)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r4.<init>(r5, r9, r13)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r3.add(r4)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r2.put(r7, r7)     // Catch:{ CertificateEncodingException -> 0x0348 }
            r4 = r17
            goto L_0x026c
        L_0x0348:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0362:
            java.util.Set r4 = r18.getUsedCertificateSet()
            java.util.Hashtable r5 = r8.chainCerts
            java.util.Enumeration r5 = r5.keys()
        L_0x036c:
            boolean r7 = r5.hasMoreElements()
            if (r7 == 0) goto L_0x0416
            java.lang.Object r7 = r5.nextElement()     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId r7 = (org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.CertId) r7     // Catch:{ CertificateEncodingException -> 0x03fc }
            java.util.Hashtable r9 = r8.chainCerts     // Catch:{ CertificateEncodingException -> 0x03fc }
            java.lang.Object r7 = r9.get(r7)     // Catch:{ CertificateEncodingException -> 0x03fc }
            java.security.cert.Certificate r7 = (java.security.cert.Certificate) r7     // Catch:{ CertificateEncodingException -> 0x03fc }
            boolean r9 = r4.contains(r7)     // Catch:{ CertificateEncodingException -> 0x03fc }
            if (r9 != 0) goto L_0x0387
            goto L_0x036c
        L_0x0387:
            java.lang.Object r9 = r2.get(r7)     // Catch:{ CertificateEncodingException -> 0x03fc }
            if (r9 == 0) goto L_0x038e
            goto L_0x036c
        L_0x038e:
            org.bouncycastle.asn1.pkcs.CertBag r9 = new org.bouncycastle.asn1.pkcs.CertBag     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r10 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.x509Certificate     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.DEROctetString r13 = new org.bouncycastle.asn1.DEROctetString     // Catch:{ CertificateEncodingException -> 0x03fc }
            byte[] r14 = r7.getEncoded()     // Catch:{ CertificateEncodingException -> 0x03fc }
            r13.<init>((byte[]) r14)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r9.<init>(r10, r13)     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1EncodableVector r10 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x03fc }
            r10.<init>()     // Catch:{ CertificateEncodingException -> 0x03fc }
            boolean r13 = r7 instanceof org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier     // Catch:{ CertificateEncodingException -> 0x03fc }
            if (r13 == 0) goto L_0x03e3
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r7 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r7     // Catch:{ CertificateEncodingException -> 0x03fc }
            java.util.Enumeration r13 = r7.getBagAttributeKeys()     // Catch:{ CertificateEncodingException -> 0x03fc }
        L_0x03ad:
            boolean r14 = r13.hasMoreElements()     // Catch:{ CertificateEncodingException -> 0x03fc }
            if (r14 == 0) goto L_0x03e3
            java.lang.Object r14 = r13.nextElement()     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r14 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r14     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r15 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId     // Catch:{ CertificateEncodingException -> 0x03fc }
            boolean r15 = r14.equals(r15)     // Catch:{ CertificateEncodingException -> 0x03fc }
            if (r15 == 0) goto L_0x03c2
            goto L_0x03ad
        L_0x03c2:
            org.bouncycastle.asn1.ASN1EncodableVector r15 = new org.bouncycastle.asn1.ASN1EncodableVector     // Catch:{ CertificateEncodingException -> 0x03fc }
            r15.<init>()     // Catch:{ CertificateEncodingException -> 0x03fc }
            r15.add(r14)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r16 = r2
            org.bouncycastle.asn1.DERSet r2 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1Encodable r14 = r7.getBagAttribute(r14)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r2.<init>((org.bouncycastle.asn1.ASN1Encodable) r14)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r15.add(r2)     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.DERSequence r2 = new org.bouncycastle.asn1.DERSequence     // Catch:{ CertificateEncodingException -> 0x03fc }
            r2.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r15)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r10.add(r2)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r2 = r16
            goto L_0x03ad
        L_0x03e3:
            r16 = r2
            org.bouncycastle.asn1.pkcs.SafeBag r2 = new org.bouncycastle.asn1.pkcs.SafeBag     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r7 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.certBag     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.ASN1Primitive r9 = r9.toASN1Primitive()     // Catch:{ CertificateEncodingException -> 0x03fc }
            org.bouncycastle.asn1.DERSet r13 = new org.bouncycastle.asn1.DERSet     // Catch:{ CertificateEncodingException -> 0x03fc }
            r13.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r10)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r2.<init>(r7, r9, r13)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r3.add(r2)     // Catch:{ CertificateEncodingException -> 0x03fc }
            r2 = r16
            goto L_0x036c
        L_0x03fc:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0416:
            org.bouncycastle.asn1.DERSequence r2 = new org.bouncycastle.asn1.DERSequence
            r2.<init>((org.bouncycastle.asn1.ASN1EncodableVector) r3)
            byte[] r6 = r2.getEncoded(r1)
            r2 = 1
            r5 = 0
            r1 = r18
            r3 = r12
            r4 = r20
            byte[] r1 = r1.cryptData(r2, r3, r4, r5, r6)
            org.bouncycastle.asn1.pkcs.EncryptedData r2 = new org.bouncycastle.asn1.pkcs.EncryptedData
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.data
            org.bouncycastle.asn1.BEROctetString r4 = new org.bouncycastle.asn1.BEROctetString
            r4.<init>((byte[]) r1)
            r2.<init>(r3, r12, r4)
            r1 = 2
            org.bouncycastle.asn1.pkcs.ContentInfo[] r1 = new org.bouncycastle.asn1.pkcs.ContentInfo[r1]
            org.bouncycastle.asn1.pkcs.ContentInfo r4 = new org.bouncycastle.asn1.pkcs.ContentInfo
            r4.<init>(r3, r11)
            r5 = 0
            r1[r5] = r4
            org.bouncycastle.asn1.pkcs.ContentInfo r4 = new org.bouncycastle.asn1.pkcs.ContentInfo
            org.bouncycastle.asn1.ASN1ObjectIdentifier r5 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.encryptedData
            org.bouncycastle.asn1.ASN1Primitive r2 = r2.toASN1Primitive()
            r4.<init>(r5, r2)
            r2 = 1
            r1[r2] = r4
            org.bouncycastle.asn1.pkcs.AuthenticatedSafe r2 = new org.bouncycastle.asn1.pkcs.AuthenticatedSafe
            r2.<init>((org.bouncycastle.asn1.pkcs.ContentInfo[]) r1)
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            if (r21 == 0) goto L_0x0461
            org.bouncycastle.asn1.DEROutputStream r4 = new org.bouncycastle.asn1.DEROutputStream
            r4.<init>(r1)
            goto L_0x0466
        L_0x0461:
            org.bouncycastle.asn1.BEROutputStream r4 = new org.bouncycastle.asn1.BEROutputStream
            r4.<init>(r1)
        L_0x0466:
            r4.writeObject(r2)
            byte[] r1 = r1.toByteArray()
            org.bouncycastle.asn1.pkcs.ContentInfo r9 = new org.bouncycastle.asn1.pkcs.ContentInfo
            org.bouncycastle.asn1.BEROctetString r2 = new org.bouncycastle.asn1.BEROctetString
            r2.<init>((byte[]) r1)
            r9.<init>(r3, r2)
            int r1 = r8.saltLength
            byte[] r10 = new byte[r1]
            java.security.SecureRandom r1 = r8.random
            r1.nextBytes(r10)
            org.bouncycastle.asn1.ASN1Encodable r1 = r9.getContent()
            org.bouncycastle.asn1.ASN1OctetString r1 = (org.bouncycastle.asn1.ASN1OctetString) r1
            byte[] r7 = r1.getOctets()
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r8.macAlgorithm     // Catch:{ Exception -> 0x04c0 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r1.getAlgorithm()     // Catch:{ Exception -> 0x04c0 }
            int r4 = r8.itCount     // Catch:{ Exception -> 0x04c0 }
            r6 = 0
            r1 = r18
            r3 = r10
            r5 = r20
            byte[] r1 = r1.calculatePbeMac(r2, r3, r4, r5, r6, r7)     // Catch:{ Exception -> 0x04c0 }
            org.bouncycastle.asn1.x509.DigestInfo r2 = new org.bouncycastle.asn1.x509.DigestInfo     // Catch:{ Exception -> 0x04c0 }
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r3 = r8.macAlgorithm     // Catch:{ Exception -> 0x04c0 }
            r2.<init>(r3, r1)     // Catch:{ Exception -> 0x04c0 }
            org.bouncycastle.asn1.pkcs.MacData r1 = new org.bouncycastle.asn1.pkcs.MacData     // Catch:{ Exception -> 0x04c0 }
            int r3 = r8.itCount     // Catch:{ Exception -> 0x04c0 }
            r1.<init>(r2, r10, r3)     // Catch:{ Exception -> 0x04c0 }
            org.bouncycastle.asn1.pkcs.Pfx r2 = new org.bouncycastle.asn1.pkcs.Pfx
            r2.<init>(r9, r1)
            if (r21 == 0) goto L_0x04b7
            org.bouncycastle.asn1.DEROutputStream r1 = new org.bouncycastle.asn1.DEROutputStream
            r1.<init>(r0)
            goto L_0x04bc
        L_0x04b7:
            org.bouncycastle.asn1.BEROutputStream r1 = new org.bouncycastle.asn1.BEROutputStream
            r1.<init>(r0)
        L_0x04bc:
            r1.writeObject(r2)
            return
        L_0x04c0:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error constructing MAC: "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x04dc:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "No password supplied for PKCS#12 KeyStore."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.doStore(java.io.OutputStream, char[], boolean):void");
    }

    /* access modifiers changed from: private */
    public static synchronized Provider getBouncyCastleProvider() {
        synchronized (PKCS12KeyStoreSpi.class) {
            if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) != null) {
                Provider provider2 = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
                return provider2;
            }
            if (provider == null) {
                provider = new BouncyCastleProvider();
            }
            Provider provider3 = provider;
            return provider3;
        }
    }

    private static byte[] getDigest(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        Digest createSHA1 = DigestFactory.createSHA1();
        byte[] bArr = new byte[createSHA1.getDigestSize()];
        byte[] bytes = subjectPublicKeyInfo.getPublicKeyData().getBytes();
        createSHA1.update(bytes, 0, bytes.length);
        createSHA1.doFinal(bArr, 0);
        return bArr;
    }

    private Set getUsedCertificateSet() {
        HashSet hashSet = new HashSet();
        Enumeration keys2 = this.keys.keys();
        while (keys2.hasMoreElements()) {
            Certificate[] engineGetCertificateChain = engineGetCertificateChain((String) keys2.nextElement());
            for (int i = 0; i != engineGetCertificateChain.length; i++) {
                hashSet.add(engineGetCertificateChain[i]);
            }
        }
        Enumeration keys3 = this.certs.keys();
        while (keys3.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) keys3.nextElement()));
        }
        return hashSet;
    }

    private int validateIterationCount(BigInteger bigInteger) {
        int intValue = bigInteger.intValue();
        if (intValue >= 0) {
            BigInteger asBigInteger = Properties.asBigInteger(PKCS12_MAX_IT_COUNT_PROPERTY);
            if (asBigInteger == null || asBigInteger.intValue() >= intValue) {
                return intValue;
            }
            throw new IllegalStateException("iteration count " + intValue + " greater than " + asBigInteger.intValue());
        }
        throw new IllegalStateException("negative iteration count found");
    }

    /* access modifiers changed from: protected */
    public byte[] cryptData(boolean z, AlgorithmIdentifier algorithmIdentifier, char[] cArr, boolean z2, byte[] bArr) {
        ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        int i = z ? 1 : 2;
        if (algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
            PKCS12PBEParams instance = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
            try {
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(instance.getIV(), instance.getIterations().intValue());
                PKCS12Key pKCS12Key = new PKCS12Key(cArr, z2);
                Cipher createCipher = this.helper.createCipher(algorithm.getId());
                createCipher.init(i, pKCS12Key, pBEParameterSpec);
                return createCipher.doFinal(bArr);
            } catch (Exception e) {
                throw new IOException("exception decrypting data - " + e.toString());
            }
        } else if (algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
            try {
                return createCipher(i, cArr, algorithmIdentifier).doFinal(bArr);
            } catch (Exception e2) {
                throw new IOException("exception decrypting data - " + e2.toString());
            }
        } else {
            throw new IOException("unknown PBE algorithm: " + algorithm);
        }
    }

    public Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration keys2 = this.certs.keys();
        while (keys2.hasMoreElements()) {
            hashtable.put(keys2.nextElement(), "cert");
        }
        Enumeration keys3 = this.keys.keys();
        while (keys3.hasMoreElements()) {
            String str = (String) keys3.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.keys();
    }

    public boolean engineContainsAlias(String str) {
        return (this.certs.get(str) == null && this.keys.get(str) == null) ? false : true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.security.cert.Certificate} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void engineDeleteEntry(java.lang.String r6) {
        /*
            r5 = this;
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r0 = r5.keys
            java.lang.Object r0 = r0.remove(r6)
            java.security.Key r0 = (java.security.Key) r0
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r1 = r5.certs
            java.lang.Object r1 = r1.remove(r6)
            java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1
            if (r1 == 0) goto L_0x0020
            java.util.Hashtable r2 = r5.chainCerts
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId r3 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId
            java.security.PublicKey r4 = r1.getPublicKey()
            r3.<init>((java.security.PublicKey) r4)
            r2.remove(r3)
        L_0x0020:
            if (r0 == 0) goto L_0x0045
            java.util.Hashtable r0 = r5.localIds
            java.lang.Object r6 = r0.remove(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0035
            java.util.Hashtable r0 = r5.keyCerts
            java.lang.Object r6 = r0.remove(r6)
            r1 = r6
            java.security.cert.Certificate r1 = (java.security.cert.Certificate) r1
        L_0x0035:
            if (r1 == 0) goto L_0x0045
            java.util.Hashtable r6 = r5.chainCerts
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId r0 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId
            java.security.PublicKey r1 = r1.getPublicKey()
            r0.<init>((java.security.PublicKey) r1)
            r6.remove(r0)
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.engineDeleteEntry(java.lang.String):void");
    }

    public Certificate engineGetCertificate(String str) {
        if (str != null) {
            Certificate certificate = (Certificate) this.certs.get(str);
            if (certificate != null) {
                return certificate;
            }
            String str2 = (String) this.localIds.get(str);
            return (Certificate) (str2 != null ? this.keyCerts.get(str2) : this.keyCerts.get(str));
        }
        throw new IllegalArgumentException("null alias passed to getCertificate.");
    }

    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration elements = this.certs.elements();
        Enumeration keys2 = this.certs.keys();
        while (elements.hasMoreElements()) {
            String str = (String) keys2.nextElement();
            if (((Certificate) elements.nextElement()).equals(certificate)) {
                return str;
            }
        }
        Enumeration elements2 = this.keyCerts.elements();
        Enumeration keys3 = this.keyCerts.keys();
        while (elements2.hasMoreElements()) {
            String str2 = (String) keys3.nextElement();
            if (((Certificate) elements2.nextElement()).equals(certificate)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x00c6
            boolean r0 = r8.engineIsKeyEntry(r9)
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            java.security.cert.Certificate r9 = r8.engineGetCertificate(r9)
            if (r9 == 0) goto L_0x00c5
            java.util.Vector r0 = new java.util.Vector
            r0.<init>()
        L_0x0015:
            if (r9 == 0) goto L_0x00b1
            r2 = r9
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = org.bouncycastle.asn1.x509.Extension.authorityKeyIdentifier
            java.lang.String r3 = r3.getId()
            byte[] r3 = r2.getExtensionValue(r3)
            if (r3 == 0) goto L_0x0065
            org.bouncycastle.asn1.ASN1InputStream r4 = new org.bouncycastle.asn1.ASN1InputStream     // Catch:{ IOException -> 0x005a }
            r4.<init>((byte[]) r3)     // Catch:{ IOException -> 0x005a }
            org.bouncycastle.asn1.ASN1Primitive r3 = r4.readObject()     // Catch:{ IOException -> 0x005a }
            org.bouncycastle.asn1.ASN1OctetString r3 = (org.bouncycastle.asn1.ASN1OctetString) r3     // Catch:{ IOException -> 0x005a }
            byte[] r3 = r3.getOctets()     // Catch:{ IOException -> 0x005a }
            org.bouncycastle.asn1.ASN1InputStream r4 = new org.bouncycastle.asn1.ASN1InputStream     // Catch:{ IOException -> 0x005a }
            r4.<init>((byte[]) r3)     // Catch:{ IOException -> 0x005a }
            org.bouncycastle.asn1.ASN1Primitive r3 = r4.readObject()     // Catch:{ IOException -> 0x005a }
            org.bouncycastle.asn1.x509.AuthorityKeyIdentifier r3 = org.bouncycastle.asn1.x509.AuthorityKeyIdentifier.getInstance(r3)     // Catch:{ IOException -> 0x005a }
            byte[] r4 = r3.getKeyIdentifier()     // Catch:{ IOException -> 0x005a }
            if (r4 == 0) goto L_0x0065
            java.util.Hashtable r4 = r8.chainCerts     // Catch:{ IOException -> 0x005a }
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId r5 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId     // Catch:{ IOException -> 0x005a }
            byte[] r3 = r3.getKeyIdentifier()     // Catch:{ IOException -> 0x005a }
            r5.<init>((byte[]) r3)     // Catch:{ IOException -> 0x005a }
            java.lang.Object r3 = r4.get(r5)     // Catch:{ IOException -> 0x005a }
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3     // Catch:{ IOException -> 0x005a }
            goto L_0x0066
        L_0x005a:
            r9 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        L_0x0065:
            r3 = r1
        L_0x0066:
            if (r3 != 0) goto L_0x00a0
            java.security.Principal r4 = r2.getIssuerDN()
            java.security.Principal r5 = r2.getSubjectDN()
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L_0x00a0
            java.util.Hashtable r5 = r8.chainCerts
            java.util.Enumeration r5 = r5.keys()
        L_0x007c:
            boolean r6 = r5.hasMoreElements()
            if (r6 == 0) goto L_0x00a0
            java.util.Hashtable r6 = r8.chainCerts
            java.lang.Object r7 = r5.nextElement()
            java.lang.Object r6 = r6.get(r7)
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6
            java.security.Principal r7 = r6.getSubjectDN()
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L_0x007c
            java.security.PublicKey r7 = r6.getPublicKey()     // Catch:{ Exception -> 0x007c }
            r2.verify(r7)     // Catch:{ Exception -> 0x007c }
            r3 = r6
        L_0x00a0:
            boolean r2 = r0.contains(r9)
            if (r2 == 0) goto L_0x00a9
        L_0x00a6:
            r9 = r1
            goto L_0x0015
        L_0x00a9:
            r0.addElement(r9)
            if (r3 == r9) goto L_0x00a6
            r9 = r3
            goto L_0x0015
        L_0x00b1:
            int r9 = r0.size()
            java.security.cert.Certificate[] r1 = new java.security.cert.Certificate[r9]
            r2 = 0
        L_0x00b8:
            if (r2 == r9) goto L_0x00c5
            java.lang.Object r3 = r0.elementAt(r2)
            java.security.cert.Certificate r3 = (java.security.cert.Certificate) r3
            r1[r2] = r3
            int r2 = r2 + 1
            goto L_0x00b8
        L_0x00c5:
            return r1
        L_0x00c6:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "null alias passed to getCertificateChain."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.engineGetCertificateChain(java.lang.String):java.security.cert.Certificate[]");
    }

    public Date engineGetCreationDate(String str) {
        if (str == null) {
            throw new NullPointerException("alias == null");
        } else if (this.keys.get(str) == null && this.certs.get(str) == null) {
            return null;
        } else {
            return new Date();
        }
    }

    public Key engineGetKey(String str, char[] cArr) {
        if (str != null) {
            return (Key) this.keys.get(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    public boolean engineIsCertificateEntry(String str) {
        return this.certs.get(str) != null && this.keys.get(str) == null;
    }

    public boolean engineIsKeyEntry(String str) {
        return this.keys.get(str) != null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v15, resolved type: org.bouncycastle.asn1.ASN1Primitive} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: org.bouncycastle.asn1.ASN1Primitive} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v35, resolved type: org.bouncycastle.asn1.ASN1OctetString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v40, resolved type: org.bouncycastle.asn1.ASN1OctetString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v41, resolved type: org.bouncycastle.asn1.ASN1OctetString} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v43, resolved type: org.bouncycastle.asn1.ASN1OctetString} */
    /* JADX WARNING: type inference failed for: r5v7, types: [org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Encodable, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v16, types: [org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.ASN1Encodable, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x0485  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x04a4  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f0  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void engineLoad(java.io.InputStream r23, char[] r24) {
        /*
            r22 = this;
            r8 = r22
            r0 = r23
            r9 = r24
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            if (r9 == 0) goto L_0x05e7
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream
            r1.<init>(r0)
            r0 = 10
            r1.mark(r0)
            int r0 = r1.read()
            r2 = 48
            if (r0 != r2) goto L_0x05df
            r1.reset()
            org.bouncycastle.asn1.ASN1InputStream r0 = new org.bouncycastle.asn1.ASN1InputStream
            r0.<init>((java.io.InputStream) r1)
            org.bouncycastle.asn1.ASN1Primitive r0 = r0.readObject()     // Catch:{ Exception -> 0x05d4 }
            org.bouncycastle.asn1.pkcs.Pfx r0 = org.bouncycastle.asn1.pkcs.Pfx.getInstance(r0)     // Catch:{ Exception -> 0x05d4 }
            org.bouncycastle.asn1.pkcs.ContentInfo r10 = r0.getAuthSafe()
            java.util.Vector r11 = new java.util.Vector
            r11.<init>()
            org.bouncycastle.asn1.pkcs.MacData r1 = r0.getMacData()
            r12 = 1
            r13 = 0
            if (r1 == 0) goto L_0x00d0
            org.bouncycastle.asn1.pkcs.MacData r0 = r0.getMacData()
            org.bouncycastle.asn1.x509.DigestInfo r14 = r0.getMac()
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r14.getAlgorithmId()
            r8.macAlgorithm = r1
            byte[] r15 = r0.getSalt()
            java.math.BigInteger r0 = r0.getIterationCount()
            int r0 = r8.validateIterationCount(r0)
            r8.itCount = r0
            int r0 = r15.length
            r8.saltLength = r0
            org.bouncycastle.asn1.ASN1Encodable r0 = r10.getContent()
            org.bouncycastle.asn1.ASN1OctetString r0 = (org.bouncycastle.asn1.ASN1OctetString) r0
            byte[] r0 = r0.getOctets()
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r8.macAlgorithm     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r1.getAlgorithm()     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            int r4 = r8.itCount     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            r6 = 0
            r1 = r22
            r3 = r15
            r5 = r24
            r7 = r0
            byte[] r1 = r1.calculatePbeMac(r2, r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            byte[] r14 = r14.getDigest()     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            boolean r1 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r1, r14)     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            if (r1 != 0) goto L_0x00d0
            int r1 = r9.length     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            java.lang.String r7 = "PKCS12 key store mac invalid - wrong password or corrupted file."
            if (r1 > 0) goto L_0x00ab
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r8.macAlgorithm     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r1.getAlgorithm()     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            int r4 = r8.itCount     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            r6 = 1
            r1 = r22
            r3 = r15
            r5 = r24
            r15 = r7
            r7 = r0
            byte[] r0 = r1.calculatePbeMac(r2, r3, r4, r5, r6, r7)     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            boolean r0 = org.bouncycastle.util.Arrays.constantTimeAreEqual(r0, r14)     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            if (r0 == 0) goto L_0x00a5
            r0 = r12
            goto L_0x00d1
        L_0x00a5:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            r0.<init>(r15)     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            throw r0     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
        L_0x00ab:
            r15 = r7
            java.io.IOException r0 = new java.io.IOException     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            r0.<init>(r15)     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
            throw r0     // Catch:{ IOException -> 0x00ce, Exception -> 0x00b2 }
        L_0x00b2:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error constructing MAC: "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x00ce:
            r0 = move-exception
            throw r0
        L_0x00d0:
            r0 = r13
        L_0x00d1:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r1 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable
            r7 = 0
            r1.<init>()
            r8.keys = r1
            java.util.Hashtable r1 = new java.util.Hashtable
            r1.<init>()
            r8.localIds = r1
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = r10.getContentType()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.data
            boolean r1 = r1.equals(r2)
            java.lang.String r14 = "unmarked"
            java.lang.String r15 = "attempt to add existing attribute with different value"
            if (r1 == 0) goto L_0x0485
            org.bouncycastle.asn1.ASN1InputStream r1 = new org.bouncycastle.asn1.ASN1InputStream
            org.bouncycastle.asn1.ASN1Encodable r2 = r10.getContent()
            org.bouncycastle.asn1.ASN1OctetString r2 = (org.bouncycastle.asn1.ASN1OctetString) r2
            byte[] r2 = r2.getOctets()
            r1.<init>((byte[]) r2)
            org.bouncycastle.asn1.ASN1Primitive r1 = r1.readObject()
            org.bouncycastle.asn1.pkcs.AuthenticatedSafe r1 = org.bouncycastle.asn1.pkcs.AuthenticatedSafe.getInstance(r1)
            org.bouncycastle.asn1.pkcs.ContentInfo[] r10 = r1.getContentInfo()
            r6 = r13
            r16 = r6
        L_0x010e:
            int r1 = r10.length
            if (r6 == r1) goto L_0x0487
            r1 = r10[r6]
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = r1.getContentType()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.data
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x024d
            org.bouncycastle.asn1.ASN1InputStream r1 = new org.bouncycastle.asn1.ASN1InputStream
            r2 = r10[r6]
            org.bouncycastle.asn1.ASN1Encodable r2 = r2.getContent()
            org.bouncycastle.asn1.ASN1OctetString r2 = (org.bouncycastle.asn1.ASN1OctetString) r2
            byte[] r2 = r2.getOctets()
            r1.<init>((byte[]) r2)
            org.bouncycastle.asn1.ASN1Primitive r1 = r1.readObject()
            org.bouncycastle.asn1.ASN1Sequence r1 = (org.bouncycastle.asn1.ASN1Sequence) r1
            r2 = r13
        L_0x0137:
            int r3 = r1.size()
            if (r2 == r3) goto L_0x0248
            org.bouncycastle.asn1.ASN1Encodable r3 = r1.getObjectAt(r2)
            org.bouncycastle.asn1.pkcs.SafeBag r3 = org.bouncycastle.asn1.pkcs.SafeBag.getInstance(r3)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = r3.getBagId()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r5 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs8ShroudedKeyBag
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x020e
            org.bouncycastle.asn1.ASN1Encodable r4 = r3.getBagValue()
            org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo r4 = org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo.getInstance(r4)
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r5 = r4.getEncryptionAlgorithm()
            byte[] r4 = r4.getEncryptedData()
            java.security.PrivateKey r4 = r8.unwrapKey(r5, r4, r9, r0)
            org.bouncycastle.asn1.ASN1Set r5 = r3.getBagAttributes()
            if (r5 == 0) goto L_0x01e6
            org.bouncycastle.asn1.ASN1Set r3 = r3.getBagAttributes()
            java.util.Enumeration r3 = r3.getObjects()
            r5 = r7
            r17 = r5
        L_0x0176:
            boolean r18 = r3.hasMoreElements()
            if (r18 == 0) goto L_0x01e9
            java.lang.Object r18 = r3.nextElement()
            r7 = r18
            org.bouncycastle.asn1.ASN1Sequence r7 = (org.bouncycastle.asn1.ASN1Sequence) r7
            org.bouncycastle.asn1.ASN1Encodable r18 = r7.getObjectAt(r13)
            r13 = r18
            org.bouncycastle.asn1.ASN1ObjectIdentifier r13 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r13
            org.bouncycastle.asn1.ASN1Encodable r7 = r7.getObjectAt(r12)
            org.bouncycastle.asn1.ASN1Set r7 = (org.bouncycastle.asn1.ASN1Set) r7
            int r18 = r7.size()
            if (r18 <= 0) goto L_0x01c1
            r12 = 0
            org.bouncycastle.asn1.ASN1Encodable r7 = r7.getObjectAt(r12)
            org.bouncycastle.asn1.ASN1Primitive r7 = (org.bouncycastle.asn1.ASN1Primitive) r7
            boolean r12 = r4 instanceof org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
            if (r12 == 0) goto L_0x01c2
            r12 = r4
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r12 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r12
            org.bouncycastle.asn1.ASN1Encodable r20 = r12.getBagAttribute(r13)
            if (r20 == 0) goto L_0x01bd
            org.bouncycastle.asn1.ASN1Primitive r12 = r20.toASN1Primitive()
            boolean r12 = r12.equals(r7)
            if (r12 == 0) goto L_0x01b7
            goto L_0x01c2
        L_0x01b7:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x01bd:
            r12.setBagAttribute(r13, r7)
            goto L_0x01c2
        L_0x01c1:
            r7 = 0
        L_0x01c2:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r12 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L_0x01d6
            org.bouncycastle.asn1.DERBMPString r7 = (org.bouncycastle.asn1.DERBMPString) r7
            java.lang.String r5 = r7.getString()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r7 = r8.keys
            r7.put(r5, r4)
            goto L_0x01e2
        L_0x01d6:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r12 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L_0x01e2
            r17 = r7
            org.bouncycastle.asn1.ASN1OctetString r17 = (org.bouncycastle.asn1.ASN1OctetString) r17
        L_0x01e2:
            r7 = 0
            r12 = 1
            r13 = 0
            goto L_0x0176
        L_0x01e6:
            r5 = 0
            r17 = 0
        L_0x01e9:
            if (r17 == 0) goto L_0x0206
            java.lang.String r3 = new java.lang.String
            byte[] r7 = r17.getOctets()
            byte[] r7 = org.bouncycastle.util.encoders.Hex.encode(r7)
            r3.<init>(r7)
            if (r5 != 0) goto L_0x0200
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r5 = r8.keys
            r5.put(r3, r4)
            goto L_0x0241
        L_0x0200:
            java.util.Hashtable r4 = r8.localIds
            r4.put(r5, r3)
            goto L_0x0241
        L_0x0206:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r3 = r8.keys
            r3.put(r14, r4)
            r16 = 1
            goto L_0x0241
        L_0x020e:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = r3.getBagId()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r5 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.certBag
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L_0x021e
            r11.addElement(r3)
            goto L_0x0241
        L_0x021e:
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "extra in data "
            r5.append(r7)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r7 = r3.getBagId()
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            r4.println(r5)
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.String r3 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r3)
            r4.println(r3)
        L_0x0241:
            int r2 = r2 + 1
            r7 = 0
            r12 = 1
            r13 = 0
            goto L_0x0137
        L_0x0248:
            r17 = r0
            r13 = r6
            goto L_0x047c
        L_0x024d:
            r1 = r10[r6]
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = r1.getContentType()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.encryptedData
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x043b
            r1 = r10[r6]
            org.bouncycastle.asn1.ASN1Encodable r1 = r1.getContent()
            org.bouncycastle.asn1.pkcs.EncryptedData r1 = org.bouncycastle.asn1.pkcs.EncryptedData.getInstance(r1)
            r2 = 0
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r3 = r1.getEncryptionAlgorithm()
            org.bouncycastle.asn1.ASN1OctetString r1 = r1.getContent()
            byte[] r7 = r1.getOctets()
            r1 = r22
            r4 = r24
            r5 = r0
            r13 = r6
            r6 = r7
            byte[] r1 = r1.cryptData(r2, r3, r4, r5, r6)
            org.bouncycastle.asn1.ASN1Primitive r1 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r1)
            org.bouncycastle.asn1.ASN1Sequence r1 = (org.bouncycastle.asn1.ASN1Sequence) r1
            r12 = 0
        L_0x0284:
            int r2 = r1.size()
            if (r12 == r2) goto L_0x0438
            org.bouncycastle.asn1.ASN1Encodable r2 = r1.getObjectAt(r12)
            org.bouncycastle.asn1.pkcs.SafeBag r2 = org.bouncycastle.asn1.pkcs.SafeBag.getInstance(r2)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r2.getBagId()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.certBag
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x02a7
            r11.addElement(r2)
            r17 = r0
            r21 = r1
            goto L_0x0430
        L_0x02a7:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r2.getBagId()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs8ShroudedKeyBag
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0362
            org.bouncycastle.asn1.ASN1Encodable r3 = r2.getBagValue()
            org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo r3 = org.bouncycastle.asn1.pkcs.EncryptedPrivateKeyInfo.getInstance(r3)
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r4 = r3.getEncryptionAlgorithm()
            byte[] r3 = r3.getEncryptedData()
            java.security.PrivateKey r3 = r8.unwrapKey(r4, r3, r9, r0)
            r4 = r3
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r4 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r4
            org.bouncycastle.asn1.ASN1Set r2 = r2.getBagAttributes()
            java.util.Enumeration r2 = r2.getObjects()
            r5 = 0
            r6 = 0
        L_0x02d4:
            boolean r7 = r2.hasMoreElements()
            if (r7 == 0) goto L_0x0341
            java.lang.Object r7 = r2.nextElement()
            org.bouncycastle.asn1.ASN1Sequence r7 = (org.bouncycastle.asn1.ASN1Sequence) r7
            r17 = r0
            r0 = 0
            org.bouncycastle.asn1.ASN1Encodable r19 = r7.getObjectAt(r0)
            r0 = r19
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r0
            r21 = r1
            r1 = 1
            org.bouncycastle.asn1.ASN1Encodable r7 = r7.getObjectAt(r1)
            org.bouncycastle.asn1.ASN1Set r7 = (org.bouncycastle.asn1.ASN1Set) r7
            int r1 = r7.size()
            if (r1 <= 0) goto L_0x031c
            r1 = 0
            org.bouncycastle.asn1.ASN1Encodable r7 = r7.getObjectAt(r1)
            org.bouncycastle.asn1.ASN1Primitive r7 = (org.bouncycastle.asn1.ASN1Primitive) r7
            org.bouncycastle.asn1.ASN1Encodable r1 = r4.getBagAttribute(r0)
            if (r1 == 0) goto L_0x0318
            org.bouncycastle.asn1.ASN1Primitive r1 = r1.toASN1Primitive()
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0312
            goto L_0x031d
        L_0x0312:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x0318:
            r4.setBagAttribute(r0, r7)
            goto L_0x031d
        L_0x031c:
            r7 = 0
        L_0x031d:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0331
            org.bouncycastle.asn1.DERBMPString r7 = (org.bouncycastle.asn1.DERBMPString) r7
            java.lang.String r6 = r7.getString()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r0 = r8.keys
            r0.put(r6, r3)
            goto L_0x033c
        L_0x0331:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x033c
            r5 = r7
            org.bouncycastle.asn1.ASN1OctetString r5 = (org.bouncycastle.asn1.ASN1OctetString) r5
        L_0x033c:
            r0 = r17
            r1 = r21
            goto L_0x02d4
        L_0x0341:
            r17 = r0
            r21 = r1
            java.lang.String r0 = new java.lang.String
            byte[] r1 = r5.getOctets()
            byte[] r1 = org.bouncycastle.util.encoders.Hex.encode(r1)
            r0.<init>(r1)
            if (r6 != 0) goto L_0x035b
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r1 = r8.keys
            r1.put(r0, r3)
            goto L_0x0430
        L_0x035b:
            java.util.Hashtable r1 = r8.localIds
            r1.put(r6, r0)
            goto L_0x0430
        L_0x0362:
            r17 = r0
            r21 = r1
            org.bouncycastle.asn1.ASN1ObjectIdentifier r0 = r2.getBagId()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.keyBag
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x040d
            org.bouncycastle.asn1.ASN1Encodable r0 = r2.getBagValue()
            org.bouncycastle.asn1.pkcs.PrivateKeyInfo r0 = org.bouncycastle.asn1.pkcs.PrivateKeyInfo.getInstance(r0)
            java.security.PrivateKey r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.getPrivateKey(r0)
            r1 = r0
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r1 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r1
            org.bouncycastle.asn1.ASN1Set r2 = r2.getBagAttributes()
            java.util.Enumeration r2 = r2.getObjects()
            r3 = 0
            r4 = 0
        L_0x038b:
            boolean r5 = r2.hasMoreElements()
            if (r5 == 0) goto L_0x03f2
            java.lang.Object r5 = r2.nextElement()
            org.bouncycastle.asn1.ASN1Sequence r5 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r5)
            r6 = 0
            org.bouncycastle.asn1.ASN1Encodable r7 = r5.getObjectAt(r6)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r7 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r7)
            r6 = 1
            org.bouncycastle.asn1.ASN1Encodable r5 = r5.getObjectAt(r6)
            org.bouncycastle.asn1.ASN1Set r5 = org.bouncycastle.asn1.ASN1Set.getInstance(r5)
            int r6 = r5.size()
            if (r6 <= 0) goto L_0x038b
            r6 = 0
            org.bouncycastle.asn1.ASN1Encodable r5 = r5.getObjectAt(r6)
            org.bouncycastle.asn1.ASN1Primitive r5 = (org.bouncycastle.asn1.ASN1Primitive) r5
            org.bouncycastle.asn1.ASN1Encodable r6 = r1.getBagAttribute(r7)
            if (r6 == 0) goto L_0x03cf
            org.bouncycastle.asn1.ASN1Primitive r6 = r6.toASN1Primitive()
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L_0x03c9
            goto L_0x03d2
        L_0x03c9:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x03cf:
            r1.setBagAttribute(r7, r5)
        L_0x03d2:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r6 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x03e6
            org.bouncycastle.asn1.DERBMPString r5 = (org.bouncycastle.asn1.DERBMPString) r5
            java.lang.String r4 = r5.getString()
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r5 = r8.keys
            r5.put(r4, r0)
            goto L_0x038b
        L_0x03e6:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r6 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x038b
            r3 = r5
            org.bouncycastle.asn1.ASN1OctetString r3 = (org.bouncycastle.asn1.ASN1OctetString) r3
            goto L_0x038b
        L_0x03f2:
            java.lang.String r1 = new java.lang.String
            byte[] r2 = r3.getOctets()
            byte[] r2 = org.bouncycastle.util.encoders.Hex.encode(r2)
            r1.<init>(r2)
            if (r4 != 0) goto L_0x0407
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r2 = r8.keys
            r2.put(r1, r0)
            goto L_0x0430
        L_0x0407:
            java.util.Hashtable r0 = r8.localIds
            r0.put(r4, r1)
            goto L_0x0430
        L_0x040d:
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "extra in encryptedData "
            r1.append(r3)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r2.getBagId()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.String r1 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r2)
            r0.println(r1)
        L_0x0430:
            int r12 = r12 + 1
            r0 = r17
            r1 = r21
            goto L_0x0284
        L_0x0438:
            r17 = r0
            goto L_0x047c
        L_0x043b:
            r17 = r0
            r13 = r6
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "extra "
            r1.append(r2)
            r3 = r10[r13]
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r3.getContentType()
            java.lang.String r3 = r3.getId()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r2 = r10[r13]
            org.bouncycastle.asn1.ASN1Encodable r2 = r2.getContent()
            java.lang.String r2 = org.bouncycastle.asn1.util.ASN1Dump.dumpAsString(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.println(r1)
        L_0x047c:
            int r6 = r13 + 1
            r0 = r17
            r7 = 0
            r12 = 1
            r13 = 0
            goto L_0x010e
        L_0x0485:
            r16 = 0
        L_0x0487:
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r0 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable
            r1 = 0
            r0.<init>()
            r8.certs = r0
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            r8.chainCerts = r0
            java.util.Hashtable r0 = new java.util.Hashtable
            r0.<init>()
            r8.keyCerts = r0
            r12 = 0
        L_0x049e:
            int r0 = r11.size()
            if (r12 == r0) goto L_0x05d3
            java.lang.Object r0 = r11.elementAt(r12)
            org.bouncycastle.asn1.pkcs.SafeBag r0 = (org.bouncycastle.asn1.pkcs.SafeBag) r0
            org.bouncycastle.asn1.ASN1Encodable r2 = r0.getBagValue()
            org.bouncycastle.asn1.pkcs.CertBag r2 = org.bouncycastle.asn1.pkcs.CertBag.getInstance(r2)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r2.getCertId()
            org.bouncycastle.asn1.ASN1ObjectIdentifier r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.x509Certificate
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x05b8
            java.io.ByteArrayInputStream r3 = new java.io.ByteArrayInputStream     // Catch:{ Exception -> 0x05ad }
            org.bouncycastle.asn1.ASN1Encodable r2 = r2.getCertValue()     // Catch:{ Exception -> 0x05ad }
            org.bouncycastle.asn1.ASN1OctetString r2 = (org.bouncycastle.asn1.ASN1OctetString) r2     // Catch:{ Exception -> 0x05ad }
            byte[] r2 = r2.getOctets()     // Catch:{ Exception -> 0x05ad }
            r3.<init>(r2)     // Catch:{ Exception -> 0x05ad }
            java.security.cert.CertificateFactory r2 = r8.certFact     // Catch:{ Exception -> 0x05ad }
            java.security.cert.Certificate r2 = r2.generateCertificate(r3)     // Catch:{ Exception -> 0x05ad }
            org.bouncycastle.asn1.ASN1Set r3 = r0.getBagAttributes()
            if (r3 == 0) goto L_0x054e
            org.bouncycastle.asn1.ASN1Set r0 = r0.getBagAttributes()
            java.util.Enumeration r0 = r0.getObjects()
            r3 = r1
            r4 = r3
        L_0x04e3:
            boolean r5 = r0.hasMoreElements()
            if (r5 == 0) goto L_0x054b
            java.lang.Object r5 = r0.nextElement()
            org.bouncycastle.asn1.ASN1Sequence r5 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r5)
            r6 = 0
            org.bouncycastle.asn1.ASN1Encodable r7 = r5.getObjectAt(r6)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r7 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r7)
            r9 = 1
            org.bouncycastle.asn1.ASN1Encodable r5 = r5.getObjectAt(r9)
            org.bouncycastle.asn1.ASN1Set r5 = org.bouncycastle.asn1.ASN1Set.getInstance(r5)
            int r10 = r5.size()
            if (r10 <= 0) goto L_0x04e3
            org.bouncycastle.asn1.ASN1Encodable r5 = r5.getObjectAt(r6)
            org.bouncycastle.asn1.ASN1Primitive r5 = (org.bouncycastle.asn1.ASN1Primitive) r5
            boolean r10 = r2 instanceof org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
            if (r10 == 0) goto L_0x0530
            r10 = r2
            org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier r10 = (org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier) r10
            org.bouncycastle.asn1.ASN1Encodable r13 = r10.getBagAttribute(r7)
            if (r13 == 0) goto L_0x052d
            org.bouncycastle.asn1.ASN1Primitive r10 = r13.toASN1Primitive()
            boolean r10 = r10.equals(r5)
            if (r10 == 0) goto L_0x0527
            goto L_0x0530
        L_0x0527:
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r15)
            throw r0
        L_0x052d:
            r10.setBagAttribute(r7, r5)
        L_0x0530:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r10 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_friendlyName
            boolean r10 = r7.equals(r10)
            if (r10 == 0) goto L_0x053f
            org.bouncycastle.asn1.DERBMPString r5 = (org.bouncycastle.asn1.DERBMPString) r5
            java.lang.String r3 = r5.getString()
            goto L_0x04e3
        L_0x053f:
            org.bouncycastle.asn1.ASN1ObjectIdentifier r10 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.pkcs_9_at_localKeyId
            boolean r7 = r7.equals(r10)
            if (r7 == 0) goto L_0x04e3
            r4 = r5
            org.bouncycastle.asn1.ASN1OctetString r4 = (org.bouncycastle.asn1.ASN1OctetString) r4
            goto L_0x04e3
        L_0x054b:
            r6 = 0
            r9 = 1
            goto L_0x0552
        L_0x054e:
            r6 = 0
            r9 = 1
            r3 = r1
            r4 = r3
        L_0x0552:
            java.util.Hashtable r0 = r8.chainCerts
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId r5 = new org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$CertId
            java.security.PublicKey r7 = r2.getPublicKey()
            r5.<init>((java.security.PublicKey) r7)
            r0.put(r5, r2)
            if (r16 == 0) goto L_0x058e
            java.util.Hashtable r0 = r8.keyCerts
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x05a9
            java.lang.String r0 = new java.lang.String
            java.security.PublicKey r3 = r2.getPublicKey()
            org.bouncycastle.asn1.x509.SubjectKeyIdentifier r3 = r8.createSubjectKeyId(r3)
            byte[] r3 = r3.getKeyIdentifier()
            byte[] r3 = org.bouncycastle.util.encoders.Hex.encode(r3)
            r0.<init>(r3)
            java.util.Hashtable r3 = r8.keyCerts
            r3.put(r0, r2)
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r2 = r8.keys
            java.lang.Object r3 = r2.remove(r14)
            r2.put(r0, r3)
            goto L_0x05a9
        L_0x058e:
            if (r4 == 0) goto L_0x05a2
            java.lang.String r0 = new java.lang.String
            byte[] r4 = r4.getOctets()
            byte[] r4 = org.bouncycastle.util.encoders.Hex.encode(r4)
            r0.<init>(r4)
            java.util.Hashtable r4 = r8.keyCerts
            r4.put(r0, r2)
        L_0x05a2:
            if (r3 == 0) goto L_0x05a9
            org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable r0 = r8.certs
            r0.put(r3, r2)
        L_0x05a9:
            int r12 = r12 + 1
            goto L_0x049e
        L_0x05ad:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x05b8:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Unsupported certificate type: "
            r1.append(r3)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r2.getCertId()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x05d3:
            return
        L_0x05d4:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            throw r1
        L_0x05df:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "stream does not represent a PKCS12 key store"
            r0.<init>(r1)
            throw r0
        L_0x05e7:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "No password supplied for PKCS#12 KeyStore."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi.engineLoad(java.io.InputStream, char[]):void");
    }

    public void engineSetCertificateEntry(String str, Certificate certificate) {
        if (this.keys.get(str) == null) {
            this.certs.put(str, certificate);
            this.chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
            return;
        }
        throw new KeyStoreException("There is a key entry with the name " + str + ".");
    }

    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) {
        boolean z = key instanceof PrivateKey;
        if (!z) {
            throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
        } else if (!z || certificateArr != null) {
            if (this.keys.get(str) != null) {
                engineDeleteEntry(str);
            }
            this.keys.put(str, key);
            if (certificateArr != null) {
                this.certs.put(str, certificateArr[0]);
                for (int i = 0; i != certificateArr.length; i++) {
                    this.chainCerts.put(new CertId(certificateArr[i].getPublicKey()), certificateArr[i]);
                }
            }
        } else {
            throw new KeyStoreException("no certificate chain for private key");
        }
    }

    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) {
        throw new RuntimeException("operation not supported");
    }

    public int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration keys2 = this.certs.keys();
        while (keys2.hasMoreElements()) {
            hashtable.put(keys2.nextElement(), "cert");
        }
        Enumeration keys3 = this.keys.keys();
        while (keys3.hasMoreElements()) {
            String str = (String) keys3.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.size();
    }

    public void engineStore(OutputStream outputStream, char[] cArr) {
        doStore(outputStream, cArr, false);
    }

    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) {
        PKCS12StoreParameter pKCS12StoreParameter;
        char[] cArr;
        if (loadStoreParameter != null) {
            boolean z = loadStoreParameter instanceof PKCS12StoreParameter;
            if (z || (loadStoreParameter instanceof JDKPKCS12StoreParameter)) {
                if (z) {
                    pKCS12StoreParameter = (PKCS12StoreParameter) loadStoreParameter;
                } else {
                    JDKPKCS12StoreParameter jDKPKCS12StoreParameter = (JDKPKCS12StoreParameter) loadStoreParameter;
                    pKCS12StoreParameter = new PKCS12StoreParameter(jDKPKCS12StoreParameter.getOutputStream(), loadStoreParameter.getProtectionParameter(), jDKPKCS12StoreParameter.isUseDEREncoding());
                }
                KeyStore.ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
                if (protectionParameter == null) {
                    cArr = null;
                } else if (protectionParameter instanceof KeyStore.PasswordProtection) {
                    cArr = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
                } else {
                    throw new IllegalArgumentException("No support for protection parameter of type " + protectionParameter.getClass().getName());
                }
                doStore(pKCS12StoreParameter.getOutputStream(), cArr, pKCS12StoreParameter.isForDEREncoding());
                return;
            }
            throw new IllegalArgumentException("No support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
        throw new IllegalArgumentException("'param' arg cannot be null");
    }

    public void setRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    /* access modifiers changed from: protected */
    public PrivateKey unwrapKey(AlgorithmIdentifier algorithmIdentifier, byte[] bArr, char[] cArr, boolean z) {
        ASN1ObjectIdentifier algorithm = algorithmIdentifier.getAlgorithm();
        try {
            if (algorithm.on(PKCSObjectIdentifiers.pkcs_12PbeIds)) {
                PKCS12PBEParams instance = PKCS12PBEParams.getInstance(algorithmIdentifier.getParameters());
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(instance.getIV(), validateIterationCount(instance.getIterations()));
                Cipher createCipher = this.helper.createCipher(algorithm.getId());
                createCipher.init(4, new PKCS12Key(cArr, z), pBEParameterSpec);
                return (PrivateKey) createCipher.unwrap(bArr, "", 2);
            } else if (algorithm.equals(PKCSObjectIdentifiers.id_PBES2)) {
                return (PrivateKey) createCipher(4, cArr, algorithmIdentifier).unwrap(bArr, "", 2);
            } else {
                throw new IOException("exception unwrapping private key - cannot recognise: " + algorithm);
            }
        } catch (Exception e) {
            throw new IOException("exception unwrapping private key - " + e.toString());
        }
    }

    /* access modifiers changed from: protected */
    public byte[] wrapKey(String str, Key key, PKCS12PBEParams pKCS12PBEParams, char[] cArr) {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
        try {
            SecretKeyFactory createSecretKeyFactory = this.helper.createSecretKeyFactory(str);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(pKCS12PBEParams.getIV(), pKCS12PBEParams.getIterations().intValue());
            Cipher createCipher = this.helper.createCipher(str);
            createCipher.init(3, createSecretKeyFactory.generateSecret(pBEKeySpec), pBEParameterSpec);
            return createCipher.wrap(key);
        } catch (Exception e) {
            throw new IOException("exception encrypting data - " + e.toString());
        }
    }
}
