package com.google.zxing.datamatrix.decoder;

import com.google.zxing.FormatException;
import org.bouncycastle.crypto.tls.CipherSuite;
import org.bouncycastle.math.ec.rfc8032.Ed448;

public final class Version {
    private static final Version[] VERSIONS = buildVersions();
    private final int dataRegionSizeColumns;
    private final int dataRegionSizeRows;
    private final ECBlocks ecBlocks;
    private final int symbolSizeColumns;
    private final int symbolSizeRows;
    private final int totalCodewords;
    private final int versionNumber;

    private Version(int i, int i2, int i3, int i4, int i5, ECBlocks eCBlocks) {
        this.versionNumber = i;
        this.symbolSizeRows = i2;
        this.symbolSizeColumns = i3;
        this.dataRegionSizeRows = i4;
        this.dataRegionSizeColumns = i5;
        this.ecBlocks = eCBlocks;
        int eCCodewords = eCBlocks.getECCodewords();
        int i6 = 0;
        for (ECB ecb : eCBlocks.getECBlocks()) {
            i6 += ecb.getCount() * (ecb.getDataCodewords() + eCCodewords);
        }
        this.totalCodewords = i6;
    }

    public int getVersionNumber() {
        return this.versionNumber;
    }

    public int getSymbolSizeRows() {
        return this.symbolSizeRows;
    }

    public int getSymbolSizeColumns() {
        return this.symbolSizeColumns;
    }

    public int getDataRegionSizeRows() {
        return this.dataRegionSizeRows;
    }

    public int getDataRegionSizeColumns() {
        return this.dataRegionSizeColumns;
    }

    public int getTotalCodewords() {
        return this.totalCodewords;
    }

    /* access modifiers changed from: package-private */
    public ECBlocks getECBlocks() {
        return this.ecBlocks;
    }

    public static Version getVersionForDimensions(int i, int i2) {
        if ((i & 1) == 0 && (i2 & 1) == 0) {
            for (Version version : VERSIONS) {
                if (version.symbolSizeRows == i && version.symbolSizeColumns == i2) {
                    return version;
                }
            }
            throw FormatException.getFormatInstance();
        }
        throw FormatException.getFormatInstance();
    }

    static final class ECBlocks {
        private final ECB[] ecBlocks;
        private final int ecCodewords;

        private ECBlocks(int i, ECB ecb) {
            this.ecCodewords = i;
            this.ecBlocks = new ECB[]{ecb};
        }

        private ECBlocks(int i, ECB ecb, ECB ecb2) {
            this.ecCodewords = i;
            this.ecBlocks = new ECB[]{ecb, ecb2};
        }

        /* access modifiers changed from: package-private */
        public int getECCodewords() {
            return this.ecCodewords;
        }

        /* access modifiers changed from: package-private */
        public ECB[] getECBlocks() {
            return this.ecBlocks;
        }
    }

    static final class ECB {
        private final int count;
        private final int dataCodewords;

        private ECB(int i, int i2) {
            this.count = i;
            this.dataCodewords = i2;
        }

        /* access modifiers changed from: package-private */
        public int getCount() {
            return this.count;
        }

        /* access modifiers changed from: package-private */
        public int getDataCodewords() {
            return this.dataCodewords;
        }
    }

    public String toString() {
        return String.valueOf(this.versionNumber);
    }

