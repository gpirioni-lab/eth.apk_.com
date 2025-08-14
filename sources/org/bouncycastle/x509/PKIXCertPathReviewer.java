package org.bouncycastle.x509;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.PolicyNode;
import java.security.cert.TrustAnchor;
import java.security.cert.X509CRL;
import java.security.cert.X509CertSelector;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.x509.AccessDescription;
import org.bouncycastle.asn1.x509.AuthorityInformationAccess;
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier;
import org.bouncycastle.asn1.x509.BasicConstraints;
import org.bouncycastle.asn1.x509.CRLDistPoint;
import org.bouncycastle.asn1.x509.DistributionPoint;
import org.bouncycastle.asn1.x509.DistributionPointName;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.GeneralSubtree;
import org.bouncycastle.asn1.x509.NameConstraints;
import org.bouncycastle.asn1.x509.qualified.ETSIQCObjectIdentifiers;
import org.bouncycastle.asn1.x509.qualified.MonetaryValue;
import org.bouncycastle.asn1.x509.qualified.QCStatement;
import org.bouncycastle.asn1.x509.qualified.RFC3739QCObjectIdentifiers;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.filter.TrustedInput;
import org.bouncycastle.i18n.filter.UntrustedInput;
import org.bouncycastle.jce.provider.AnnotatedException;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.PKIXNameConstraintValidator;
import org.bouncycastle.jce.provider.PKIXNameConstraintValidatorException;
import org.bouncycastle.util.Integers;

public class PKIXCertPathReviewer extends CertPathValidatorUtilities {
    private static final String AUTH_INFO_ACCESS = Extension.authorityInfoAccess.getId();
    private static final String CRL_DIST_POINTS = Extension.cRLDistributionPoints.getId();
    private static final String QC_STATEMENT = Extension.qCStatements.getId();
    private static final String RESOURCE_NAME = "org.bouncycastle.x509.CertPathReviewerMessages";
    protected CertPath certPath;
    protected List certs;
    protected List[] errors;
    private boolean initialized;
    protected int n;
    protected List[] notifications;
    protected PKIXParameters pkixParams;
    protected PolicyNode policyTree;
    protected PublicKey subjectPublicKey;
    protected TrustAnchor trustAnchor;
    protected Date validDate;

    public PKIXCertPathReviewer() {
    }

    public PKIXCertPathReviewer(CertPath certPath2, PKIXParameters pKIXParameters) {
        init(certPath2, pKIXParameters);
    }

