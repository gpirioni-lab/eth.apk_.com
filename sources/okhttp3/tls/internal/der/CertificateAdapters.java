package okhttp3.tls.internal.der;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Reflection;
import okhttp3.tls.internal.der.DerAdapter;
import okio.ByteString;

/* compiled from: CertificateAdapters.kt */
public final class CertificateAdapters {
    public static final CertificateAdapters INSTANCE = new CertificateAdapters();
    private static final BasicDerAdapter<AlgorithmIdentifier> algorithmIdentifier;
    private static final DerAdapter<Object> algorithmParameters;
    private static final BasicDerAdapter<AttributeTypeAndValue> attributeTypeAndValue;
    /* access modifiers changed from: private */
    public static final BasicDerAdapter<BasicConstraints> basicConstraints;
    private static final BasicDerAdapter<Certificate> certificate;
    private static final BasicDerAdapter<Extension> extension;
    private static final BasicDerAdapter<Object> extensionValue;
    private static final DerAdapter<Pair> generalName;
    private static final BasicDerAdapter<String> generalNameDnsName;
    private static final BasicDerAdapter<ByteString> generalNameIpAddress;
    private static final DerAdapter<Pair> name;
    private static final BasicDerAdapter<PrivateKeyInfo> privateKeyInfo;
    private static final BasicDerAdapter<List<List<AttributeTypeAndValue>>> rdnSequence;
    /* access modifiers changed from: private */
    public static final BasicDerAdapter<List<Pair>> subjectAlternativeName;
    private static final BasicDerAdapter<SubjectPublicKeyInfo> subjectPublicKeyInfo;
    private static final BasicDerAdapter<TbsCertificate> tbsCertificate;
    private static final DerAdapter<Long> time;
    private static final BasicDerAdapter<Validity> validity;

    private CertificateAdapters() {
    }

