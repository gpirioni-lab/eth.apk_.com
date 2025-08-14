package org.bouncycastle.asn1.bsi;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface BSIObjectIdentifiers {
    public static final ASN1ObjectIdentifier aes_cbc_cmac;
    public static final ASN1ObjectIdentifier algorithm;
    public static final ASN1ObjectIdentifier bsi_de;
    public static final ASN1ObjectIdentifier ecdsa_plain_RIPEMD160;
    public static final ASN1ObjectIdentifier ecdsa_plain_SHA1;
    public static final ASN1ObjectIdentifier ecdsa_plain_SHA224;
    public static final ASN1ObjectIdentifier ecdsa_plain_SHA256;
    public static final ASN1ObjectIdentifier ecdsa_plain_SHA384;
    public static final ASN1ObjectIdentifier ecdsa_plain_SHA512;
    public static final ASN1ObjectIdentifier ecdsa_plain_signatures;
    public static final ASN1ObjectIdentifier ecka_eg;
    public static final ASN1ObjectIdentifier ecka_eg_SessionKDF;
    public static final ASN1ObjectIdentifier ecka_eg_SessionKDF_3DES;
    public static final ASN1ObjectIdentifier ecka_eg_SessionKDF_AES128;
    public static final ASN1ObjectIdentifier ecka_eg_SessionKDF_AES192;
    public static final ASN1ObjectIdentifier ecka_eg_SessionKDF_AES256;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf_RIPEMD160;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf_SHA1;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf_SHA224;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf_SHA256;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf_SHA384;
    public static final ASN1ObjectIdentifier ecka_eg_X963kdf_SHA512;
    public static final ASN1ObjectIdentifier id_aes128_CBC_CMAC;
    public static final ASN1ObjectIdentifier id_aes192_CBC_CMAC;
    public static final ASN1ObjectIdentifier id_aes256_CBC_CMAC;
    public static final ASN1ObjectIdentifier id_ecc;

    static {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = new ASN1ObjectIdentifier("0.4.0.127.0.7");
        bsi_de = aSN1ObjectIdentifier;
        ASN1ObjectIdentifier branch = aSN1ObjectIdentifier.branch("1.1");
        id_ecc = branch;
        ASN1ObjectIdentifier branch2 = branch.branch("4.1");
        ecdsa_plain_signatures = branch2;
        ecdsa_plain_SHA1 = branch2.branch("1");
        ecdsa_plain_SHA224 = branch2.branch("2");
        ecdsa_plain_SHA256 = branch2.branch("3");
        ecdsa_plain_SHA384 = branch2.branch("4");
        ecdsa_plain_SHA512 = branch2.branch("5");
        ecdsa_plain_RIPEMD160 = branch2.branch("6");
        ASN1ObjectIdentifier branch3 = aSN1ObjectIdentifier.branch("1");
        algorithm = branch3;
        ASN1ObjectIdentifier branch4 = branch.branch("5.1");
        ecka_eg = branch4;
        ASN1ObjectIdentifier branch5 = branch4.branch("1");
        ecka_eg_X963kdf = branch5;
        ecka_eg_X963kdf_SHA1 = branch5.branch("1");
        ecka_eg_X963kdf_SHA224 = branch5.branch("2");
        ecka_eg_X963kdf_SHA256 = branch5.branch("3");
        ecka_eg_X963kdf_SHA384 = branch5.branch("4");
        ecka_eg_X963kdf_SHA512 = branch5.branch("5");
        ecka_eg_X963kdf_RIPEMD160 = branch5.branch("6");
        ASN1ObjectIdentifier branch6 = branch4.branch("2");
        ecka_eg_SessionKDF = branch6;
        ecka_eg_SessionKDF_3DES = branch6.branch("1");
        ecka_eg_SessionKDF_AES128 = branch6.branch("2");
        ecka_eg_SessionKDF_AES192 = branch6.branch("3");
        ecka_eg_SessionKDF_AES256 = branch6.branch("4");
        ASN1ObjectIdentifier branch7 = branch3.branch("1");
        aes_cbc_cmac = branch7;
        id_aes128_CBC_CMAC = branch7.branch("1");
        id_aes192_CBC_CMAC = branch7.branch("1");
        id_aes256_CBC_CMAC = branch7.branch("1");
    }
}
