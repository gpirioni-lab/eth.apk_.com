package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

public abstract class UPCEANReader extends OneDReader {
    static final int[] END_PATTERN = {1, 1, 1, 1, 1, 1};
    static final int[][] L_AND_G_PATTERNS;
    static final int[][] L_PATTERNS;
    static final int[] MIDDLE_PATTERN = {1, 1, 1, 1, 1};
    static final int[] START_END_PATTERN = {1, 1, 1};
    private final StringBuilder decodeRowStringBuffer = new StringBuilder(20);
    private final EANManufacturerOrgSupport eanManSupport = new EANManufacturerOrgSupport();
    private final UPCEANExtensionSupport extensionReader = new UPCEANExtensionSupport();

    /* access modifiers changed from: protected */
    public abstract int decodeMiddle(BitArray bitArray, int[] iArr, StringBuilder sb);

    /* access modifiers changed from: package-private */
    public abstract BarcodeFormat getBarcodeFormat();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        L_PATTERNS = iArr;
        int[][] iArr2 = new int[20][];
        L_AND_G_PATTERNS = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i = 10; i < 20; i++) {
            int[] iArr3 = L_PATTERNS[i - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i2 = 0; i2 < iArr3.length; i2++) {
                iArr4[i2] = iArr3[(iArr3.length - i2) - 1];
            }
            L_AND_G_PATTERNS[i] = iArr4;
        }
    }

    protected UPCEANReader() {
    }

    static int[] findStartGuardPattern(BitArray bitArray) {
        int[] iArr = new int[START_END_PATTERN.length];
        int[] iArr2 = null;
        boolean z = false;
        int i = 0;
        while (!z) {
            int[] iArr3 = START_END_PATTERN;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = findGuardPattern(bitArray, i, false, iArr3, iArr);
            int i2 = iArr2[0];
            int i3 = iArr2[1];
            int i4 = i2 - (i3 - i2);
            if (i4 >= 0) {
                z = bitArray.isRange(i4, i2, false);
            }
            i = i3;
        }
        return iArr2;
    }

    public Result decodeRow(int i, BitArray bitArray, Map map) {
        return decodeRow(i, bitArray, findStartGuardPattern(bitArray), map);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v7, resolved type: int[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.Result decodeRow(int r11, com.google.zxing.common.BitArray r12, int[] r13, java.util.Map r14) {
        /*
            r10 = this;
            if (r14 != 0) goto L_0x0003
            goto L_0x000c
        L_0x0003:
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r0 = r14.get(r0)
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(r0)
        L_0x000c:
            java.lang.StringBuilder r0 = r10.decodeRowStringBuffer
            r1 = 0
            r0.setLength(r1)
            int r2 = r10.decodeMiddle(r12, r13, r0)
            int[] r2 = r10.decodeEnd(r12, r2)
            r3 = 1
            r4 = r2[r3]
            r5 = r2[r1]
            int r5 = r4 - r5
            int r5 = r5 + r4
            int r6 = r12.getSize()
            if (r5 >= r6) goto L_0x00d8
            boolean r4 = r12.isRange(r4, r5, r1)
            if (r4 == 0) goto L_0x00d8
            java.lang.String r0 = r0.toString()
            int r4 = r0.length()
            r5 = 8
            if (r4 < r5) goto L_0x00d3
            boolean r4 = r10.checkChecksum(r0)
            if (r4 == 0) goto L_0x00ce
            r4 = r13[r3]
            r13 = r13[r1]
            int r4 = r4 + r13
            float r13 = (float) r4
            r4 = 1073741824(0x40000000, float:2.0)
            float r13 = r13 / r4
            r5 = r2[r3]
            r6 = r2[r1]
            int r5 = r5 + r6
            float r5 = (float) r5
            float r5 = r5 / r4
            com.google.zxing.BarcodeFormat r4 = r10.getBarcodeFormat()
            com.google.zxing.Result r6 = new com.google.zxing.Result
            r7 = 2
            com.google.zxing.ResultPoint[] r7 = new com.google.zxing.ResultPoint[r7]
            com.google.zxing.ResultPoint r8 = new com.google.zxing.ResultPoint
            float r9 = (float) r11
            r8.<init>(r13, r9)
            r7[r1] = r8
            com.google.zxing.ResultPoint r13 = new com.google.zxing.ResultPoint
            r13.<init>(r5, r9)
            r7[r3] = r13
            r13 = 0
            r6.<init>(r0, r13, r7, r4)
            com.google.zxing.oned.UPCEANExtensionSupport r5 = r10.extensionReader     // Catch:{ ReaderException -> 0x0094 }
            r2 = r2[r3]     // Catch:{ ReaderException -> 0x0094 }
            com.google.zxing.Result r11 = r5.decodeRow(r11, r12, r2)     // Catch:{ ReaderException -> 0x0094 }
            com.google.zxing.ResultMetadataType r12 = com.google.zxing.ResultMetadataType.UPC_EAN_EXTENSION     // Catch:{ ReaderException -> 0x0094 }
            java.lang.String r2 = r11.getText()     // Catch:{ ReaderException -> 0x0094 }
            r6.putMetadata(r12, r2)     // Catch:{ ReaderException -> 0x0094 }
            java.util.Map r12 = r11.getResultMetadata()     // Catch:{ ReaderException -> 0x0094 }
            r6.putAllMetadata(r12)     // Catch:{ ReaderException -> 0x0094 }
            com.google.zxing.ResultPoint[] r12 = r11.getResultPoints()     // Catch:{ ReaderException -> 0x0094 }
            r6.addResultPoints(r12)     // Catch:{ ReaderException -> 0x0094 }
            java.lang.String r11 = r11.getText()     // Catch:{ ReaderException -> 0x0094 }
            int r11 = r11.length()     // Catch:{ ReaderException -> 0x0094 }
            goto L_0x0095
        L_0x0094:
            r11 = r1
        L_0x0095:
            if (r14 != 0) goto L_0x0098
            goto L_0x00a1
        L_0x0098:
            com.google.zxing.DecodeHintType r12 = com.google.zxing.DecodeHintType.ALLOWED_EAN_EXTENSIONS
            java.lang.Object r12 = r14.get(r12)
            r13 = r12
            int[] r13 = (int[]) r13
        L_0x00a1:
            if (r13 == 0) goto L_0x00b8
            int r12 = r13.length
            r14 = r1
        L_0x00a5:
            if (r14 >= r12) goto L_0x00b0
            r2 = r13[r14]
            if (r11 != r2) goto L_0x00ad
            r1 = r3
            goto L_0x00b0
        L_0x00ad:
            int r14 = r14 + 1
            goto L_0x00a5
        L_0x00b0:
            if (r1 == 0) goto L_0x00b3
            goto L_0x00b8
        L_0x00b3:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        L_0x00b8:
            com.google.zxing.BarcodeFormat r11 = com.google.zxing.BarcodeFormat.EAN_13
            if (r4 == r11) goto L_0x00c0
            com.google.zxing.BarcodeFormat r11 = com.google.zxing.BarcodeFormat.UPC_A
            if (r4 != r11) goto L_0x00cd
        L_0x00c0:
            com.google.zxing.oned.EANManufacturerOrgSupport r11 = r10.eanManSupport
            java.lang.String r11 = r11.lookupCountryIdentifier(r0)
            if (r11 == 0) goto L_0x00cd
            com.google.zxing.ResultMetadataType r12 = com.google.zxing.ResultMetadataType.POSSIBLE_COUNTRY
            r6.putMetadata(r12, r11)
        L_0x00cd:
            return r6
        L_0x00ce:
            com.google.zxing.ChecksumException r11 = com.google.zxing.ChecksumException.getChecksumInstance()
            throw r11
        L_0x00d3:
            com.google.zxing.FormatException r11 = com.google.zxing.FormatException.getFormatInstance()
            throw r11
        L_0x00d8:
            com.google.zxing.NotFoundException r11 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.UPCEANReader.decodeRow(int, com.google.zxing.common.BitArray, int[], java.util.Map):com.google.zxing.Result");
    }

    /* access modifiers changed from: package-private */
    public boolean checkChecksum(String str) {
        return checkStandardUPCEANChecksum(str);
    }

    static boolean checkStandardUPCEANChecksum(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i = length - 1;
        return getStandardUPCEANChecksum(charSequence.subSequence(0, i)) == Character.digit(charSequence.charAt(i), 10);
    }

    static int getStandardUPCEANChecksum(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        for (int i2 = length - 1; i2 >= 0; i2 -= 2) {
            int charAt = charSequence.charAt(i2) - '0';
            if (charAt < 0 || charAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i += charAt;
        }
        int i3 = i * 3;
        for (int i4 = length - 2; i4 >= 0; i4 -= 2) {
            int charAt2 = charSequence.charAt(i4) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i3 += charAt2;
        }
        return (1000 - i3) % 10;
    }

    /* access modifiers changed from: package-private */
    public int[] decodeEnd(BitArray bitArray, int i) {
        return findGuardPattern(bitArray, i, false, START_END_PATTERN);
    }

    static int[] findGuardPattern(BitArray bitArray, int i, boolean z, int[] iArr) {
        return findGuardPattern(bitArray, i, z, iArr, new int[iArr.length]);
    }

    private static int[] findGuardPattern(BitArray bitArray, int i, boolean z, int[] iArr, int[] iArr2) {
        int size = bitArray.getSize();
        int nextUnset = z ? bitArray.getNextUnset(i) : bitArray.getNextSet(i);
        int length = iArr.length;
        boolean z2 = z;
        int i2 = 0;
        int i3 = nextUnset;
        while (nextUnset < size) {
            if (bitArray.get(nextUnset) != z2) {
                iArr2[i2] = iArr2[i2] + 1;
            } else {
                if (i2 != length - 1) {
                    i2++;
                } else if (OneDReader.patternMatchVariance(iArr2, iArr, 0.7f) < 0.48f) {
                    return new int[]{i3, nextUnset};
                } else {
                    i3 += iArr2[0] + iArr2[1];
                    int i4 = i2 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i4);
                    iArr2[i4] = 0;
                    iArr2[i2] = 0;
                    i2--;
                }
                iArr2[i2] = 1;
                z2 = !z2;
            }
            nextUnset++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    static int decodeDigit(BitArray bitArray, int[] iArr, int i, int[][] iArr2) {
        OneDReader.recordPattern(bitArray, i, iArr);
        int length = iArr2.length;
        float f = 0.48f;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            float patternMatchVariance = OneDReader.patternMatchVariance(iArr, iArr2[i3], 0.7f);
            if (patternMatchVariance < f) {
                i2 = i3;
                f = patternMatchVariance;
            }
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