    private static Version[] buildVersions() {
        Version version = r0;
        Version version2 = new Version(1, 10, 10, 8, 8, new ECBlocks(5, new ECB(1, 3)));
        Version version3 = r16;
        Version version4 = new Version(2, 12, 12, 10, 10, new ECBlocks(7, new ECB(1, 5)));
        Version version5 = r22;
        Version version6 = new Version(3, 14, 14, 12, 12, new ECBlocks(10, new ECB(1, 8)));
        Version version7 = r28;
        Version version8 = new Version(4, 16, 16, 14, 14, new ECBlocks(12, new ECB(1, 12)));
        Version version9 = r16;
        Version version10 = new Version(5, 18, 18, 16, 16, new ECBlocks(14, new ECB(1, 18)));
        Version version11 = r22;
        Version version12 = new Version(6, 20, 20, 18, 18, new ECBlocks(18, new ECB(1, 22)));
        Version version13 = r35;
        Version version14 = new Version(7, 22, 22, 20, 20, new ECBlocks(20, new ECB(1, 30)));
        Version version15 = r16;
        Version version16 = new Version(8, 24, 24, 22, 22, new ECBlocks(24, new ECB(1, 36)));
        Version version17 = r22;
        Version version18 = new Version(9, 26, 26, 24, 24, new ECBlocks(28, new ECB(1, 44)));
        Version version19 = r44;
        Version version20 = new Version(10, 32, 32, 14, 14, new ECBlocks(36, new ECB(1, 62)));
        Version version21 = r18;
        Version version22 = new Version(11, 36, 36, 16, 16, new ECBlocks(42, new ECB(1, 86)));
        Version version23 = r24;
        Version version24 = new Version(12, 40, 40, 18, 18, new ECBlocks(48, new ECB(1, Ed448.SIGNATURE_SIZE)));
        Version version25 = r44;
        Version version26 = new Version(13, 44, 44, 20, 20, new ECBlocks(56, new ECB(1, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA)));
        Version version27 = r50;
        Version version28 = new Version(14, 48, 48, 22, 22, new ECBlocks(68, new ECB(1, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256)));
        Version version29 = r56;
        Version version30 = new Version(15, 52, 52, 24, 24, new ECBlocks(42, new ECB(2, 102)));
        Version version31 = r44;
        Version version32 = new Version(16, 64, 64, 14, 14, new ECBlocks(56, new ECB(2, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA)));
        Version version33 = r50;
        Version version34 = new Version(17, 72, 72, 16, 16, new ECBlocks(36, new ECB(4, 92)));
        Version version35 = r56;
        Version version36 = new Version(18, 80, 80, 18, 18, new ECBlocks(48, new ECB(4, Ed448.SIGNATURE_SIZE)));
        Version version37 = r44;
        Version version38 = new Version(19, 88, 88, 20, 20, new ECBlocks(56, new ECB(4, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA)));
        Version version39 = r50;
        Version version40 = new Version(20, 96, 96, 22, 22, new ECBlocks(68, new ECB(4, CipherSuite.TLS_PSK_WITH_AES_128_CBC_SHA256)));
        Version version41 = r56;
        Version version42 = new Version(21, 104, 104, 24, 24, new ECBlocks(56, new ECB(6, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA)));
        Version version43 = r44;
        Version version44 = new Version(22, 120, 120, 18, 18, new ECBlocks(68, new ECB(6, CipherSuite.TLS_PSK_WITH_AES_256_CBC_SHA384)));
        Version version45 = r50;
        Version version46 = new Version(23, CipherSuite.TLS_RSA_WITH_CAMELLIA_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_CAMELLIA_256_CBC_SHA, 20, 20, new ECBlocks(62, new ECB(8, CipherSuite.TLS_DHE_DSS_WITH_AES_256_GCM_SHA384)));
        Version version47 = r56;
        Version version48 = new Version(24, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA, CipherSuite.TLS_DHE_PSK_WITH_AES_128_CBC_SHA, 22, 22, new ECBlocks(62, new ECB(8, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256), new ECB(2, CipherSuite.TLS_DH_anon_WITH_SEED_CBC_SHA)));
        Version version49 = r44;
        Version version50 = new Version(25, 8, 18, 6, 16, new ECBlocks(7, new ECB(1, 5)));
        Version version51 = r50;
        Version version52 = new Version(26, 8, 32, 6, 14, new ECBlocks(11, new ECB(1, 10)));
        Version version53 = r56;
        Version version54 = new Version(27, 12, 26, 10, 24, new ECBlocks(14, new ECB(1, 16)));
        Version version55 = r44;
        Version version56 = new Version(28, 12, 36, 10, 16, new ECBlocks(18, new ECB(1, 22)));
        Version version57 = r50;
        Version version58 = new Version(29, 16, 36, 14, 16, new ECBlocks(24, new ECB(1, 32)));
        Version version59 = r41;
        Version version60 = new Version(30, 16, 48, 14, 22, new ECBlocks(28, new ECB(1, 49)));
        return new Version[]{version, version3, version5, version7, version9, version11, version13, version15, version17, version19, version21, version23, version25, version27, version29, version31, version33, version35, version37, version39, version41, version43, version45, version47, version49, version51, version53, version55, version57, version59};
    }
}