    private String IPtoString(byte[] bArr) {
        try {
            return InetAddress.getByAddress(bArr).getHostAddress();
        } catch (Exception unused) {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i != bArr.length; i++) {
                stringBuffer.append(Integer.toHexString(bArr[i] & 255));
                stringBuffer.append(' ');
            }
            return stringBuffer.toString();
        }
    }

    private void checkCriticalExtensions() {
        int size;
        List<PKIXCertPathChecker> certPathCheckers = this.pkixParams.getCertPathCheckers();
        for (PKIXCertPathChecker init : certPathCheckers) {
            try {
                init.init(false);
            } catch (CertPathValidatorException e) {
                throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.certPathCheckerError", new Object[]{e.getMessage(), e, e.getClass().getName()}), e);
            } catch (CertPathValidatorException e2) {
                throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.criticalExtensionError", new Object[]{e2.getMessage(), e2, e2.getClass().getName()}), e2.getCause(), this.certPath, size);
            } catch (CertPathReviewerException e3) {
                addError(e3.getErrorMessage(), e3.getIndex());
                return;
            }
        }
        size = this.certs.size() - 1;
        while (size >= 0) {
            X509Certificate x509Certificate = (X509Certificate) this.certs.get(size);
            Set<String> criticalExtensionOIDs = x509Certificate.getCriticalExtensionOIDs();
            if (criticalExtensionOIDs != null) {
                if (!criticalExtensionOIDs.isEmpty()) {
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.KEY_USAGE);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.CERTIFICATE_POLICIES);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.POLICY_MAPPINGS);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.INHIBIT_ANY_POLICY);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.ISSUING_DISTRIBUTION_POINT);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.DELTA_CRL_INDICATOR);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.POLICY_CONSTRAINTS);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.BASIC_CONSTRAINTS);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.SUBJECT_ALTERNATIVE_NAME);
                    criticalExtensionOIDs.remove(CertPathValidatorUtilities.NAME_CONSTRAINTS);
                    String str = QC_STATEMENT;
                    if (criticalExtensionOIDs.contains(str) && processQcStatements(x509Certificate, size)) {
                        criticalExtensionOIDs.remove(str);
                    }
                    for (PKIXCertPathChecker check : certPathCheckers) {
                        check.check(x509Certificate, criticalExtensionOIDs);
                    }
                    if (!criticalExtensionOIDs.isEmpty()) {
                        for (String aSN1ObjectIdentifier : criticalExtensionOIDs) {
                            addError(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.unknownCriticalExt", new Object[]{new ASN1ObjectIdentifier(aSN1ObjectIdentifier)}), size);
                        }
                    }
                }
            }
            size--;
        }
    }

    private void checkNameConstraints() {
        GeneralName instance;
        PKIXNameConstraintValidator pKIXNameConstraintValidator = new PKIXNameConstraintValidator();
        for (int size = this.certs.size() - 1; size > 0; size--) {
            X509Certificate x509Certificate = (X509Certificate) this.certs.get(size);
            if (!CertPathValidatorUtilities.isSelfIssued(x509Certificate)) {
                X500Principal subjectPrincipal = CertPathValidatorUtilities.getSubjectPrincipal(x509Certificate);
                try {
                    ASN1Sequence aSN1Sequence = (ASN1Sequence) new ASN1InputStream((InputStream) new ByteArrayInputStream(subjectPrincipal.getEncoded())).readObject();
                    pKIXNameConstraintValidator.checkPermittedDN(aSN1Sequence);
                    pKIXNameConstraintValidator.checkExcludedDN(aSN1Sequence);
                    ASN1Sequence aSN1Sequence2 = (ASN1Sequence) CertPathValidatorUtilities.getExtensionValue(x509Certificate, CertPathValidatorUtilities.SUBJECT_ALTERNATIVE_NAME);
                    if (aSN1Sequence2 != null) {
                        for (int i = 0; i < aSN1Sequence2.size(); i++) {
                            instance = GeneralName.getInstance(aSN1Sequence2.getObjectAt(i));
                            pKIXNameConstraintValidator.checkPermitted(instance);
                            pKIXNameConstraintValidator.checkExcluded(instance);
                        }
                    }
                } catch (AnnotatedException e) {
                    throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.ncExtError"), e, this.certPath, size);
                } catch (IOException e2) {
                    throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.ncSubjectNameError", new Object[]{new UntrustedInput(subjectPrincipal)}), e2, this.certPath, size);
                } catch (PKIXNameConstraintValidatorException e3) {
                    throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.notPermittedDN", new Object[]{new UntrustedInput(subjectPrincipal.getName())}), e3, this.certPath, size);
                } catch (PKIXNameConstraintValidatorException e4) {
                    throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.excludedDN", new Object[]{new UntrustedInput(subjectPrincipal.getName())}), e4, this.certPath, size);
                } catch (AnnotatedException e5) {
                    throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.subjAltNameExtError"), e5, this.certPath, size);
                } catch (PKIXNameConstraintValidatorException e6) {
                    throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.notPermittedEmail", new Object[]{new UntrustedInput(instance)}), e6, this.certPath, size);
                } catch (CertPathReviewerException e7) {
                    addError(e7.getErrorMessage(), e7.getIndex());
                    return;
                }
            }
            ASN1Sequence aSN1Sequence3 = (ASN1Sequence) CertPathValidatorUtilities.getExtensionValue(x509Certificate, CertPathValidatorUtilities.NAME_CONSTRAINTS);
            if (aSN1Sequence3 != null) {
                NameConstraints instance2 = NameConstraints.getInstance(aSN1Sequence3);
                GeneralSubtree[] permittedSubtrees = instance2.getPermittedSubtrees();
                if (permittedSubtrees != null) {
                    pKIXNameConstraintValidator.intersectPermittedSubtree(permittedSubtrees);
                }
                GeneralSubtree[] excludedSubtrees = instance2.getExcludedSubtrees();
                if (excludedSubtrees != null) {
                    for (int i2 = 0; i2 != excludedSubtrees.length; i2++) {
                        pKIXNameConstraintValidator.addExcludedSubtree(excludedSubtrees[i2]);
                    }
                }
            }
        }
    }

    private void checkPathLength() {
        BasicConstraints basicConstraints;
        BigInteger pathLenConstraint;
        int intValue;
        int i = this.n;
        int i2 = 0;
        for (int size = this.certs.size() - 1; size > 0; size--) {
            X509Certificate x509Certificate = (X509Certificate) this.certs.get(size);
            if (!CertPathValidatorUtilities.isSelfIssued(x509Certificate)) {
                if (i <= 0) {
                    addError(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.pathLengthExtended"));
                }
                i--;
                i2++;
            }
            try {
                basicConstraints = BasicConstraints.getInstance(CertPathValidatorUtilities.getExtensionValue(x509Certificate, CertPathValidatorUtilities.BASIC_CONSTRAINTS));
            } catch (AnnotatedException unused) {
                addError(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.processLengthConstError"), size);
                basicConstraints = null;
            }
            if (!(basicConstraints == null || (pathLenConstraint = basicConstraints.getPathLenConstraint()) == null || (intValue = pathLenConstraint.intValue()) >= i)) {
                i = intValue;
            }
        }
        addNotification(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.totalPathLength", new Object[]{Integers.valueOf(i2)}));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0409, code lost:
        throw new org.bouncycastle.x509.CertPathReviewerException(new org.bouncycastle.i18n.ErrorBundle(RESOURCE_NAME, "CertPathReviewer.policyInhibitExtError"), r1.certPath, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        r0 = org.bouncycastle.x509.CertPathValidatorUtilities.getQualifierSet(r2.getPolicyQualifiers());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:?, code lost:
        r2 = r5[r4 - 1];
        r30 = r13;
        r15 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0166, code lost:
        if (r15 >= r2.size()) goto L_0x01fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0168, code lost:
        r13 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r2.get(r15);
        r31 = r13.getExpectedPolicies().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x017a, code lost:
        if (r31.hasNext() == false) goto L_0x01f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x017c, code lost:
        r32 = r2;
        r2 = r31.next();
        r33 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0186, code lost:
        if ((r2 instanceof java.lang.String) == false) goto L_0x018b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0188, code lost:
        r2 = (java.lang.String) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x018d, code lost:
        if ((r2 instanceof org.bouncycastle.asn1.ASN1ObjectIdentifier) == false) goto L_0x01ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x018f, code lost:
        r2 = ((org.bouncycastle.asn1.ASN1ObjectIdentifier) r2).getId();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0195, code lost:
        r10 = r13.getChildren();
        r17 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x019f, code lost:
        if (r10.hasNext() == false) goto L_0x01b8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x01a1, code lost:
        r19 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x01b1, code lost:
        if (r2.equals(((org.bouncycastle.jce.provider.PKIXPolicyNode) r10.next()).getValidPolicy()) == false) goto L_0x01b5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01b3, code lost:
        r17 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01b5, code lost:
        r10 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b8, code lost:
        if (r17 != false) goto L_0x01e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01ba, code lost:
        r10 = new java.util.HashSet();
        r10.add(r2);
        r34 = r11;
        r17 = new org.bouncycastle.jce.provider.PKIXPolicyNode(new java.util.ArrayList(), r4, r10, r13, r0, r2, false);
        r13.addChild(r17);
        r5[r4].add(r17);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01e5, code lost:
        r34 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01e7, code lost:
        r2 = r32;
        r10 = r33;
        r11 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01ee, code lost:
        r2 = r32;
        r10 = r33;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01f3, code lost:
        r32 = r2;
        r33 = r10;
        r34 = r11;
        r15 = r15 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01fd, code lost:
        r33 = r10;
        r34 = r11;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:213:0x03fb */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0216 A[Catch:{ AnnotatedException -> 0x05fa, AnnotatedException -> 0x043f, AnnotatedException -> 0x0419, AnnotatedException -> 0x040a, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x0607 }] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x023f A[Catch:{ AnnotatedException -> 0x05fa, AnnotatedException -> 0x043f, AnnotatedException -> 0x0419, AnnotatedException -> 0x040a, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x0607 }] */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x012b A[EDGE_INSN: B:350:0x012b->B:62:0x012b ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0120 A[Catch:{ AnnotatedException -> 0x05fa, AnnotatedException -> 0x043f, AnnotatedException -> 0x0419, AnnotatedException -> 0x040a, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x0607 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x013d A[Catch:{ AnnotatedException -> 0x05fa, AnnotatedException -> 0x043f, AnnotatedException -> 0x0419, AnnotatedException -> 0x040a, AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353, CertPathValidatorException -> 0x0202, CertPathValidatorException -> 0x00e0, CertPathReviewerException -> 0x0607 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void checkPolicy() {
        /*
            r35 = this;
            r1 = r35
            java.lang.String r2 = "CertPathReviewer.policyExtError"
            java.security.cert.PKIXParameters r0 = r1.pkixParams
            java.util.Set r0 = r0.getInitialPolicies()
            int r3 = r1.n
            r4 = 1
            int r3 = r3 + r4
            java.util.ArrayList[] r5 = new java.util.ArrayList[r3]
            r6 = 0
            r7 = r6
        L_0x0012:
            if (r7 >= r3) goto L_0x001e
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r5[r7] = r8
            int r7 = r7 + 1
            goto L_0x0012
        L_0x001e:
            java.util.HashSet r11 = new java.util.HashSet
            r11.<init>()
            java.lang.String r7 = "2.5.29.32.0"
            r11.add(r7)
            org.bouncycastle.jce.provider.PKIXPolicyNode r15 = new org.bouncycastle.jce.provider.PKIXPolicyNode
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 0
            r12 = 0
            java.util.HashSet r13 = new java.util.HashSet
            r13.<init>()
            java.lang.String r14 = "2.5.29.32.0"
            r16 = 0
            r8 = r15
            r4 = r15
            r15 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r8 = r5[r6]
            r8.add(r4)
            java.security.cert.PKIXParameters r8 = r1.pkixParams
            boolean r8 = r8.isExplicitPolicyRequired()
            if (r8 == 0) goto L_0x0051
            r8 = r6
            r9 = 1
            goto L_0x0055
        L_0x0051:
            int r8 = r1.n
            r9 = 1
            int r8 = r8 + r9
        L_0x0055:
            java.security.cert.PKIXParameters r10 = r1.pkixParams
            boolean r10 = r10.isAnyPolicyInhibited()
            if (r10 == 0) goto L_0x005f
            r10 = r6
            goto L_0x0062
        L_0x005f:
            int r10 = r1.n
            int r10 = r10 + r9
        L_0x0062:
            java.security.cert.PKIXParameters r11 = r1.pkixParams
            boolean r11 = r11.isPolicyMappingInhibited()
            if (r11 == 0) goto L_0x006c
            r11 = r6
            goto L_0x006f
        L_0x006c:
            int r11 = r1.n
            int r11 = r11 + r9
        L_0x006f:
            java.util.List r12 = r1.certs     // Catch:{ CertPathReviewerException -> 0x0607 }
            int r12 = r12.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            int r12 = r12 - r9
            r15 = r4
            r4 = 0
            r13 = 0
        L_0x0079:
            java.lang.String r14 = "CertPathReviewer.policyConstExtError"
            java.lang.String r9 = "org.bouncycastle.x509.CertPathReviewerMessages"
            if (r12 < 0) goto L_0x044e
            int r4 = r1.n     // Catch:{ CertPathReviewerException -> 0x0607 }
            int r4 = r4 - r12
            java.util.List r6 = r1.certs     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.Object r6 = r6.get(r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6     // Catch:{ CertPathReviewerException -> 0x0607 }
            r25 = r3
            java.lang.String r3 = org.bouncycastle.x509.CertPathValidatorUtilities.CERTIFICATE_POLICIES     // Catch:{ AnnotatedException -> 0x043f }
            org.bouncycastle.asn1.ASN1Primitive r3 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r6, r3)     // Catch:{ AnnotatedException -> 0x043f }
            org.bouncycastle.asn1.ASN1Sequence r3 = (org.bouncycastle.asn1.ASN1Sequence) r3     // Catch:{ AnnotatedException -> 0x043f }
            r26 = r14
            java.lang.String r14 = "CertPathReviewer.policyQualifierError"
            if (r3 == 0) goto L_0x025d
            if (r15 == 0) goto L_0x025d
            java.util.Enumeration r17 = r3.getObjects()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r27 = r0
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x00a7:
            boolean r18 = r17.hasMoreElements()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r18 == 0) goto L_0x00f3
            java.lang.Object r18 = r17.nextElement()     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.x509.PolicyInformation r18 = org.bouncycastle.asn1.x509.PolicyInformation.getInstance(r18)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r28 = r15
            org.bouncycastle.asn1.ASN1ObjectIdentifier r15 = r18.getPolicyIdentifier()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r29 = r2
            java.lang.String r2 = r15.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.add(r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r2 = r15.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r2 = r7.equals(r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 != 0) goto L_0x00ee
            org.bouncycastle.asn1.ASN1Sequence r2 = r18.getPolicyQualifiers()     // Catch:{ CertPathValidatorException -> 0x00e0 }
            java.util.Set r2 = org.bouncycastle.x509.CertPathValidatorUtilities.getQualifierSet(r2)     // Catch:{ CertPathValidatorException -> 0x00e0 }
            boolean r18 = org.bouncycastle.x509.CertPathValidatorUtilities.processCertD1i(r4, r5, r15, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r18 != 0) goto L_0x00ee
            org.bouncycastle.x509.CertPathValidatorUtilities.processCertD1ii(r4, r5, r15, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x00ee
        L_0x00e0:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r9, r14)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r4 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x00ee:
            r15 = r28
            r2 = r29
            goto L_0x00a7
        L_0x00f3:
            r29 = r2
            r28 = r15
            if (r13 == 0) goto L_0x011d
            boolean r2 = r13.contains(r7)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 == 0) goto L_0x0100
            goto L_0x011d
        L_0x0100:
            java.util.Iterator r2 = r13.iterator()     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r13.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0109:
            boolean r15 = r2.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r15 == 0) goto L_0x011e
            java.lang.Object r15 = r2.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r17 = r0.contains(r15)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r17 == 0) goto L_0x0109
            r13.add(r15)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x0109
        L_0x011d:
            r13 = r0
        L_0x011e:
            if (r10 > 0) goto L_0x0133
            int r0 = r1.n     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r4 >= r0) goto L_0x012b
            boolean r0 = org.bouncycastle.x509.CertPathValidatorUtilities.isSelfIssued(r6)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r0 == 0) goto L_0x012b
            goto L_0x0133
        L_0x012b:
            r33 = r10
            r34 = r11
            r30 = r13
            goto L_0x0210
        L_0x0133:
            java.util.Enumeration r0 = r3.getObjects()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0137:
            boolean r2 = r0.hasMoreElements()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 == 0) goto L_0x012b
            java.lang.Object r2 = r0.nextElement()     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.x509.PolicyInformation r2 = org.bouncycastle.asn1.x509.PolicyInformation.getInstance(r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r15 = r2.getPolicyIdentifier()     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r15 = r15.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r15 = r7.equals(r15)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r15 == 0) goto L_0x0137
            org.bouncycastle.asn1.ASN1Sequence r0 = r2.getPolicyQualifiers()     // Catch:{ CertPathValidatorException -> 0x0202 }
            java.util.Set r0 = org.bouncycastle.x509.CertPathValidatorUtilities.getQualifierSet(r0)     // Catch:{ CertPathValidatorException -> 0x0202 }
            int r2 = r4 + -1
            r2 = r5[r2]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r30 = r13
            r15 = 0
        L_0x0162:
            int r13 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r15 >= r13) goto L_0x01fd
            java.lang.Object r13 = r2.get(r15)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r13 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r13     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.Set r17 = r13.getExpectedPolicies()     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.Iterator r31 = r17.iterator()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0176:
            boolean r17 = r31.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r17 == 0) goto L_0x01f3
            r32 = r2
            java.lang.Object r2 = r31.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r33 = r10
            boolean r10 = r2 instanceof java.lang.String     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 == 0) goto L_0x018b
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x0195
        L_0x018b:
            boolean r10 = r2 instanceof org.bouncycastle.asn1.ASN1ObjectIdentifier     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 == 0) goto L_0x01ee
            org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r2     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r2 = r2.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0195:
            java.util.Iterator r10 = r13.getChildren()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r17 = 0
        L_0x019b:
            boolean r18 = r10.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r18 == 0) goto L_0x01b8
            java.lang.Object r18 = r10.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r18 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r18     // Catch:{ CertPathReviewerException -> 0x0607 }
            r19 = r10
            java.lang.String r10 = r18.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r10 = r2.equals(r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 == 0) goto L_0x01b5
            r17 = 1
        L_0x01b5:
            r10 = r19
            goto L_0x019b
        L_0x01b8:
            if (r17 != 0) goto L_0x01e5
            java.util.HashSet r10 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r10.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r10.add(r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r34 = r11
            org.bouncycastle.jce.provider.PKIXPolicyNode r11 = new org.bouncycastle.jce.provider.PKIXPolicyNode     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.ArrayList r18 = new java.util.ArrayList     // Catch:{ CertPathReviewerException -> 0x0607 }
            r18.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r24 = 0
            r17 = r11
            r19 = r4
            r20 = r10
            r21 = r13
            r22 = r0
            r23 = r2
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r13.addChild(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2 = r5[r4]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.add(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x01e7
        L_0x01e5:
            r34 = r11
        L_0x01e7:
            r2 = r32
            r10 = r33
            r11 = r34
            goto L_0x0176
        L_0x01ee:
            r2 = r32
            r10 = r33
            goto L_0x0176
        L_0x01f3:
            r32 = r2
            r33 = r10
            r34 = r11
            int r15 = r15 + 1
            goto L_0x0162
        L_0x01fd:
            r33 = r10
            r34 = r11
            goto L_0x0210
        L_0x0202:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r9, r14)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r4 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0210:
            int r0 = r4 + -1
            r15 = r28
        L_0x0214:
            if (r0 < 0) goto L_0x0239
            r2 = r5[r0]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r10 = 0
        L_0x0219:
            int r11 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 >= r11) goto L_0x0236
            java.lang.Object r11 = r2.get(r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r11 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r11     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r13 = r11.hasChildren()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r13 != 0) goto L_0x0233
            org.bouncycastle.jce.provider.PKIXPolicyNode r11 = org.bouncycastle.x509.CertPathValidatorUtilities.removePolicyNode(r15, r5, r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r15 = r11
            if (r11 != 0) goto L_0x0233
            goto L_0x0236
        L_0x0233:
            int r10 = r10 + 1
            goto L_0x0219
        L_0x0236:
            int r0 = r0 + -1
            goto L_0x0214
        L_0x0239:
            java.util.Set r0 = r6.getCriticalExtensionOIDs()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r0 == 0) goto L_0x025a
            java.lang.String r2 = org.bouncycastle.x509.CertPathValidatorUtilities.CERTIFICATE_POLICIES     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r0 = r0.contains(r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2 = r5[r4]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r10 = 0
        L_0x0248:
            int r11 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 >= r11) goto L_0x025a
            java.lang.Object r11 = r2.get(r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r11 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r11     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11.setCritical(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            int r10 = r10 + 1
            goto L_0x0248
        L_0x025a:
            r13 = r30
            goto L_0x0269
        L_0x025d:
            r27 = r0
            r29 = r2
            r33 = r10
            r34 = r11
            r28 = r15
            r15 = r28
        L_0x0269:
            if (r3 != 0) goto L_0x026c
            r15 = 0
        L_0x026c:
            if (r8 > 0) goto L_0x027e
            if (r15 == 0) goto L_0x0271
            goto L_0x027e
        L_0x0271:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r2 = "CertPathReviewer.noValidPolicyTree"
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x027e:
            int r0 = r1.n     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r4 == r0) goto L_0x0429
            java.lang.String r0 = org.bouncycastle.x509.CertPathValidatorUtilities.POLICY_MAPPINGS     // Catch:{ AnnotatedException -> 0x0419 }
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r6, r0)     // Catch:{ AnnotatedException -> 0x0419 }
            if (r0 == 0) goto L_0x02df
            r2 = r0
            org.bouncycastle.asn1.ASN1Sequence r2 = (org.bouncycastle.asn1.ASN1Sequence) r2     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3 = 0
        L_0x028e:
            int r10 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r3 >= r10) goto L_0x02df
            org.bouncycastle.asn1.ASN1Encodable r10 = r2.getObjectAt(r3)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1Sequence r10 = (org.bouncycastle.asn1.ASN1Sequence) r10     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11 = 0
            org.bouncycastle.asn1.ASN1Encodable r17 = r10.getObjectAt(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r17 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r17     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11 = 1
            org.bouncycastle.asn1.ASN1Encodable r10 = r10.getObjectAt(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r10 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r10     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r11 = r17.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r11 = r7.equals(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r17 = r2
            java.lang.String r2 = "CertPathReviewer.invalidPolicyMapping"
            if (r11 != 0) goto L_0x02d2
            java.lang.String r10 = r10.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r10 = r7.equals(r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 != 0) goto L_0x02c5
            int r3 = r3 + 1
            r2 = r17
            goto L_0x028e
        L_0x02c5:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x02d2:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x02df:
            if (r0 == 0) goto L_0x037e
            org.bouncycastle.asn1.ASN1Sequence r0 = (org.bouncycastle.asn1.ASN1Sequence) r0     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.HashSet r3 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r10 = 0
        L_0x02ee:
            int r11 = r0.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r10 >= r11) goto L_0x0339
            org.bouncycastle.asn1.ASN1Encodable r11 = r0.getObjectAt(r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1Sequence r11 = (org.bouncycastle.asn1.ASN1Sequence) r11     // Catch:{ CertPathReviewerException -> 0x0607 }
            r17 = r0
            r0 = 0
            org.bouncycastle.asn1.ASN1Encodable r18 = r11.getObjectAt(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r18 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r18     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r0 = r18.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r18 = r13
            r13 = 1
            org.bouncycastle.asn1.ASN1Encodable r11 = r11.getObjectAt(r13)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.asn1.ASN1ObjectIdentifier r11 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r11     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r11 = r11.getId()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r13 = r2.containsKey(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r13 != 0) goto L_0x0329
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r13.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r13.add(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.put(r0, r13)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.add(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x0332
        L_0x0329:
            java.lang.Object r0 = r2.get(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.util.Set r0 = (java.util.Set) r0     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.add(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0332:
            int r10 = r10 + 1
            r0 = r17
            r13 = r18
            goto L_0x02ee
        L_0x0339:
            r18 = r13
            java.util.Iterator r0 = r3.iterator()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x033f:
            boolean r3 = r0.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r3 == 0) goto L_0x0380
            java.lang.Object r3 = r0.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r34 <= 0) goto L_0x0373
            org.bouncycastle.x509.CertPathValidatorUtilities.prepareNextCertB1(r4, r5, r3, r2, r6)     // Catch:{ AnnotatedException -> 0x0362, CertPathValidatorException -> 0x0353 }
            r10 = r29
            goto L_0x037b
        L_0x0353:
            r0 = move-exception
            r2 = r0
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>(r9, r14)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r4 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>(r0, r2, r4, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0362:
            r0 = move-exception
            r2 = r0
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r10 = r29
            r0.<init>(r9, r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r4 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>(r0, r2, r4, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0373:
            r10 = r29
            if (r34 > 0) goto L_0x037b
            org.bouncycastle.jce.provider.PKIXPolicyNode r15 = org.bouncycastle.x509.CertPathValidatorUtilities.prepareNextCertB2(r4, r5, r3, r15)     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x037b:
            r29 = r10
            goto L_0x033f
        L_0x037e:
            r18 = r13
        L_0x0380:
            r10 = r29
            boolean r0 = org.bouncycastle.x509.CertPathValidatorUtilities.isSelfIssued(r6)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r0 != 0) goto L_0x039b
            if (r8 == 0) goto L_0x038c
            int r8 = r8 + -1
        L_0x038c:
            if (r34 == 0) goto L_0x0391
            int r11 = r34 + -1
            goto L_0x0393
        L_0x0391:
            r11 = r34
        L_0x0393:
            if (r33 == 0) goto L_0x0398
            int r0 = r33 + -1
            goto L_0x039f
        L_0x0398:
            r0 = r33
            goto L_0x039f
        L_0x039b:
            r0 = r33
            r11 = r34
        L_0x039f:
            java.lang.String r2 = org.bouncycastle.x509.CertPathValidatorUtilities.POLICY_CONSTRAINTS     // Catch:{ AnnotatedException -> 0x040a }
            org.bouncycastle.asn1.ASN1Primitive r2 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r6, r2)     // Catch:{ AnnotatedException -> 0x040a }
            org.bouncycastle.asn1.ASN1Sequence r2 = (org.bouncycastle.asn1.ASN1Sequence) r2     // Catch:{ AnnotatedException -> 0x040a }
            if (r2 == 0) goto L_0x03e5
            java.util.Enumeration r2 = r2.getObjects()     // Catch:{ AnnotatedException -> 0x040a }
        L_0x03ad:
            boolean r3 = r2.hasMoreElements()     // Catch:{ AnnotatedException -> 0x040a }
            if (r3 == 0) goto L_0x03e5
            java.lang.Object r3 = r2.nextElement()     // Catch:{ AnnotatedException -> 0x040a }
            org.bouncycastle.asn1.ASN1TaggedObject r3 = (org.bouncycastle.asn1.ASN1TaggedObject) r3     // Catch:{ AnnotatedException -> 0x040a }
            int r4 = r3.getTagNo()     // Catch:{ AnnotatedException -> 0x040a }
            if (r4 == 0) goto L_0x03d4
            r13 = 1
            if (r4 == r13) goto L_0x03c3
            goto L_0x03ad
        L_0x03c3:
            r4 = 0
            org.bouncycastle.asn1.ASN1Integer r3 = org.bouncycastle.asn1.ASN1Integer.getInstance(r3, r4)     // Catch:{ AnnotatedException -> 0x040a }
            java.math.BigInteger r3 = r3.getValue()     // Catch:{ AnnotatedException -> 0x040a }
            int r3 = r3.intValue()     // Catch:{ AnnotatedException -> 0x040a }
            if (r3 >= r11) goto L_0x03ad
            r11 = r3
            goto L_0x03ad
        L_0x03d4:
            r4 = 0
            org.bouncycastle.asn1.ASN1Integer r3 = org.bouncycastle.asn1.ASN1Integer.getInstance(r3, r4)     // Catch:{ AnnotatedException -> 0x040a }
            java.math.BigInteger r3 = r3.getValue()     // Catch:{ AnnotatedException -> 0x040a }
            int r3 = r3.intValue()     // Catch:{ AnnotatedException -> 0x040a }
            if (r3 >= r8) goto L_0x03ad
            r8 = r3
            goto L_0x03ad
        L_0x03e5:
            java.lang.String r2 = org.bouncycastle.x509.CertPathValidatorUtilities.INHIBIT_ANY_POLICY     // Catch:{ AnnotatedException -> 0x03fb }
            org.bouncycastle.asn1.ASN1Primitive r2 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r6, r2)     // Catch:{ AnnotatedException -> 0x03fb }
            org.bouncycastle.asn1.ASN1Integer r2 = (org.bouncycastle.asn1.ASN1Integer) r2     // Catch:{ AnnotatedException -> 0x03fb }
            if (r2 == 0) goto L_0x0431
            java.math.BigInteger r2 = r2.getValue()     // Catch:{ AnnotatedException -> 0x03fb }
            int r2 = r2.intValue()     // Catch:{ AnnotatedException -> 0x03fb }
            if (r2 >= r0) goto L_0x0431
            r0 = r2
            goto L_0x0431
        L_0x03fb:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r2 = "CertPathReviewer.policyInhibitExtError"
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x040a:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2 = r26
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0419:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r3 = "CertPathReviewer.policyMapExtError"
            r2.<init>(r9, r3)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r4 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0429:
            r18 = r13
            r10 = r29
            r0 = r33
            r11 = r34
        L_0x0431:
            int r12 = r12 + -1
            r4 = r6
            r2 = r10
            r13 = r18
            r3 = r25
            r6 = 0
            r10 = r0
            r0 = r27
            goto L_0x0079
        L_0x043f:
            r0 = move-exception
            r10 = r2
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r9, r10)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r4 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r3.<init>(r2, r0, r4, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r3     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x044e:
            r27 = r0
            r25 = r3
            r2 = r14
            r28 = r15
            boolean r0 = org.bouncycastle.x509.CertPathValidatorUtilities.isSelfIssued(r4)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r0 != 0) goto L_0x045f
            if (r8 <= 0) goto L_0x045f
            int r8 = r8 + -1
        L_0x045f:
            java.lang.String r0 = org.bouncycastle.x509.CertPathValidatorUtilities.POLICY_CONSTRAINTS     // Catch:{ AnnotatedException -> 0x05fa }
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r4, r0)     // Catch:{ AnnotatedException -> 0x05fa }
            org.bouncycastle.asn1.ASN1Sequence r0 = (org.bouncycastle.asn1.ASN1Sequence) r0     // Catch:{ AnnotatedException -> 0x05fa }
            if (r0 == 0) goto L_0x0496
            java.util.Enumeration r0 = r0.getObjects()     // Catch:{ AnnotatedException -> 0x05fa }
            r11 = r8
        L_0x046e:
            boolean r3 = r0.hasMoreElements()     // Catch:{ AnnotatedException -> 0x05fa }
            if (r3 == 0) goto L_0x0493
            java.lang.Object r3 = r0.nextElement()     // Catch:{ AnnotatedException -> 0x05fa }
            org.bouncycastle.asn1.ASN1TaggedObject r3 = (org.bouncycastle.asn1.ASN1TaggedObject) r3     // Catch:{ AnnotatedException -> 0x05fa }
            int r4 = r3.getTagNo()     // Catch:{ AnnotatedException -> 0x05fa }
            if (r4 == 0) goto L_0x0482
            r4 = 0
            goto L_0x046e
        L_0x0482:
            r4 = 0
            org.bouncycastle.asn1.ASN1Integer r3 = org.bouncycastle.asn1.ASN1Integer.getInstance(r3, r4)     // Catch:{ AnnotatedException -> 0x05fa }
            java.math.BigInteger r3 = r3.getValue()     // Catch:{ AnnotatedException -> 0x05fa }
            int r3 = r3.intValue()     // Catch:{ AnnotatedException -> 0x05fa }
            if (r3 != 0) goto L_0x046e
            r11 = r4
            goto L_0x046e
        L_0x0493:
            r4 = 0
            r8 = r11
            goto L_0x0497
        L_0x0496:
            r4 = 0
        L_0x0497:
            java.lang.String r0 = "CertPathReviewer.explicitPolicy"
            if (r28 != 0) goto L_0x04b3
            java.security.cert.PKIXParameters r2 = r1.pkixParams     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r2 = r2.isExplicitPolicyRequired()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 != 0) goto L_0x04a6
            r15 = 0
            goto L_0x05e8
        L_0x04a6:
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r9, r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r0 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>(r2, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r0     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x04b3:
            boolean r2 = org.bouncycastle.x509.CertPathValidatorUtilities.isAnyPolicy(r27)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 == 0) goto L_0x0554
            java.security.cert.PKIXParameters r2 = r1.pkixParams     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r2 = r2.isExplicitPolicyRequired()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 == 0) goto L_0x0550
            boolean r2 = r13.isEmpty()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 != 0) goto L_0x0543
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11 = r4
        L_0x04cd:
            r3 = r25
            if (r11 >= r3) goto L_0x0504
            r2 = r5[r11]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r6 = r4
        L_0x04d4:
            int r10 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r6 >= r10) goto L_0x04ff
            java.lang.Object r10 = r2.get(r6)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r10 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r10     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r12 = r10.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r12 = r7.equals(r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r12 == 0) goto L_0x04fc
            java.util.Iterator r10 = r10.getChildren()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x04ee:
            boolean r12 = r10.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r12 == 0) goto L_0x04fc
            java.lang.Object r12 = r10.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.add(r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x04ee
        L_0x04fc:
            int r6 = r6 + 1
            goto L_0x04d4
        L_0x04ff:
            int r11 = r11 + 1
            r25 = r3
            goto L_0x04cd
        L_0x0504:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0508:
            boolean r2 = r0.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 == 0) goto L_0x051c
            java.lang.Object r2 = r0.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r2 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r2     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r2 = r2.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r13.contains(r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x0508
        L_0x051c:
            int r0 = r1.n     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2 = 1
            int r0 = r0 - r2
            r15 = r28
        L_0x0522:
            if (r0 < 0) goto L_0x05e8
            r2 = r5[r0]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11 = r4
        L_0x0527:
            int r3 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r11 >= r3) goto L_0x0540
            java.lang.Object r3 = r2.get(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r3 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r3     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r6 = r3.hasChildren()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r6 != 0) goto L_0x053d
            org.bouncycastle.jce.provider.PKIXPolicyNode r15 = org.bouncycastle.x509.CertPathValidatorUtilities.removePolicyNode(r15, r5, r3)     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x053d:
            int r11 = r11 + 1
            goto L_0x0527
        L_0x0540:
            int r0 = r0 + -1
            goto L_0x0522
        L_0x0543:
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r9, r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r0 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>(r2, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r0     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0550:
            r15 = r28
            goto L_0x05e8
        L_0x0554:
            r3 = r25
            java.util.HashSet r0 = new java.util.HashSet     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11 = r4
        L_0x055c:
            if (r11 >= r3) goto L_0x059b
            r2 = r5[r11]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r6 = r4
        L_0x0561:
            int r10 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r6 >= r10) goto L_0x0598
            java.lang.Object r10 = r2.get(r6)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r10 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r10     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r12 = r10.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r12 = r7.equals(r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r12 == 0) goto L_0x0595
            java.util.Iterator r10 = r10.getChildren()     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x057b:
            boolean r12 = r10.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r12 == 0) goto L_0x0595
            java.lang.Object r12 = r10.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r12 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r12     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r13 = r12.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r13 = r7.equals(r13)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r13 != 0) goto L_0x057b
            r0.add(r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            goto L_0x057b
        L_0x0595:
            int r6 = r6 + 1
            goto L_0x0561
        L_0x0598:
            int r11 = r11 + 1
            goto L_0x055c
        L_0x059b:
            java.util.Iterator r0 = r0.iterator()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r15 = r28
        L_0x05a1:
            boolean r2 = r0.hasNext()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r2 == 0) goto L_0x05c1
            java.lang.Object r2 = r0.next()     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r2 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r2     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r3 = r2.getValidPolicy()     // Catch:{ CertPathReviewerException -> 0x0607 }
            r6 = r27
            boolean r3 = r6.contains(r3)     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r3 != 0) goto L_0x05be
            org.bouncycastle.jce.provider.PKIXPolicyNode r2 = org.bouncycastle.x509.CertPathValidatorUtilities.removePolicyNode(r15, r5, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            r15 = r2
        L_0x05be:
            r27 = r6
            goto L_0x05a1
        L_0x05c1:
            if (r15 == 0) goto L_0x05e8
            int r0 = r1.n     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2 = 1
            int r0 = r0 - r2
        L_0x05c7:
            if (r0 < 0) goto L_0x05e8
            r2 = r5[r0]     // Catch:{ CertPathReviewerException -> 0x0607 }
            r11 = r4
        L_0x05cc:
            int r3 = r2.size()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r11 >= r3) goto L_0x05e5
            java.lang.Object r3 = r2.get(r11)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.jce.provider.PKIXPolicyNode r3 = (org.bouncycastle.jce.provider.PKIXPolicyNode) r3     // Catch:{ CertPathReviewerException -> 0x0607 }
            boolean r6 = r3.hasChildren()     // Catch:{ CertPathReviewerException -> 0x0607 }
            if (r6 != 0) goto L_0x05e2
            org.bouncycastle.jce.provider.PKIXPolicyNode r15 = org.bouncycastle.x509.CertPathValidatorUtilities.removePolicyNode(r15, r5, r3)     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x05e2:
            int r11 = r11 + 1
            goto L_0x05cc
        L_0x05e5:
            int r0 = r0 + -1
            goto L_0x05c7
        L_0x05e8:
            if (r8 > 0) goto L_0x0613
            if (r15 == 0) goto L_0x05ed
            goto L_0x0613
        L_0x05ed:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.lang.String r2 = "CertPathReviewer.invalidPolicy"
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x05fa:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0607 }
            r0.<init>(r9, r2)     // Catch:{ CertPathReviewerException -> 0x0607 }
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException     // Catch:{ CertPathReviewerException -> 0x0607 }
            java.security.cert.CertPath r3 = r1.certPath     // Catch:{ CertPathReviewerException -> 0x0607 }
            r2.<init>(r0, r3, r12)     // Catch:{ CertPathReviewerException -> 0x0607 }
            throw r2     // Catch:{ CertPathReviewerException -> 0x0607 }
        L_0x0607:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = r0.getErrorMessage()
            int r0 = r0.getIndex()
            r1.addError(r2, r0)
        L_0x0613:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.PKIXCertPathReviewer.checkPolicy():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.security.cert.X509Certificate} */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x00c6, code lost:
        r0 = th;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x00bb */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02af A[LOOP:1: B:101:0x02a9->B:103:0x02af, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02d2 A[LOOP:2: B:105:0x02cc->B:107:0x02d2, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x031a  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x03a4  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c6 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:15:0x00b1] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x013e  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0163  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x026b A[SYNTHETIC, Splitter:B:86:0x026b] */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x028d A[Catch:{ AnnotatedException -> 0x0292 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void checkSignatures() {
        /*
            r26 = this;
            r10 = r26
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r1 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r2 = r10.validDate
            r1.<init>(r2)
            org.bouncycastle.i18n.filter.TrustedInput r2 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r3 = new java.util.Date
            r3.<init>()
            r2.<init>(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r11 = "org.bouncycastle.x509.CertPathReviewerMessages"
            java.lang.String r2 = "CertPathReviewer.certPathValidDate"
            r0.<init>((java.lang.String) r11, (java.lang.String) r2, (java.lang.Object[]) r1)
            r10.addNotification(r0)
            r12 = 0
            r13 = 1
            java.util.List r0 = r10.certs     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            int r1 = r0.size()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            int r1 = r1 - r13
            java.lang.Object r0 = r0.get(r1)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.security.cert.PKIXParameters r1 = r10.pkixParams     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.util.Set r1 = r1.getTrustAnchors()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.util.Collection r1 = r10.getTrustAnchors(r0, r1)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            int r2 = r1.size()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r3 = 2
            if (r2 <= r13) goto L_0x0065
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.lang.String r4 = "CertPathReviewer.conflictingTrustAnchors"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            int r1 = r1.size()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.lang.Integer r1 = org.bouncycastle.util.Integers.valueOf(r1)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r3[r12] = r1     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            org.bouncycastle.i18n.filter.UntrustedInput r1 = new org.bouncycastle.i18n.filter.UntrustedInput     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            javax.security.auth.x500.X500Principal r0 = r0.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r1.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r3[r13] = r1     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r2.<init>((java.lang.String) r11, (java.lang.String) r4, (java.lang.Object[]) r3)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r10.addError(r2)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            goto L_0x0092
        L_0x0065:
            boolean r2 = r1.isEmpty()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            if (r2 == 0) goto L_0x0094
            org.bouncycastle.i18n.ErrorBundle r1 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.lang.String r2 = "CertPathReviewer.noTrustAnchorFound"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            org.bouncycastle.i18n.filter.UntrustedInput r4 = new org.bouncycastle.i18n.filter.UntrustedInput     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            javax.security.auth.x500.X500Principal r0 = r0.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r4.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r3[r12] = r4     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.security.cert.PKIXParameters r0 = r10.pkixParams     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.util.Set r0 = r0.getTrustAnchors()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            int r0 = r0.size()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.lang.Integer r0 = org.bouncycastle.util.Integers.valueOf(r0)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r3[r13] = r0     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r1.<init>((java.lang.String) r11, (java.lang.String) r2, (java.lang.Object[]) r3)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            r10.addError(r1)     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
        L_0x0092:
            r1 = 0
            goto L_0x00f2
        L_0x0094:
            java.util.Iterator r1 = r1.iterator()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.lang.Object r1 = r1.next()     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.security.cert.TrustAnchor r1 = (java.security.cert.TrustAnchor) r1     // Catch:{ CertPathReviewerException -> 0x00e9, all -> 0x00ca }
            java.security.cert.X509Certificate r2 = r1.getTrustedCert()     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
            if (r2 == 0) goto L_0x00ad
            java.security.cert.X509Certificate r2 = r1.getTrustedCert()     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
            java.security.PublicKey r2 = r2.getPublicKey()     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
            goto L_0x00b1
        L_0x00ad:
            java.security.PublicKey r2 = r1.getCAPublicKey()     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
        L_0x00b1:
            java.security.cert.PKIXParameters r3 = r10.pkixParams     // Catch:{ SignatureException -> 0x00bb, Exception -> 0x00f2, all -> 0x00c6 }
            java.lang.String r3 = r3.getSigProvider()     // Catch:{ SignatureException -> 0x00bb, Exception -> 0x00f2, all -> 0x00c6 }
            org.bouncycastle.x509.CertPathValidatorUtilities.verifyX509Certificate(r0, r2, r3)     // Catch:{ SignatureException -> 0x00bb, Exception -> 0x00f2, all -> 0x00c6 }
            goto L_0x00f2
        L_0x00bb:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
            java.lang.String r2 = "CertPathReviewer.trustButInvalidCert"
            r0.<init>(r11, r2)     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
            r10.addError(r0)     // Catch:{ CertPathReviewerException -> 0x00c8, all -> 0x00c6 }
            goto L_0x00f2
        L_0x00c6:
            r0 = move-exception
            goto L_0x00cc
        L_0x00c8:
            r0 = move-exception
            goto L_0x00eb
        L_0x00ca:
            r0 = move-exception
            r1 = 0
        L_0x00cc:
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.UntrustedInput r3 = new org.bouncycastle.i18n.filter.UntrustedInput
            java.lang.String r4 = r0.getMessage()
            r3.<init>(r4)
            org.bouncycastle.i18n.filter.UntrustedInput r4 = new org.bouncycastle.i18n.filter.UntrustedInput
            r4.<init>(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r4}
            java.lang.String r3 = "CertPathReviewer.unknown"
            r2.<init>((java.lang.String) r11, (java.lang.String) r3, (java.lang.Object[]) r0)
            r10.addError(r2)
            goto L_0x00f2
        L_0x00e9:
            r0 = move-exception
            r1 = 0
        L_0x00eb:
            org.bouncycastle.i18n.ErrorBundle r0 = r0.getErrorMessage()
            r10.addError(r0)
        L_0x00f2:
            r15 = r1
            r16 = 5
            if (r15 == 0) goto L_0x013b
            java.security.cert.X509Certificate r0 = r15.getTrustedCert()
            if (r0 == 0) goto L_0x0102
            javax.security.auth.x500.X500Principal r1 = org.bouncycastle.x509.CertPathValidatorUtilities.getSubjectPrincipal(r0)     // Catch:{ IllegalArgumentException -> 0x010c }
            goto L_0x0124
        L_0x0102:
            javax.security.auth.x500.X500Principal r1 = new javax.security.auth.x500.X500Principal     // Catch:{ IllegalArgumentException -> 0x010c }
            java.lang.String r2 = r15.getCAName()     // Catch:{ IllegalArgumentException -> 0x010c }
            r1.<init>(r2)     // Catch:{ IllegalArgumentException -> 0x010c }
            goto L_0x0124
        L_0x010c:
            org.bouncycastle.i18n.ErrorBundle r1 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.UntrustedInput r2 = new org.bouncycastle.i18n.filter.UntrustedInput
            java.lang.String r3 = r15.getCAName()
            r2.<init>(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "CertPathReviewer.trustDNInvalid"
            r1.<init>((java.lang.String) r11, (java.lang.String) r3, (java.lang.Object[]) r2)
            r10.addError(r1)
            r1 = 0
        L_0x0124:
            if (r0 == 0) goto L_0x013c
            boolean[] r0 = r0.getKeyUsage()
            if (r0 == 0) goto L_0x013c
            boolean r0 = r0[r16]
            if (r0 != 0) goto L_0x013c
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.trustKeyUsage"
            r0.<init>(r11, r2)
            r10.addNotification(r0)
            goto L_0x013c
        L_0x013b:
            r1 = 0
        L_0x013c:
            if (r15 == 0) goto L_0x0163
            java.security.cert.X509Certificate r0 = r15.getTrustedCert()
            if (r0 == 0) goto L_0x0149
            java.security.PublicKey r2 = r0.getPublicKey()
            goto L_0x014d
        L_0x0149:
            java.security.PublicKey r2 = r15.getCAPublicKey()
        L_0x014d:
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r3 = org.bouncycastle.x509.CertPathValidatorUtilities.getAlgorithmIdentifier(r2)     // Catch:{ CertPathValidatorException -> 0x0158 }
            r3.getAlgorithm()     // Catch:{ CertPathValidatorException -> 0x0158 }
            r3.getParameters()     // Catch:{ CertPathValidatorException -> 0x0158 }
            goto L_0x0165
        L_0x0158:
            org.bouncycastle.i18n.ErrorBundle r3 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r4 = "CertPathReviewer.trustPubKeyError"
            r3.<init>(r11, r4)
            r10.addError(r3)
            goto L_0x0165
        L_0x0163:
            r0 = 0
            r2 = 0
        L_0x0165:
            java.util.List r3 = r10.certs
            int r3 = r3.size()
            int r3 = r3 - r13
            r5 = r0
            r9 = r1
            r8 = r2
            r7 = r3
        L_0x0170:
            if (r7 < 0) goto L_0x03cd
            int r0 = r10.n
            int r6 = r0 - r7
            java.util.List r0 = r10.certs
            java.lang.Object r0 = r0.get(r7)
            r4 = r0
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4
            java.lang.String r1 = "CertPathReviewer.signatureNotVerified"
            if (r8 == 0) goto L_0x01a9
            java.security.cert.PKIXParameters r0 = r10.pkixParams     // Catch:{ GeneralSecurityException -> 0x018e }
            java.lang.String r0 = r0.getSigProvider()     // Catch:{ GeneralSecurityException -> 0x018e }
            org.bouncycastle.x509.CertPathValidatorUtilities.verifyX509Certificate(r4, r8, r0)     // Catch:{ GeneralSecurityException -> 0x018e }
            goto L_0x0231
        L_0x018e:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r3 = r0.getMessage()
            java.lang.Class r17 = r0.getClass()
            java.lang.String r14 = r17.getName()
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0, r14}
            r2.<init>((java.lang.String) r11, (java.lang.String) r1, (java.lang.Object[]) r0)
        L_0x01a4:
            r10.addError(r2, r7)
            goto L_0x0231
        L_0x01a9:
            boolean r0 = org.bouncycastle.x509.CertPathValidatorUtilities.isSelfIssued(r4)
            if (r0 == 0) goto L_0x01de
            java.security.PublicKey r0 = r4.getPublicKey()     // Catch:{ GeneralSecurityException -> 0x01c7 }
            java.security.cert.PKIXParameters r2 = r10.pkixParams     // Catch:{ GeneralSecurityException -> 0x01c7 }
            java.lang.String r2 = r2.getSigProvider()     // Catch:{ GeneralSecurityException -> 0x01c7 }
            org.bouncycastle.x509.CertPathValidatorUtilities.verifyX509Certificate(r4, r0, r2)     // Catch:{ GeneralSecurityException -> 0x01c7 }
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ GeneralSecurityException -> 0x01c7 }
            java.lang.String r2 = "CertPathReviewer.rootKeyIsValidButNotATrustAnchor"
            r0.<init>(r11, r2)     // Catch:{ GeneralSecurityException -> 0x01c7 }
            r10.addError(r0, r7)     // Catch:{ GeneralSecurityException -> 0x01c7 }
            goto L_0x0231
        L_0x01c7:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r3 = r0.getMessage()
            java.lang.Class r14 = r0.getClass()
            java.lang.String r14 = r14.getName()
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0, r14}
            r2.<init>((java.lang.String) r11, (java.lang.String) r1, (java.lang.Object[]) r0)
            goto L_0x01a4
        L_0x01de:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r1 = "CertPathReviewer.NoIssuerPublicKey"
            r0.<init>(r11, r1)
            org.bouncycastle.asn1.ASN1ObjectIdentifier r1 = org.bouncycastle.asn1.x509.Extension.authorityKeyIdentifier
            java.lang.String r1 = r1.getId()
            byte[] r1 = r4.getExtensionValue(r1)
            if (r1 == 0) goto L_0x022e
            org.bouncycastle.asn1.ASN1OctetString r1 = org.bouncycastle.asn1.ASN1OctetString.getInstance(r1)
            byte[] r1 = r1.getOctets()
            org.bouncycastle.asn1.x509.AuthorityKeyIdentifier r1 = org.bouncycastle.asn1.x509.AuthorityKeyIdentifier.getInstance(r1)
            org.bouncycastle.asn1.x509.GeneralNames r2 = r1.getAuthorityCertIssuer()
            if (r2 == 0) goto L_0x022e
            org.bouncycastle.asn1.x509.GeneralName[] r2 = r2.getNames()
            r20 = r2[r12]
            java.math.BigInteger r24 = r1.getAuthorityCertSerialNumber()
            if (r24 == 0) goto L_0x022e
            org.bouncycastle.i18n.LocaleString r1 = new org.bouncycastle.i18n.LocaleString
            java.lang.String r2 = "missingIssuer"
            r1.<init>(r11, r2)
            java.lang.String r19 = " \""
            java.lang.String r21 = "\" "
            org.bouncycastle.i18n.LocaleString r2 = new org.bouncycastle.i18n.LocaleString
            java.lang.String r3 = "missingSerial"
            r2.<init>(r11, r3)
            java.lang.String r23 = " "
            r18 = r1
            r22 = r2
            java.lang.Object[] r1 = new java.lang.Object[]{r18, r19, r20, r21, r22, r23, r24}
            r0.setExtraArguments(r1)
        L_0x022e:
            r10.addError(r0, r7)
        L_0x0231:
            java.util.Date r0 = r10.validDate     // Catch:{ CertificateNotYetValidException -> 0x024c, CertificateExpiredException -> 0x0237 }
            r4.checkValidity(r0)     // Catch:{ CertificateNotYetValidException -> 0x024c, CertificateExpiredException -> 0x0237 }
            goto L_0x0263
        L_0x0237:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r1 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r2 = r4.getNotAfter()
            r1.<init>(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "CertPathReviewer.certificateExpired"
            r0.<init>((java.lang.String) r11, (java.lang.String) r2, (java.lang.Object[]) r1)
            goto L_0x0260
        L_0x024c:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r1 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r2 = r4.getNotBefore()
            r1.<init>(r2)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "CertPathReviewer.certificateNotYetValid"
            r0.<init>((java.lang.String) r11, (java.lang.String) r2, (java.lang.Object[]) r1)
        L_0x0260:
            r10.addError(r0, r7)
        L_0x0263:
            java.security.cert.PKIXParameters r0 = r10.pkixParams
            boolean r0 = r0.isRevocationEnabled()
            if (r0 == 0) goto L_0x031a
            java.lang.String r0 = CRL_DIST_POINTS     // Catch:{ AnnotatedException -> 0x027a }
            org.bouncycastle.asn1.ASN1Primitive r0 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r4, r0)     // Catch:{ AnnotatedException -> 0x027a }
            if (r0 == 0) goto L_0x0278
            org.bouncycastle.asn1.x509.CRLDistPoint r0 = org.bouncycastle.asn1.x509.CRLDistPoint.getInstance(r0)     // Catch:{ AnnotatedException -> 0x027a }
            goto L_0x0285
        L_0x0278:
            r0 = 0
            goto L_0x0285
        L_0x027a:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r1 = "CertPathReviewer.crlDistPtExtError"
            r0.<init>(r11, r1)
            r10.addError(r0, r7)
            goto L_0x0278
        L_0x0285:
            java.lang.String r1 = AUTH_INFO_ACCESS     // Catch:{ AnnotatedException -> 0x0292 }
            org.bouncycastle.asn1.ASN1Primitive r1 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r4, r1)     // Catch:{ AnnotatedException -> 0x0292 }
            if (r1 == 0) goto L_0x029c
            org.bouncycastle.asn1.x509.AuthorityInformationAccess r1 = org.bouncycastle.asn1.x509.AuthorityInformationAccess.getInstance(r1)     // Catch:{ AnnotatedException -> 0x0292 }
            goto L_0x029d
        L_0x0292:
            org.bouncycastle.i18n.ErrorBundle r1 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.crlAuthInfoAccError"
            r1.<init>(r11, r2)
            r10.addError(r1, r7)
        L_0x029c:
            r1 = 0
        L_0x029d:
            java.util.Vector r0 = r10.getCRLDistUrls(r0)
            java.util.Vector r14 = r10.getOCSPUrls(r1)
            java.util.Iterator r1 = r0.iterator()
        L_0x02a9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x02c8
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.UntrustedUrlInput r3 = new org.bouncycastle.i18n.filter.UntrustedUrlInput
            java.lang.Object r12 = r1.next()
            r3.<init>(r12)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r12 = "CertPathReviewer.crlDistPoint"
            r2.<init>((java.lang.String) r11, (java.lang.String) r12, (java.lang.Object[]) r3)
            r10.addNotification(r2, r7)
            r12 = 0
            goto L_0x02a9
        L_0x02c8:
            java.util.Iterator r1 = r14.iterator()
        L_0x02cc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x02ea
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.UntrustedUrlInput r3 = new org.bouncycastle.i18n.filter.UntrustedUrlInput
            java.lang.Object r12 = r1.next()
            r3.<init>(r12)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r12 = "CertPathReviewer.ocspLocation"
            r2.<init>((java.lang.String) r11, (java.lang.String) r12, (java.lang.Object[]) r3)
            r10.addNotification(r2, r7)
            goto L_0x02cc
        L_0x02ea:
            java.security.cert.PKIXParameters r2 = r10.pkixParams     // Catch:{ CertPathReviewerException -> 0x0307 }
            java.util.Date r12 = r10.validDate     // Catch:{ CertPathReviewerException -> 0x0307 }
            r1 = r26
            r3 = r4
            r18 = r4
            r4 = r12
            r12 = r6
            r6 = r8
            r19 = r7
            r7 = r0
            r25 = r8
            r8 = r14
            r14 = r9
            r9 = r19
            r1.checkRevocation(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ CertPathReviewerException -> 0x0305 }
            r3 = r19
            goto L_0x0321
        L_0x0305:
            r0 = move-exception
            goto L_0x0310
        L_0x0307:
            r0 = move-exception
            r18 = r4
            r12 = r6
            r19 = r7
            r25 = r8
            r14 = r9
        L_0x0310:
            org.bouncycastle.i18n.ErrorBundle r0 = r0.getErrorMessage()
            r3 = r19
            r10.addError(r0, r3)
            goto L_0x0321
        L_0x031a:
            r18 = r4
            r12 = r6
            r3 = r7
            r25 = r8
            r14 = r9
        L_0x0321:
            if (r14 == 0) goto L_0x0347
            javax.security.auth.x500.X500Principal r0 = r18.getIssuerX500Principal()
            boolean r0 = r0.equals(r14)
            if (r0 != 0) goto L_0x0347
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r1 = r14.getName()
            javax.security.auth.x500.X500Principal r2 = r18.getIssuerX500Principal()
            java.lang.String r2 = r2.getName()
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "CertPathReviewer.certWrongIssuer"
            r0.<init>((java.lang.String) r11, (java.lang.String) r2, (java.lang.Object[]) r1)
            r10.addError(r0, r3)
        L_0x0347:
            int r0 = r10.n
            if (r12 == r0) goto L_0x03a4
            java.lang.String r0 = "CertPathReviewer.noCACert"
            r1 = r18
            if (r1 == 0) goto L_0x035f
            int r2 = r1.getVersion()
            if (r2 != r13) goto L_0x035f
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            r2.<init>(r11, r0)
            r10.addError(r2, r3)
        L_0x035f:
            java.lang.String r2 = org.bouncycastle.x509.CertPathValidatorUtilities.BASIC_CONSTRAINTS     // Catch:{ AnnotatedException -> 0x0385 }
            org.bouncycastle.asn1.ASN1Primitive r2 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r1, r2)     // Catch:{ AnnotatedException -> 0x0385 }
            org.bouncycastle.asn1.x509.BasicConstraints r2 = org.bouncycastle.asn1.x509.BasicConstraints.getInstance(r2)     // Catch:{ AnnotatedException -> 0x0385 }
            if (r2 == 0) goto L_0x037a
            boolean r2 = r2.isCA()     // Catch:{ AnnotatedException -> 0x0385 }
            if (r2 != 0) goto L_0x038f
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ AnnotatedException -> 0x0385 }
            r2.<init>(r11, r0)     // Catch:{ AnnotatedException -> 0x0385 }
            r10.addError(r2, r3)     // Catch:{ AnnotatedException -> 0x0385 }
            goto L_0x038f
        L_0x037a:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ AnnotatedException -> 0x0385 }
            java.lang.String r2 = "CertPathReviewer.noBasicConstraints"
            r0.<init>(r11, r2)     // Catch:{ AnnotatedException -> 0x0385 }
            r10.addError(r0, r3)     // Catch:{ AnnotatedException -> 0x0385 }
            goto L_0x038f
        L_0x0385:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.errorProcesingBC"
            r0.<init>(r11, r2)
            r10.addError(r0, r3)
        L_0x038f:
            boolean[] r0 = r1.getKeyUsage()
            if (r0 == 0) goto L_0x03a6
            boolean r0 = r0[r16]
            if (r0 != 0) goto L_0x03a6
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.noCertSign"
            r0.<init>(r11, r2)
            r10.addError(r0, r3)
            goto L_0x03a6
        L_0x03a4:
            r1 = r18
        L_0x03a6:
            javax.security.auth.x500.X500Principal r9 = r1.getSubjectX500Principal()
            java.util.List r0 = r10.certs     // Catch:{ CertPathValidatorException -> 0x03bb }
            java.security.PublicKey r8 = org.bouncycastle.x509.CertPathValidatorUtilities.getNextWorkingKey(r0, r3)     // Catch:{ CertPathValidatorException -> 0x03bb }
            org.bouncycastle.asn1.x509.AlgorithmIdentifier r0 = org.bouncycastle.x509.CertPathValidatorUtilities.getAlgorithmIdentifier(r8)     // Catch:{ CertPathValidatorException -> 0x03bd }
            r0.getAlgorithm()     // Catch:{ CertPathValidatorException -> 0x03bd }
            r0.getParameters()     // Catch:{ CertPathValidatorException -> 0x03bd }
            goto L_0x03c7
        L_0x03bb:
            r8 = r25
        L_0x03bd:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.pubKeyError"
            r0.<init>(r11, r2)
            r10.addError(r0, r3)
        L_0x03c7:
            int r7 = r3 + -1
            r5 = r1
            r12 = 0
            goto L_0x0170
        L_0x03cd:
            r25 = r8
            r10.trustAnchor = r15
            r2 = r25
            r10.subjectPublicKey = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.PKIXCertPathReviewer.checkSignatures():void");
    }

    private X509CRL getCRL(String str) {
        try {
            URL url = new URL(str);
            if (!url.getProtocol().equals("http")) {
                if (!url.getProtocol().equals("https")) {
                    return null;
                }
            }
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            if (httpURLConnection.getResponseCode() == 200) {
                return (X509CRL) CertificateFactory.getInstance("X.509", BouncyCastleProvider.PROVIDER_NAME).generateCRL(httpURLConnection.getInputStream());
            }
            throw new Exception(httpURLConnection.getResponseMessage());
        } catch (Exception e) {
            throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.loadCrlDistPointError", new Object[]{new UntrustedInput(str), e.getMessage(), e, e.getClass().getName()}));
        }
    }

    private boolean processQcStatements(X509Certificate x509Certificate, int i) {
        ErrorBundle errorBundle;
        ErrorBundle errorBundle2;
        int i2 = i;
        try {
            ASN1Sequence aSN1Sequence = (ASN1Sequence) CertPathValidatorUtilities.getExtensionValue(x509Certificate, QC_STATEMENT);
            boolean z = false;
            for (int i3 = 0; i3 < aSN1Sequence.size(); i3++) {
                QCStatement instance = QCStatement.getInstance(aSN1Sequence.getObjectAt(i3));
                if (ETSIQCObjectIdentifiers.id_etsi_qcs_QcCompliance.equals(instance.getStatementId())) {
                    errorBundle2 = new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.QcEuCompliance");
                } else {
                    if (!RFC3739QCObjectIdentifiers.id_qcs_pkixQCSyntax_v1.equals(instance.getStatementId())) {
                        if (ETSIQCObjectIdentifiers.id_etsi_qcs_QcSSCD.equals(instance.getStatementId())) {
                            errorBundle2 = new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.QcSSCD");
                        } else if (ETSIQCObjectIdentifiers.id_etsi_qcs_LimiteValue.equals(instance.getStatementId())) {
                            MonetaryValue instance2 = MonetaryValue.getInstance(instance.getStatementInfo());
                            instance2.getCurrency();
                            double doubleValue = instance2.getAmount().doubleValue() * Math.pow(10.0d, instance2.getExponent().doubleValue());
                            if (instance2.getCurrency().isAlphabetic()) {
                                errorBundle = new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.QcLimitValueAlpha", new Object[]{instance2.getCurrency().getAlphabetic(), new TrustedInput(new Double(doubleValue)), instance2});
                            } else {
                                errorBundle = new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.QcLimitValueNum", new Object[]{Integers.valueOf(instance2.getCurrency().getNumeric()), new TrustedInput(new Double(doubleValue)), instance2});
                            }
                            addNotification(errorBundle, i2);
                        } else {
                            addNotification(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.QcUnknownStatement", new Object[]{instance.getStatementId(), new UntrustedInput(instance)}), i2);
                            z = true;
                        }
                    }
                }
                addNotification(errorBundle2, i2);
            }
            return true ^ z;
        } catch (AnnotatedException unused) {
            addError(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.QcStatementExtError"), i2);
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void addError(ErrorBundle errorBundle) {
        this.errors[0].add(errorBundle);
    }

    /* access modifiers changed from: protected */
    public void addError(ErrorBundle errorBundle, int i) {
        if (i < -1 || i >= this.n) {
            throw new IndexOutOfBoundsException();
        }
        this.errors[i + 1].add(errorBundle);
    }

    /* access modifiers changed from: protected */
    public void addNotification(ErrorBundle errorBundle) {
        this.notifications[0].add(errorBundle);
    }

    /* access modifiers changed from: protected */
    public void addNotification(ErrorBundle errorBundle, int i) {
        if (i < -1 || i >= this.n) {
            throw new IndexOutOfBoundsException();
        }
        this.notifications[i + 1].add(errorBundle);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02b2  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void checkCRLs(java.security.cert.PKIXParameters r22, java.security.cert.X509Certificate r23, java.util.Date r24, java.security.cert.X509Certificate r25, java.security.PublicKey r26, java.util.Vector r27, int r28) {
        /*
            r21 = this;
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r26
            r5 = r28
            java.lang.String r6 = "CertPathReviewer.distrPtExtError"
            java.lang.String r7 = "CertPathReviewer.crlExtractionError"
            java.lang.String r8 = "CertPathReviewer.crlIssuerException"
            java.lang.String r9 = "org.bouncycastle.x509.CertPathReviewerMessages"
            org.bouncycastle.x509.X509CRLStoreSelector r0 = new org.bouncycastle.x509.X509CRLStoreSelector
            r0.<init>()
            javax.security.auth.x500.X500Principal r10 = org.bouncycastle.x509.CertPathValidatorUtilities.getEncodedIssuerPrincipal(r23)     // Catch:{ IOException -> 0x0488 }
            byte[] r10 = r10.getEncoded()     // Catch:{ IOException -> 0x0488 }
            r0.addIssuerName(r10)     // Catch:{ IOException -> 0x0488 }
            r0.setCertificateChecking(r3)
            r11 = 3
            org.bouncycastle.x509.PKIXCRLUtil r14 = org.bouncycastle.x509.CertPathValidatorUtilities.CRL_UTIL     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Set r15 = r14.findCRLs((org.bouncycastle.x509.X509CRLStoreSelector) r0, (java.security.cert.PKIXParameters) r2)     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Iterator r16 = r15.iterator()     // Catch:{ AnnotatedException -> 0x0089 }
            boolean r15 = r15.isEmpty()     // Catch:{ AnnotatedException -> 0x0089 }
            if (r15 == 0) goto L_0x00b7
            org.bouncycastle.x509.X509CRLStoreSelector r15 = new org.bouncycastle.x509.X509CRLStoreSelector     // Catch:{ AnnotatedException -> 0x0089 }
            r15.<init>()     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Set r14 = r14.findCRLs((org.bouncycastle.x509.X509CRLStoreSelector) r15, (java.security.cert.PKIXParameters) r2)     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Iterator r14 = r14.iterator()     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch:{ AnnotatedException -> 0x0089 }
            r15.<init>()     // Catch:{ AnnotatedException -> 0x0089 }
        L_0x0048:
            boolean r17 = r14.hasNext()     // Catch:{ AnnotatedException -> 0x0089 }
            if (r17 == 0) goto L_0x005c
            java.lang.Object r17 = r14.next()     // Catch:{ AnnotatedException -> 0x0089 }
            java.security.cert.X509CRL r17 = (java.security.cert.X509CRL) r17     // Catch:{ AnnotatedException -> 0x0089 }
            javax.security.auth.x500.X500Principal r10 = r17.getIssuerX500Principal()     // Catch:{ AnnotatedException -> 0x0089 }
            r15.add(r10)     // Catch:{ AnnotatedException -> 0x0089 }
            goto L_0x0048
        L_0x005c:
            int r10 = r15.size()     // Catch:{ AnnotatedException -> 0x0089 }
            org.bouncycastle.i18n.ErrorBundle r14 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ AnnotatedException -> 0x0089 }
            java.lang.String r13 = "CertPathReviewer.noCrlInCertstore"
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ AnnotatedException -> 0x0089 }
            org.bouncycastle.i18n.filter.UntrustedInput r11 = new org.bouncycastle.i18n.filter.UntrustedInput     // Catch:{ AnnotatedException -> 0x0089 }
            java.util.Collection r0 = r0.getIssuerNames()     // Catch:{ AnnotatedException -> 0x0089 }
            r11.<init>(r0)     // Catch:{ AnnotatedException -> 0x0089 }
            r18 = 0
            r12[r18] = r11     // Catch:{ AnnotatedException -> 0x0089 }
            org.bouncycastle.i18n.filter.UntrustedInput r0 = new org.bouncycastle.i18n.filter.UntrustedInput     // Catch:{ AnnotatedException -> 0x0089 }
            r0.<init>(r15)     // Catch:{ AnnotatedException -> 0x0089 }
            r11 = 1
            r12[r11] = r0     // Catch:{ AnnotatedException -> 0x0089 }
            java.lang.Integer r0 = org.bouncycastle.util.Integers.valueOf(r10)     // Catch:{ AnnotatedException -> 0x0089 }
            r10 = 2
            r12[r10] = r0     // Catch:{ AnnotatedException -> 0x0089 }
            r14.<init>((java.lang.String) r9, (java.lang.String) r13, (java.lang.Object[]) r12)     // Catch:{ AnnotatedException -> 0x0089 }
            r1.addNotification(r14, r5)     // Catch:{ AnnotatedException -> 0x0089 }
            goto L_0x00b7
        L_0x0089:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r10 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.Throwable r11 = r0.getCause()
            java.lang.String r11 = r11.getMessage()
            java.lang.Throwable r12 = r0.getCause()
            java.lang.Throwable r0 = r0.getCause()
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.Object[] r0 = new java.lang.Object[]{r11, r12, r0}
            r10.<init>((java.lang.String) r9, (java.lang.String) r7, (java.lang.Object[]) r0)
            r1.addError(r10, r5)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r16 = r0.iterator()
        L_0x00b7:
            r0 = 0
        L_0x00b8:
            boolean r11 = r16.hasNext()
            if (r11 == 0) goto L_0x011d
            java.lang.Object r0 = r16.next()
            java.security.cert.X509CRL r0 = (java.security.cert.X509CRL) r0
            java.util.Date r11 = r0.getNextUpdate()
            if (r11 == 0) goto L_0x00fa
            java.util.Date r11 = r22.getDate()
            java.util.Date r12 = r0.getNextUpdate()
            boolean r11 = r11.before(r12)
            if (r11 == 0) goto L_0x00d9
            goto L_0x00fa
        L_0x00d9:
            org.bouncycastle.i18n.ErrorBundle r11 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r12 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r13 = r0.getThisUpdate()
            r12.<init>(r13)
            org.bouncycastle.i18n.filter.TrustedInput r13 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r14 = r0.getNextUpdate()
            r13.<init>(r14)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13}
            java.lang.String r13 = "CertPathReviewer.localInvalidCRL"
            r11.<init>((java.lang.String) r9, (java.lang.String) r13, (java.lang.Object[]) r12)
            r1.addNotification(r11, r5)
            goto L_0x00b8
        L_0x00fa:
            org.bouncycastle.i18n.ErrorBundle r11 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r12 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r13 = r0.getThisUpdate()
            r12.<init>(r13)
            org.bouncycastle.i18n.filter.TrustedInput r13 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r14 = r0.getNextUpdate()
            r13.<init>(r14)
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r13}
            java.lang.String r13 = "CertPathReviewer.localValidCRL"
            r11.<init>((java.lang.String) r9, (java.lang.String) r13, (java.lang.Object[]) r12)
            r1.addNotification(r11, r5)
            r11 = r0
            r0 = 1
            goto L_0x011f
        L_0x011d:
            r11 = r0
            r0 = 0
        L_0x011f:
            if (r0 != 0) goto L_0x0249
            java.util.Iterator r12 = r27.iterator()
            r13 = r0
        L_0x0126:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L_0x0241
            java.lang.Object r0 = r12.next()     // Catch:{ CertPathReviewerException -> 0x022a }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ CertPathReviewerException -> 0x022a }
            java.security.cert.X509CRL r14 = r1.getCRL(r0)     // Catch:{ CertPathReviewerException -> 0x022a }
            if (r14 == 0) goto L_0x021c
            javax.security.auth.x500.X500Principal r15 = r23.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x022a }
            javax.security.auth.x500.X500Principal r10 = r14.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x022a }
            boolean r10 = r15.equals(r10)     // Catch:{ CertPathReviewerException -> 0x022a }
            if (r10 != 0) goto L_0x0190
            org.bouncycastle.i18n.ErrorBundle r10 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0189 }
            java.lang.String r15 = "CertPathReviewer.onlineCRLWrongCA"
            r19 = r11
            r27 = r12
            r11 = 3
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ CertPathReviewerException -> 0x0186 }
            org.bouncycastle.i18n.filter.UntrustedInput r11 = new org.bouncycastle.i18n.filter.UntrustedInput     // Catch:{ CertPathReviewerException -> 0x0186 }
            javax.security.auth.x500.X500Principal r14 = r14.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x0186 }
            java.lang.String r14 = r14.getName()     // Catch:{ CertPathReviewerException -> 0x0186 }
            r11.<init>(r14)     // Catch:{ CertPathReviewerException -> 0x0186 }
            r14 = 0
            r12[r14] = r11     // Catch:{ CertPathReviewerException -> 0x0186 }
            org.bouncycastle.i18n.filter.UntrustedInput r11 = new org.bouncycastle.i18n.filter.UntrustedInput     // Catch:{ CertPathReviewerException -> 0x0186 }
            javax.security.auth.x500.X500Principal r14 = r23.getIssuerX500Principal()     // Catch:{ CertPathReviewerException -> 0x0186 }
            java.lang.String r14 = r14.getName()     // Catch:{ CertPathReviewerException -> 0x0186 }
            r11.<init>(r14)     // Catch:{ CertPathReviewerException -> 0x0186 }
            r14 = 1
            r12[r14] = r11     // Catch:{ CertPathReviewerException -> 0x0186 }
            org.bouncycastle.i18n.filter.UntrustedUrlInput r11 = new org.bouncycastle.i18n.filter.UntrustedUrlInput     // Catch:{ CertPathReviewerException -> 0x0186 }
            r11.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x0186 }
            r14 = 2
            r12[r14] = r11     // Catch:{ CertPathReviewerException -> 0x0186 }
            r10.<init>((java.lang.String) r9, (java.lang.String) r15, (java.lang.Object[]) r12)     // Catch:{ CertPathReviewerException -> 0x0186 }
            r1.addNotification(r10, r5)     // Catch:{ CertPathReviewerException -> 0x0186 }
        L_0x017f:
            r20 = r13
        L_0x0181:
            r12 = 1
            r17 = 2
            goto L_0x0222
        L_0x0186:
            r0 = move-exception
            goto L_0x0231
        L_0x0189:
            r0 = move-exception
            r19 = r11
            r27 = r12
            goto L_0x0231
        L_0x0190:
            r19 = r11
            r27 = r12
            java.util.Date r10 = r14.getNextUpdate()     // Catch:{ CertPathReviewerException -> 0x021a }
            if (r10 == 0) goto L_0x01df
            java.security.cert.PKIXParameters r10 = r1.pkixParams     // Catch:{ CertPathReviewerException -> 0x021a }
            java.util.Date r10 = r10.getDate()     // Catch:{ CertPathReviewerException -> 0x021a }
            java.util.Date r11 = r14.getNextUpdate()     // Catch:{ CertPathReviewerException -> 0x021a }
            boolean r10 = r10.before(r11)     // Catch:{ CertPathReviewerException -> 0x021a }
            if (r10 == 0) goto L_0x01ab
            goto L_0x01df
        L_0x01ab:
            org.bouncycastle.i18n.ErrorBundle r10 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x021a }
            java.lang.String r11 = "CertPathReviewer.onlineInvalidCRL"
            r12 = 3
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ CertPathReviewerException -> 0x021a }
            org.bouncycastle.i18n.filter.TrustedInput r12 = new org.bouncycastle.i18n.filter.TrustedInput     // Catch:{ CertPathReviewerException -> 0x021a }
            r20 = r13
            java.util.Date r13 = r14.getThisUpdate()     // Catch:{ CertPathReviewerException -> 0x01db }
            r12.<init>(r13)     // Catch:{ CertPathReviewerException -> 0x01db }
            r13 = 0
            r15[r13] = r12     // Catch:{ CertPathReviewerException -> 0x01db }
            org.bouncycastle.i18n.filter.TrustedInput r12 = new org.bouncycastle.i18n.filter.TrustedInput     // Catch:{ CertPathReviewerException -> 0x01db }
            java.util.Date r13 = r14.getNextUpdate()     // Catch:{ CertPathReviewerException -> 0x01db }
            r12.<init>(r13)     // Catch:{ CertPathReviewerException -> 0x01db }
            r13 = 1
            r15[r13] = r12     // Catch:{ CertPathReviewerException -> 0x01db }
            org.bouncycastle.i18n.filter.UntrustedUrlInput r12 = new org.bouncycastle.i18n.filter.UntrustedUrlInput     // Catch:{ CertPathReviewerException -> 0x01db }
            r12.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x01db }
            r13 = 2
            r15[r13] = r12     // Catch:{ CertPathReviewerException -> 0x01db }
            r10.<init>((java.lang.String) r9, (java.lang.String) r11, (java.lang.Object[]) r15)     // Catch:{ CertPathReviewerException -> 0x01db }
            r1.addNotification(r10, r5)     // Catch:{ CertPathReviewerException -> 0x01db }
            goto L_0x0181
        L_0x01db:
            r0 = move-exception
            r13 = r20
            goto L_0x0231
        L_0x01df:
            org.bouncycastle.i18n.ErrorBundle r10 = new org.bouncycastle.i18n.ErrorBundle     // Catch:{ CertPathReviewerException -> 0x0214 }
            java.lang.String r11 = "CertPathReviewer.onlineValidCRL"
            r12 = 3
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ CertPathReviewerException -> 0x0214 }
            org.bouncycastle.i18n.filter.TrustedInput r15 = new org.bouncycastle.i18n.filter.TrustedInput     // Catch:{ CertPathReviewerException -> 0x0214 }
            java.util.Date r12 = r14.getThisUpdate()     // Catch:{ CertPathReviewerException -> 0x0214 }
            r15.<init>(r12)     // Catch:{ CertPathReviewerException -> 0x0214 }
            r12 = 0
            r13[r12] = r15     // Catch:{ CertPathReviewerException -> 0x0214 }
            org.bouncycastle.i18n.filter.TrustedInput r15 = new org.bouncycastle.i18n.filter.TrustedInput     // Catch:{ CertPathReviewerException -> 0x0214 }
            java.util.Date r12 = r14.getNextUpdate()     // Catch:{ CertPathReviewerException -> 0x0214 }
            r15.<init>(r12)     // Catch:{ CertPathReviewerException -> 0x0214 }
            r12 = 1
            r13[r12] = r15     // Catch:{ CertPathReviewerException -> 0x0212 }
            org.bouncycastle.i18n.filter.UntrustedUrlInput r15 = new org.bouncycastle.i18n.filter.UntrustedUrlInput     // Catch:{ CertPathReviewerException -> 0x0212 }
            r15.<init>(r0)     // Catch:{ CertPathReviewerException -> 0x0212 }
            r17 = 2
            r13[r17] = r15     // Catch:{ CertPathReviewerException -> 0x0210 }
            r10.<init>((java.lang.String) r9, (java.lang.String) r11, (java.lang.Object[]) r13)     // Catch:{ CertPathReviewerException -> 0x0210 }
            r1.addNotification(r10, r5)     // Catch:{ CertPathReviewerException -> 0x0210 }
            r0 = r12
            r11 = r14
            goto L_0x024c
        L_0x0210:
            r0 = move-exception
            goto L_0x0218
        L_0x0212:
            r0 = move-exception
            goto L_0x0216
        L_0x0214:
            r0 = move-exception
            r12 = 1
        L_0x0216:
            r17 = 2
        L_0x0218:
            r13 = r12
            goto L_0x0234
        L_0x021a:
            r0 = move-exception
            goto L_0x022f
        L_0x021c:
            r19 = r11
            r27 = r12
            goto L_0x017f
        L_0x0222:
            r12 = r27
            r11 = r19
            r13 = r20
            goto L_0x0126
        L_0x022a:
            r0 = move-exception
            r19 = r11
            r27 = r12
        L_0x022f:
            r20 = r13
        L_0x0231:
            r12 = 1
            r17 = 2
        L_0x0234:
            org.bouncycastle.i18n.ErrorBundle r0 = r0.getErrorMessage()
            r1.addNotification(r0, r5)
            r12 = r27
            r11 = r19
            goto L_0x0126
        L_0x0241:
            r19 = r11
            r20 = r13
            r12 = 1
            r0 = r20
            goto L_0x024c
        L_0x0249:
            r19 = r11
            r12 = 1
        L_0x024c:
            if (r11 == 0) goto L_0x0478
            r10 = 7
            if (r25 == 0) goto L_0x026d
            boolean[] r13 = r25.getKeyUsage()
            if (r13 == 0) goto L_0x026d
            int r14 = r13.length
            if (r14 < r10) goto L_0x0260
            r14 = 6
            boolean r13 = r13[r14]
            if (r13 == 0) goto L_0x0260
            goto L_0x026d
        L_0x0260:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.noCrlSigningPermited"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x026d:
            if (r4 == 0) goto L_0x046b
            java.lang.String r13 = "BC"
            r11.verify(r4, r13)     // Catch:{ Exception -> 0x045d }
            java.math.BigInteger r4 = r23.getSerialNumber()
            java.security.cert.X509CRLEntry r4 = r11.getRevokedCertificate(r4)
            if (r4 == 0) goto L_0x02f9
            boolean r13 = r4.hasExtensions()
            if (r13 == 0) goto L_0x02af
            org.bouncycastle.asn1.ASN1ObjectIdentifier r13 = org.bouncycastle.asn1.x509.Extension.reasonCode     // Catch:{ AnnotatedException -> 0x02a1 }
            java.lang.String r13 = r13.getId()     // Catch:{ AnnotatedException -> 0x02a1 }
            org.bouncycastle.asn1.ASN1Primitive r13 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r4, r13)     // Catch:{ AnnotatedException -> 0x02a1 }
            org.bouncycastle.asn1.ASN1Enumerated r13 = org.bouncycastle.asn1.ASN1Enumerated.getInstance(r13)     // Catch:{ AnnotatedException -> 0x02a1 }
            if (r13 == 0) goto L_0x02af
            java.lang.String[] r14 = org.bouncycastle.x509.CertPathValidatorUtilities.crlReasons
            java.math.BigInteger r13 = r13.getValue()
            int r13 = r13.intValue()
            r13 = r14[r13]
            goto L_0x02b0
        L_0x02a1:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r3 = "CertPathReviewer.crlReasonExtError"
            r2.<init>(r9, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x02af:
            r13 = 0
        L_0x02b0:
            if (r13 != 0) goto L_0x02b6
            java.lang.String[] r13 = org.bouncycastle.x509.CertPathValidatorUtilities.crlReasons
            r13 = r13[r10]
        L_0x02b6:
            org.bouncycastle.i18n.LocaleString r10 = new org.bouncycastle.i18n.LocaleString
            r10.<init>(r9, r13)
            java.util.Date r13 = r4.getRevocationDate()
            r14 = r24
            boolean r13 = r14.before(r13)
            if (r13 == 0) goto L_0x02df
            org.bouncycastle.i18n.ErrorBundle r13 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r14 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r4 = r4.getRevocationDate()
            r14.<init>(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r14, r10}
            java.lang.String r10 = "CertPathReviewer.revokedAfterValidation"
            r13.<init>((java.lang.String) r9, (java.lang.String) r10, (java.lang.Object[]) r4)
            r1.addNotification(r13, r5)
            goto L_0x0303
        L_0x02df:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r2 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r3 = r4.getRevocationDate()
            r2.<init>(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r10}
            java.lang.String r3 = "CertPathReviewer.certRevoked"
            r0.<init>((java.lang.String) r9, (java.lang.String) r3, (java.lang.Object[]) r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x02f9:
            org.bouncycastle.i18n.ErrorBundle r4 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r10 = "CertPathReviewer.notRevoked"
            r4.<init>(r9, r10)
            r1.addNotification(r4, r5)
        L_0x0303:
            java.util.Date r4 = r11.getNextUpdate()
            if (r4 == 0) goto L_0x0330
            java.util.Date r4 = r11.getNextUpdate()
            java.security.cert.PKIXParameters r10 = r1.pkixParams
            java.util.Date r10 = r10.getDate()
            boolean r4 = r4.before(r10)
            if (r4 == 0) goto L_0x0330
            org.bouncycastle.i18n.ErrorBundle r4 = new org.bouncycastle.i18n.ErrorBundle
            org.bouncycastle.i18n.filter.TrustedInput r10 = new org.bouncycastle.i18n.filter.TrustedInput
            java.util.Date r13 = r11.getNextUpdate()
            r10.<init>(r13)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r13 = "CertPathReviewer.crlUpdateAvailable"
            r4.<init>((java.lang.String) r9, (java.lang.String) r13, (java.lang.Object[]) r10)
            r1.addNotification(r4, r5)
        L_0x0330:
            java.lang.String r4 = org.bouncycastle.x509.CertPathValidatorUtilities.ISSUING_DISTRIBUTION_POINT     // Catch:{ AnnotatedException -> 0x0452 }
            org.bouncycastle.asn1.ASN1Primitive r4 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r11, r4)     // Catch:{ AnnotatedException -> 0x0452 }
            java.lang.String r5 = org.bouncycastle.x509.CertPathValidatorUtilities.DELTA_CRL_INDICATOR     // Catch:{ AnnotatedException -> 0x0445 }
            org.bouncycastle.asn1.ASN1Primitive r5 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r11, r5)     // Catch:{ AnnotatedException -> 0x0445 }
            if (r5 == 0) goto L_0x03db
            org.bouncycastle.x509.X509CRLStoreSelector r10 = new org.bouncycastle.x509.X509CRLStoreSelector
            r10.<init>()
            javax.security.auth.x500.X500Principal r13 = org.bouncycastle.x509.CertPathValidatorUtilities.getIssuerPrincipal(r11)     // Catch:{ IOException -> 0x03cf }
            byte[] r13 = r13.getEncoded()     // Catch:{ IOException -> 0x03cf }
            r10.addIssuerName(r13)     // Catch:{ IOException -> 0x03cf }
            org.bouncycastle.asn1.ASN1Integer r5 = (org.bouncycastle.asn1.ASN1Integer) r5
            java.math.BigInteger r5 = r5.getPositiveValue()
            r10.setMinCRLNumber(r5)
            java.lang.String r5 = org.bouncycastle.x509.CertPathValidatorUtilities.CRL_NUMBER     // Catch:{ AnnotatedException -> 0x03c1 }
            org.bouncycastle.asn1.ASN1Primitive r5 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r11, r5)     // Catch:{ AnnotatedException -> 0x03c1 }
            org.bouncycastle.asn1.ASN1Integer r5 = (org.bouncycastle.asn1.ASN1Integer) r5     // Catch:{ AnnotatedException -> 0x03c1 }
            java.math.BigInteger r5 = r5.getPositiveValue()     // Catch:{ AnnotatedException -> 0x03c1 }
            r13 = 1
            java.math.BigInteger r8 = java.math.BigInteger.valueOf(r13)     // Catch:{ AnnotatedException -> 0x03c1 }
            java.math.BigInteger r5 = r5.subtract(r8)     // Catch:{ AnnotatedException -> 0x03c1 }
            r10.setMaxCRLNumber(r5)     // Catch:{ AnnotatedException -> 0x03c1 }
            org.bouncycastle.x509.PKIXCRLUtil r5 = org.bouncycastle.x509.CertPathValidatorUtilities.CRL_UTIL     // Catch:{ AnnotatedException -> 0x03b5 }
            java.util.Set r2 = r5.findCRLs((org.bouncycastle.x509.X509CRLStoreSelector) r10, (java.security.cert.PKIXParameters) r2)     // Catch:{ AnnotatedException -> 0x03b5 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ AnnotatedException -> 0x03b5 }
        L_0x037a:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x03a4
            java.lang.Object r5 = r2.next()
            java.security.cert.X509CRL r5 = (java.security.cert.X509CRL) r5
            java.lang.String r7 = org.bouncycastle.x509.CertPathValidatorUtilities.ISSUING_DISTRIBUTION_POINT     // Catch:{ AnnotatedException -> 0x0398 }
            org.bouncycastle.asn1.ASN1Primitive r5 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r5, r7)     // Catch:{ AnnotatedException -> 0x0398 }
            if (r4 != 0) goto L_0x0391
            if (r5 != 0) goto L_0x037a
            goto L_0x03a5
        L_0x0391:
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x037a
            goto L_0x03a5
        L_0x0398:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            r2.<init>(r9, r6)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x03a4:
            r12 = 0
        L_0x03a5:
            if (r12 == 0) goto L_0x03a8
            goto L_0x03db
        L_0x03a8:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.noBaseCRL"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x03b5:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            r2.<init>(r9, r7)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x03c1:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r3 = "CertPathReviewer.crlNbrExtError"
            r2.<init>(r9, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x03cf:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            r2.<init>(r9, r8)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x03db:
            if (r4 == 0) goto L_0x0478
            org.bouncycastle.asn1.x509.IssuingDistributionPoint r2 = org.bouncycastle.asn1.x509.IssuingDistributionPoint.getInstance(r4)
            java.lang.String r4 = org.bouncycastle.x509.CertPathValidatorUtilities.BASIC_CONSTRAINTS     // Catch:{ AnnotatedException -> 0x0437 }
            org.bouncycastle.asn1.ASN1Primitive r3 = org.bouncycastle.x509.CertPathValidatorUtilities.getExtensionValue(r3, r4)     // Catch:{ AnnotatedException -> 0x0437 }
            org.bouncycastle.asn1.x509.BasicConstraints r3 = org.bouncycastle.asn1.x509.BasicConstraints.getInstance(r3)     // Catch:{ AnnotatedException -> 0x0437 }
            boolean r4 = r2.onlyContainsUserCerts()
            if (r4 == 0) goto L_0x0407
            if (r3 == 0) goto L_0x0407
            boolean r4 = r3.isCA()
            if (r4 != 0) goto L_0x03fa
            goto L_0x0407
        L_0x03fa:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.crlOnlyUserCert"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0407:
            boolean r4 = r2.onlyContainsCACerts()
            if (r4 == 0) goto L_0x0423
            if (r3 == 0) goto L_0x0416
            boolean r3 = r3.isCA()
            if (r3 == 0) goto L_0x0416
            goto L_0x0423
        L_0x0416:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.crlOnlyCaCert"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0423:
            boolean r2 = r2.onlyContainsAttributeCerts()
            if (r2 != 0) goto L_0x042a
            goto L_0x0478
        L_0x042a:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.crlOnlyAttrCert"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0437:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r3 = "CertPathReviewer.crlBCExtError"
            r2.<init>(r9, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x0445:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.deltaCrlExtError"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0452:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            r0.<init>(r9, r6)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x045d:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r3 = "CertPathReviewer.crlVerifyFailed"
            r2.<init>(r9, r3)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        L_0x046b:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.crlNoIssuerPublicKey"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0478:
            if (r0 == 0) goto L_0x047b
            return
        L_0x047b:
            org.bouncycastle.i18n.ErrorBundle r0 = new org.bouncycastle.i18n.ErrorBundle
            java.lang.String r2 = "CertPathReviewer.noValidCrlFound"
            r0.<init>(r9, r2)
            org.bouncycastle.x509.CertPathReviewerException r2 = new org.bouncycastle.x509.CertPathReviewerException
            r2.<init>(r0)
            throw r2
        L_0x0488:
            r0 = move-exception
            org.bouncycastle.i18n.ErrorBundle r2 = new org.bouncycastle.i18n.ErrorBundle
            r2.<init>(r9, r8)
            org.bouncycastle.x509.CertPathReviewerException r3 = new org.bouncycastle.x509.CertPathReviewerException
            r3.<init>(r2, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.x509.PKIXCertPathReviewer.checkCRLs(java.security.cert.PKIXParameters, java.security.cert.X509Certificate, java.util.Date, java.security.cert.X509Certificate, java.security.PublicKey, java.util.Vector, int):void");
    }

    /* access modifiers changed from: protected */
    public void checkRevocation(PKIXParameters pKIXParameters, X509Certificate x509Certificate, Date date, X509Certificate x509Certificate2, PublicKey publicKey, Vector vector, Vector vector2, int i) {
        checkCRLs(pKIXParameters, x509Certificate, date, x509Certificate2, publicKey, vector, i);
    }

    /* access modifiers changed from: protected */
    public void doChecks() {
        if (!this.initialized) {
            throw new IllegalStateException("Object not initialized. Call init() first.");
        } else if (this.notifications == null) {
            int i = this.n;
            this.notifications = new List[(i + 1)];
            this.errors = new List[(i + 1)];
            int i2 = 0;
            while (true) {
                List[] listArr = this.notifications;
                if (i2 < listArr.length) {
                    listArr[i2] = new ArrayList();
                    this.errors[i2] = new ArrayList();
                    i2++;
                } else {
                    checkSignatures();
                    checkNameConstraints();
                    checkPathLength();
                    checkPolicy();
                    checkCriticalExtensions();
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public Vector getCRLDistUrls(CRLDistPoint cRLDistPoint) {
        Vector vector = new Vector();
        if (cRLDistPoint != null) {
            DistributionPoint[] distributionPoints = cRLDistPoint.getDistributionPoints();
            for (DistributionPoint distributionPoint : distributionPoints) {
                DistributionPointName distributionPoint2 = distributionPoint.getDistributionPoint();
                if (distributionPoint2.getType() == 0) {
                    GeneralName[] names = GeneralNames.getInstance(distributionPoint2.getName()).getNames();
                    for (int i = 0; i < names.length; i++) {
                        if (names[i].getTagNo() == 6) {
                            vector.add(((DERIA5String) names[i].getName()).getString());
                        }
                    }
                }
            }
        }
        return vector;
    }

    public CertPath getCertPath() {
        return this.certPath;
    }

    public int getCertPathSize() {
        return this.n;
    }

    public List getErrors(int i) {
        doChecks();
        return this.errors[i + 1];
    }

    public List[] getErrors() {
        doChecks();
        return this.errors;
    }

    public List getNotifications(int i) {
        doChecks();
        return this.notifications[i + 1];
    }

    public List[] getNotifications() {
        doChecks();
        return this.notifications;
    }

    /* access modifiers changed from: protected */
    public Vector getOCSPUrls(AuthorityInformationAccess authorityInformationAccess) {
        Vector vector = new Vector();
        if (authorityInformationAccess != null) {
            AccessDescription[] accessDescriptions = authorityInformationAccess.getAccessDescriptions();
            for (int i = 0; i < accessDescriptions.length; i++) {
                if (accessDescriptions[i].getAccessMethod().equals(AccessDescription.id_ad_ocsp)) {
                    GeneralName accessLocation = accessDescriptions[i].getAccessLocation();
                    if (accessLocation.getTagNo() == 6) {
                        vector.add(((DERIA5String) accessLocation.getName()).getString());
                    }
                }
            }
        }
        return vector;
    }

    public PolicyNode getPolicyTree() {
        doChecks();
        return this.policyTree;
    }

    public PublicKey getSubjectPublicKey() {
        doChecks();
        return this.subjectPublicKey;
    }

    public TrustAnchor getTrustAnchor() {
        doChecks();
        return this.trustAnchor;
    }

    /* access modifiers changed from: protected */
    public Collection getTrustAnchors(X509Certificate x509Certificate, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        X509CertSelector x509CertSelector = new X509CertSelector();
        try {
            x509CertSelector.setSubject(CertPathValidatorUtilities.getEncodedIssuerPrincipal(x509Certificate).getEncoded());
            byte[] extensionValue = x509Certificate.getExtensionValue(Extension.authorityKeyIdentifier.getId());
            if (extensionValue != null) {
                AuthorityKeyIdentifier instance = AuthorityKeyIdentifier.getInstance(ASN1Primitive.fromByteArray(((ASN1OctetString) ASN1Primitive.fromByteArray(extensionValue)).getOctets()));
                x509CertSelector.setSerialNumber(instance.getAuthorityCertSerialNumber());
                byte[] keyIdentifier = instance.getKeyIdentifier();
                if (keyIdentifier != null) {
                    x509CertSelector.setSubjectKeyIdentifier(new DEROctetString(keyIdentifier).getEncoded());
                }
            }
            while (it.hasNext()) {
                TrustAnchor trustAnchor2 = (TrustAnchor) it.next();
                if (trustAnchor2.getTrustedCert() != null) {
                    if (!x509CertSelector.match(trustAnchor2.getTrustedCert())) {
                    }
                } else if (trustAnchor2.getCAName() != null) {
                    if (trustAnchor2.getCAPublicKey() != null) {
                        if (!CertPathValidatorUtilities.getEncodedIssuerPrincipal(x509Certificate).equals(new X500Principal(trustAnchor2.getCAName()))) {
                        }
                    }
                }
                arrayList.add(trustAnchor2);
            }
            return arrayList;
        } catch (IOException unused) {
            throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.trustAnchorIssuerError"));
        }
    }

    public void init(CertPath certPath2, PKIXParameters pKIXParameters) {
        if (!this.initialized) {
            this.initialized = true;
            if (certPath2 != null) {
                this.certPath = certPath2;
                List<? extends Certificate> certificates = certPath2.getCertificates();
                this.certs = certificates;
                this.n = certificates.size();
                if (!this.certs.isEmpty()) {
                    PKIXParameters pKIXParameters2 = (PKIXParameters) pKIXParameters.clone();
                    this.pkixParams = pKIXParameters2;
                    this.validDate = CertPathValidatorUtilities.getValidDate(pKIXParameters2);
                    this.notifications = null;
                    this.errors = null;
                    this.trustAnchor = null;
                    this.subjectPublicKey = null;
                    this.policyTree = null;
                    return;
                }
                throw new CertPathReviewerException(new ErrorBundle(RESOURCE_NAME, "CertPathReviewer.emptyCertPath"));
            }
            throw new NullPointerException("certPath was null");
        }
        throw new IllegalStateException("object is already initialized!");
    }

    public boolean isValidCertPath() {
        doChecks();
        int i = 0;
        while (true) {
            List[] listArr = this.errors;
            if (i >= listArr.length) {
                return true;
            }
            if (!listArr[i].isEmpty()) {
                return false;
            }
            i++;
        }
    }
}
