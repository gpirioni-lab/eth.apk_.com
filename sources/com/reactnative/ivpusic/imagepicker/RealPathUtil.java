package com.reactnative.ivpusic.imagepicker;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

abstract class RealPathUtil {
    static String getRealPathFromURI(Context context, Uri uri) {
        if ("content".equalsIgnoreCase(uri.getScheme())) {
            if (isGooglePhotosUri(uri)) {
                return uri.getLastPathSegment();
            }
            return getDataColumn(context, uri, (String) null, (String[]) null);
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        } else {
            return null;
        }
    }

    private static File writeToFile(Context context, String str, Uri uri) {
        String str2 = context.getCacheDir() + "/react-native-image-crop-picker";
        new File(str2).mkdir();
        File file = new File(new File(str2), str.substring(str.lastIndexOf(47) + 1));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[PKIFailureInfo.certRevoked];
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            while (true) {
                int read = openInputStream.read(bArr, 0, PKIFailureInfo.certRevoked);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
                fileOutputStream.flush();
            }
            fileOutputStream.close();
            openInputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return file;
    }

    /* JADX WARNING: type inference failed for: r8v4, types: [java.lang.String] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String getDataColumn(android.content.Context r9, android.net.Uri r10, java.lang.String r11, java.lang.String[] r12) {
        /*
            java.lang.String r0 = "_data"
            java.lang.String r1 = "_display_name"
            java.lang.String[] r4 = new java.lang.String[]{r0, r1}
            r8 = 0
            android.content.ContentResolver r2 = r9.getContentResolver()     // Catch:{ all -> 0x004f }
            r7 = 0
            r3 = r10
            r5 = r11
            r6 = r12
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x004f }
            if (r11 == 0) goto L_0x0049
            boolean r12 = r11.moveToFirst()     // Catch:{ all -> 0x0046 }
            if (r12 == 0) goto L_0x0049
            int r12 = r11.getColumnIndex(r0)     // Catch:{ all -> 0x0046 }
            r0 = -1
            if (r12 <= r0) goto L_0x0028
            java.lang.String r8 = r11.getString(r12)     // Catch:{ all -> 0x0046 }
        L_0x0028:
            if (r8 == 0) goto L_0x0032
            java.lang.String r9 = r11.getString(r12)     // Catch:{ all -> 0x0046 }
            r11.close()
            return r9
        L_0x0032:
            int r12 = r11.getColumnIndexOrThrow(r1)     // Catch:{ all -> 0x0046 }
            java.lang.String r12 = r11.getString(r12)     // Catch:{ all -> 0x0046 }
            java.io.File r9 = writeToFile(r9, r12, r10)     // Catch:{ all -> 0x0046 }
            java.lang.String r9 = r9.getAbsolutePath()     // Catch:{ all -> 0x0046 }
            r11.close()
            return r9
        L_0x0046:
            r9 = move-exception
            r8 = r11
            goto L_0x0050
        L_0x0049:
            if (r11 == 0) goto L_0x004e
            r11.close()
        L_0x004e:
            return r8
        L_0x004f:
            r9 = move-exception
        L_0x0050:
            if (r8 == 0) goto L_0x0055
            r8.close()
        L_0x0055:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnative.ivpusic.imagepicker.RealPathUtil.getDataColumn(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    private static boolean isGooglePhotosUri(Uri uri) {
        return "com.google.android.apps.photos.content".equals(uri.getAuthority());
    }
}