    static {
        CertificateAdapters$time$1 certificateAdapters$time$1 = new CertificateAdapters$time$1();
        time = certificateAdapters$time$1;
        Adapters adapters = Adapters.INSTANCE;
        BasicDerAdapter<Validity> sequence = adapters.sequence("Validity", new DerAdapter[]{certificateAdapters$time$1, certificateAdapters$time$1}, CertificateAdapters$validity$1.INSTANCE, CertificateAdapters$validity$2.INSTANCE);
        validity = sequence;
        DerAdapter<Object> usingTypeHint = adapters.usingTypeHint(CertificateAdapters$algorithmParameters$1.INSTANCE);
        algorithmParameters = usingTypeHint;
        BasicDerAdapter<AlgorithmIdentifier> sequence2 = adapters.sequence("AlgorithmIdentifier", new DerAdapter[]{adapters.getOBJECT_IDENTIFIER().asTypeHint(), usingTypeHint}, CertificateAdapters$algorithmIdentifier$1.INSTANCE, CertificateAdapters$algorithmIdentifier$2.INSTANCE);
        algorithmIdentifier = sequence2;
        BasicDerAdapter<Boolean> basicDerAdapter = adapters.getBOOLEAN();
        Boolean bool = Boolean.FALSE;
        basicConstraints = adapters.sequence("BasicConstraints", new DerAdapter[]{basicDerAdapter.optional(bool), BasicDerAdapter.optional$default(adapters.getINTEGER_AS_LONG(), (Object) null, 1, (Object) null)}, CertificateAdapters$basicConstraints$1.INSTANCE, CertificateAdapters$basicConstraints$2.INSTANCE);
        BasicDerAdapter<String> withTag$default = BasicDerAdapter.withTag$default(adapters.getIA5_STRING(), 0, 2, 1, (Object) null);
        generalNameDnsName = withTag$default;
        BasicDerAdapter<ByteString> withTag$default2 = BasicDerAdapter.withTag$default(adapters.getOCTET_STRING(), 0, 7, 1, (Object) null);
        generalNameIpAddress = withTag$default2;
        DerAdapter<Pair> choice = adapters.choice(withTag$default, withTag$default2, adapters.getANY_VALUE());
        generalName = choice;
        subjectAlternativeName = DerAdapter.DefaultImpls.asSequenceOf$default(choice, (String) null, 0, 0, 7, (Object) null);
        BasicDerAdapter<Object> withExplicitBox = adapters.usingTypeHint(CertificateAdapters$extensionValue$1.INSTANCE).withExplicitBox(adapters.getOCTET_STRING().getTagClass(), adapters.getOCTET_STRING().getTag(), bool);
        extensionValue = withExplicitBox;
        BasicDerAdapter<Extension> sequence3 = adapters.sequence("Extension", new DerAdapter[]{adapters.getOBJECT_IDENTIFIER().asTypeHint(), adapters.getBOOLEAN().optional(bool), withExplicitBox}, CertificateAdapters$extension$1.INSTANCE, CertificateAdapters$extension$2.INSTANCE);
        extension = sequence3;
        BasicDerAdapter<AttributeTypeAndValue> sequence4 = adapters.sequence("AttributeTypeAndValue", new DerAdapter[]{adapters.getOBJECT_IDENTIFIER(), Adapters.any$default(adapters, new Pair[]{TuplesKt.to(Reflection.getOrCreateKotlinClass(String.class), adapters.getUTF8_STRING()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Void.class), adapters.getPRINTABLE_STRING()), TuplesKt.to(Reflection.getOrCreateKotlinClass(AnyValue.class), adapters.getANY_VALUE())}, false, (Object) null, 6, (Object) null)}, CertificateAdapters$attributeTypeAndValue$1.INSTANCE, CertificateAdapters$attributeTypeAndValue$2.INSTANCE);
        attributeTypeAndValue = sequence4;
        BasicDerAdapter<List<List<AttributeTypeAndValue>>> asSequenceOf$default = DerAdapter.DefaultImpls.asSequenceOf$default(sequence4.asSetOf(), (String) null, 0, 0, 7, (Object) null);
        rdnSequence = asSequenceOf$default;
        DerAdapter<Pair> choice2 = adapters.choice(asSequenceOf$default);
        name = choice2;
        BasicDerAdapter<SubjectPublicKeyInfo> sequence5 = adapters.sequence("SubjectPublicKeyInfo", new DerAdapter[]{sequence2, adapters.getBIT_STRING()}, CertificateAdapters$subjectPublicKeyInfo$1.INSTANCE, CertificateAdapters$subjectPublicKeyInfo$2.INSTANCE);
        subjectPublicKeyInfo = sequence5;
        BasicDerAdapter<TbsCertificate> sequence6 = adapters.sequence("TBSCertificate", new DerAdapter[]{DerAdapter.DefaultImpls.withExplicitBox$default(adapters.getINTEGER_AS_LONG(), 0, 0, (Boolean) null, 5, (Object) null).optional(0L), adapters.getINTEGER_AS_BIG_INTEGER(), sequence2, choice2, sequence, choice2, sequence5, BasicDerAdapter.optional$default(BasicDerAdapter.withTag$default(adapters.getBIT_STRING(), 0, 1, 1, (Object) null), (Object) null, 1, (Object) null), BasicDerAdapter.optional$default(BasicDerAdapter.withTag$default(adapters.getBIT_STRING(), 0, 2, 1, (Object) null), (Object) null, 1, (Object) null), DerAdapter.DefaultImpls.withExplicitBox$default(DerAdapter.DefaultImpls.asSequenceOf$default(sequence3, (String) null, 0, 0, 7, (Object) null), 0, 3, (Boolean) null, 5, (Object) null).optional(CollectionsKt__CollectionsKt.emptyList())}, CertificateAdapters$tbsCertificate$1.INSTANCE, CertificateAdapters$tbsCertificate$2.INSTANCE);
        tbsCertificate = sequence6;
        certificate = adapters.sequence("Certificate", new DerAdapter[]{sequence6, sequence2, adapters.getBIT_STRING()}, CertificateAdapters$certificate$1.INSTANCE, CertificateAdapters$certificate$2.INSTANCE);
        privateKeyInfo = adapters.sequence("PrivateKeyInfo", new DerAdapter[]{adapters.getINTEGER_AS_LONG(), sequence2, adapters.getOCTET_STRING()}, CertificateAdapters$privateKeyInfo$1.INSTANCE, CertificateAdapters$privateKeyInfo$2.INSTANCE);
    }

    public final DerAdapter<Long> getTime$okhttp_tls() {
        return time;
    }

    public final BasicDerAdapter<AlgorithmIdentifier> getAlgorithmIdentifier$okhttp_tls() {
        return algorithmIdentifier;
    }

    public final BasicDerAdapter<String> getGeneralNameDnsName$okhttp_tls() {
        return generalNameDnsName;
    }

    public final BasicDerAdapter<ByteString> getGeneralNameIpAddress$okhttp_tls() {
        return generalNameIpAddress;
    }

    public final DerAdapter<Pair> getGeneralName$okhttp_tls() {
        return generalName;
    }

    public final BasicDerAdapter<Extension> getExtension$okhttp_tls() {
        return extension;
    }

    public final BasicDerAdapter<List<List<AttributeTypeAndValue>>> getRdnSequence$okhttp_tls() {
        return rdnSequence;
    }

    public final DerAdapter<Pair> getName$okhttp_tls() {
        return name;
    }

    public final BasicDerAdapter<SubjectPublicKeyInfo> getSubjectPublicKeyInfo$okhttp_tls() {
        return subjectPublicKeyInfo;
    }

    public final BasicDerAdapter<TbsCertificate> getTbsCertificate$okhttp_tls() {
        return tbsCertificate;
    }

    public final BasicDerAdapter<Certificate> getCertificate$okhttp_tls() {
        return certificate;
    }

    public final BasicDerAdapter<PrivateKeyInfo> getPrivateKeyInfo$okhttp_tls() {
        return privateKeyInfo;
    }
}
