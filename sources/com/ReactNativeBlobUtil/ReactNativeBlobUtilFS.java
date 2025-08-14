package com.ReactNativeBlobUtil;

import android.content.res.AssetFileDescriptor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.ReactNativeBlobUtil.Utils.PathResolver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

class ReactNativeBlobUtilFS {
    private static HashMap fileStreams = new HashMap();
    private DeviceEventManagerModule.RCTDeviceEventEmitter emitter;
    private String encoding = "base64";
    private ReactApplicationContext mCtx;
    private OutputStream writeStreamInstance = null;

    ReactNativeBlobUtilFS(ReactApplicationContext reactApplicationContext) {
        this.mCtx = reactApplicationContext;
        this.emitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c8 A[Catch:{ all -> 0x00e9, FileNotFoundException -> 0x00f7, Exception -> 0x00ee }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00cd A[Catch:{ all -> 0x00e9, FileNotFoundException -> 0x00f7, Exception -> 0x00ee }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void writeFile(java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, com.facebook.react.bridge.Promise r10) {
        /*
            java.lang.String r0 = "EUNSPECIFIED"
            java.lang.String r1 = "File '"
            java.lang.String r2 = "ENOENT"
            java.io.File r3 = new java.io.File     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r3.<init>(r6)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.io.File r4 = r3.getParentFile()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            boolean r5 = r3.exists()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r5 != 0) goto L_0x0061
            if (r4 == 0) goto L_0x0043
            boolean r5 = r4.exists()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r5 != 0) goto L_0x0043
            boolean r5 = r4.mkdirs()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r5 != 0) goto L_0x0043
            boolean r4 = r4.exists()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r4 != 0) goto L_0x0043
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r7.<init>()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r8 = "Failed to create parent directory of '"
            r7.append(r8)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r7.append(r6)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r8 = "'"
            r7.append(r8)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r7 = r7.toString()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r10.reject((java.lang.String) r0, (java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            return
        L_0x0043:
            boolean r4 = r3.createNewFile()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r4 != 0) goto L_0x0061
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r7.<init>()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r7.append(r1)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r7.append(r6)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r8 = "' does not exist and could not be created"
            r7.append(r8)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r7 = r7.toString()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r10.reject((java.lang.String) r2, (java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            return
        L_0x0061:
            java.lang.String r4 = "uri"
            boolean r4 = r7.equalsIgnoreCase(r4)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r4 == 0) goto L_0x00d1
            java.lang.String r7 = normalizePath(r8)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.io.File r8 = new java.io.File     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.<init>(r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            boolean r4 = r8.exists()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            if (r4 != 0) goto L_0x009b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.<init>()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r9 = "No such file '"
            r8.append(r9)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.append(r6)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r9 = "' ('"
            r8.append(r9)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.append(r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r7 = "')"
            r8.append(r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.lang.String r7 = r8.toString()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r10.reject((java.lang.String) r2, (java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            return
        L_0x009b:
            r7 = 10240(0x2800, float:1.4349E-41)
            byte[] r7 = new byte[r7]     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r4 = 0
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ all -> 0x00c4 }
            r5.<init>(r8)     // Catch:{ all -> 0x00c4 }
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch:{ all -> 0x00c0 }
            r8.<init>(r3, r9)     // Catch:{ all -> 0x00c0 }
            r9 = 0
            r3 = r9
        L_0x00ac:
            int r4 = r5.read(r7)     // Catch:{ all -> 0x00be }
            if (r4 <= 0) goto L_0x00b7
            r8.write(r7, r9, r4)     // Catch:{ all -> 0x00be }
            int r3 = r3 + r4
            goto L_0x00ac
        L_0x00b7:
            r5.close()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.close()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            goto L_0x00e1
        L_0x00be:
            r7 = move-exception
            goto L_0x00c2
        L_0x00c0:
            r7 = move-exception
            r8 = r4
        L_0x00c2:
            r4 = r5
            goto L_0x00c6
        L_0x00c4:
            r7 = move-exception
            r8 = r4
        L_0x00c6:
            if (r4 == 0) goto L_0x00cb
            r4.close()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
        L_0x00cb:
            if (r8 == 0) goto L_0x00d0
            r8.close()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
        L_0x00d0:
            throw r7     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
        L_0x00d1:
            byte[] r7 = stringToBytes(r8, r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            java.io.FileOutputStream r8 = new java.io.FileOutputStream     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.<init>(r3, r9)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r8.write(r7)     // Catch:{ all -> 0x00e9 }
            int r3 = r7.length     // Catch:{ all -> 0x00e9 }
            r8.close()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
        L_0x00e1:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            r10.resolve(r7)     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            goto L_0x010e
        L_0x00e9:
            r7 = move-exception
            r8.close()     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
            throw r7     // Catch:{ FileNotFoundException -> 0x00f7, Exception -> 0x00ee }
        L_0x00ee:
            r6 = move-exception
            java.lang.String r6 = r6.getLocalizedMessage()
            r10.reject((java.lang.String) r0, (java.lang.String) r6)
            goto L_0x010e
        L_0x00f7:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r1)
            r7.append(r6)
            java.lang.String r6 = "' does not exist and could not be created, or it is a directory"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r10.reject((java.lang.String) r2, (java.lang.String) r6)
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.writeFile(java.lang.String, java.lang.String, java.lang.String, boolean, com.facebook.react.bridge.Promise):void");
    }

    static void writeFile(String str, ReadableArray readableArray, boolean z, Promise promise) {
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                    promise.reject("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                } else if (!file.createNewFile()) {
                    promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            fileOutputStream = new FileOutputStream(file, z);
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            fileOutputStream.write(bArr);
            fileOutputStream.close();
            promise.resolve(Integer.valueOf(readableArray.size()));
        } catch (FileNotFoundException unused) {
            promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
        } catch (Exception e) {
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0076 A[Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0093 A[Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00cf A[Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f9 A[Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void readFile(java.lang.String r7, java.lang.String r8, com.facebook.react.bridge.Promise r9) {
        /*
            java.lang.String r0 = "bundle-assets://"
            java.lang.String r1 = normalizePath(r7)
            if (r1 == 0) goto L_0x0009
            r7 = r1
        L_0x0009:
            java.lang.String r2 = "EUNSPECIFIED"
            r3 = 0
            if (r1 == 0) goto L_0x003d
            boolean r4 = r1.startsWith(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            if (r4 == 0) goto L_0x003d
            java.lang.String r1 = ""
            java.lang.String r0 = r7.replace(r0, r1)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            com.facebook.react.bridge.ReactApplicationContext r1 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            android.content.res.AssetManager r1 = r1.getAssets()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            android.content.res.AssetFileDescriptor r1 = r1.openFd(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            long r4 = r1.getLength()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r1 = (int) r4     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            byte[] r4 = new byte[r1]     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            com.facebook.react.bridge.ReactApplicationContext r5 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            java.io.InputStream r0 = r5.open(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r5 = r0.read(r4, r3, r1)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r0.close()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            goto L_0x0074
        L_0x003d:
            if (r1 != 0) goto L_0x005b
            com.facebook.react.bridge.ReactApplicationContext r0 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            android.net.Uri r1 = android.net.Uri.parse(r7)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            java.io.InputStream r0 = r0.openInputStream(r1)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r1 = r0.available()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            byte[] r4 = new byte[r1]     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r5 = r0.read(r4)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r0.close()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            goto L_0x0074
        L_0x005b:
            java.io.File r0 = new java.io.File     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r0.<init>(r7)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            long r4 = r0.length()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r1 = (int) r4     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            byte[] r4 = new byte[r1]     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r5.<init>(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r0 = r5.read(r4)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r5.close()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r5 = r0
        L_0x0074:
            if (r5 >= r1) goto L_0x0093
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r8.<init>()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            java.lang.String r0 = "Read only "
            r8.append(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r8.append(r5)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            java.lang.String r0 = " bytes of "
            r8.append(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r8.append(r1)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            java.lang.String r8 = r8.toString()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r9.reject((java.lang.String) r2, (java.lang.String) r8)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            return
        L_0x0093:
            java.lang.String r8 = r8.toLowerCase()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r0 = r8.hashCode()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r1 = -1396204209(0xffffffffacc79d4f, float:-5.673385E-12)
            r5 = 2
            r6 = 1
            if (r0 == r1) goto L_0x00c2
            r1 = 3600241(0x36ef71, float:5.045012E-39)
            if (r0 == r1) goto L_0x00b7
            r1 = 93106001(0x58caf51, float:1.3229938E-35)
            if (r0 == r1) goto L_0x00ad
            goto L_0x00cc
        L_0x00ad:
            java.lang.String r0 = "ascii"
            boolean r8 = r8.equals(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            if (r8 == 0) goto L_0x00cc
            r8 = r6
            goto L_0x00cd
        L_0x00b7:
            java.lang.String r0 = "utf8"
            boolean r8 = r8.equals(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            if (r8 == 0) goto L_0x00cc
            r8 = r5
            goto L_0x00cd
        L_0x00c2:
            java.lang.String r0 = "base64"
            boolean r8 = r8.equals(r0)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            if (r8 == 0) goto L_0x00cc
            r8 = r3
            goto L_0x00cd
        L_0x00cc:
            r8 = -1
        L_0x00cd:
            if (r8 == 0) goto L_0x00f9
            if (r8 == r6) goto L_0x00e6
            if (r8 == r5) goto L_0x00dd
            java.lang.String r8 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r8.<init>(r4)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r9.resolve(r8)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            goto L_0x0152
        L_0x00dd:
            java.lang.String r8 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r8.<init>(r4)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r9.resolve(r8)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            goto L_0x0152
        L_0x00e6:
            com.facebook.react.bridge.WritableArray r8 = com.facebook.react.bridge.Arguments.createArray()     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r0 = r4.length     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
        L_0x00eb:
            if (r3 >= r0) goto L_0x00f5
            byte r1 = r4[r3]     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r8.pushInt(r1)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            int r3 = r3 + 1
            goto L_0x00eb
        L_0x00f5:
            r9.resolve(r8)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            goto L_0x0152
        L_0x00f9:
            java.lang.String r8 = android.util.Base64.encodeToString(r4, r5)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            r9.resolve(r8)     // Catch:{ FileNotFoundException -> 0x010a, Exception -> 0x0101 }
            goto L_0x0152
        L_0x0101:
            r7 = move-exception
            java.lang.String r7 = r7.getLocalizedMessage()
            r9.reject((java.lang.String) r2, (java.lang.String) r7)
            goto L_0x0152
        L_0x010a:
            r8 = move-exception
            java.lang.String r8 = r8.getLocalizedMessage()
            java.lang.String r0 = "EISDIR"
            boolean r1 = r8.contains(r0)
            if (r1 == 0) goto L_0x0134
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expecting a file but '"
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = "' is a directory; "
            r1.append(r7)
            r1.append(r8)
            java.lang.String r7 = r1.toString()
            r9.reject((java.lang.String) r0, (java.lang.String) r7)
            goto L_0x0152
        L_0x0134:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No such file '"
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = "'; "
            r0.append(r7)
            r0.append(r8)
            java.lang.String r7 = r0.toString()
            java.lang.String r8 = "ENOENT"
            r9.reject((java.lang.String) r8, (java.lang.String) r7)
        L_0x0152:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.readFile(java.lang.String, java.lang.String, com.facebook.react.bridge.Promise):void");
    }

    static Map getSystemfolders(ReactApplicationContext reactApplicationContext) {
        HashMap hashMap = new HashMap();
        hashMap.put("DocumentDir", getFilesDirPath(reactApplicationContext));
        hashMap.put("CacheDir", getCacheDirPath(reactApplicationContext));
        hashMap.put("DCIMDir", getExternalFilesDirPath(reactApplicationContext, Environment.DIRECTORY_DCIM));
        hashMap.put("PictureDir", getExternalFilesDirPath(reactApplicationContext, Environment.DIRECTORY_PICTURES));
        hashMap.put("MusicDir", getExternalFilesDirPath(reactApplicationContext, Environment.DIRECTORY_MUSIC));
        hashMap.put("DownloadDir", getExternalFilesDirPath(reactApplicationContext, Environment.DIRECTORY_DOWNLOADS));
        hashMap.put("MovieDir", getExternalFilesDirPath(reactApplicationContext, Environment.DIRECTORY_MOVIES));
        hashMap.put("RingtoneDir", getExternalFilesDirPath(reactApplicationContext, Environment.DIRECTORY_RINGTONES));
        if (Environment.getExternalStorageState().equals("mounted")) {
            hashMap.put("SDCardDir", getExternalFilesDirPath(reactApplicationContext, (String) null));
            File externalFilesDir = reactApplicationContext.getExternalFilesDir((String) null);
            if (externalFilesDir == null || externalFilesDir.getParentFile() == null) {
                hashMap.put("SDCardApplicationDir", "");
            } else {
                hashMap.put("SDCardApplicationDir", externalFilesDir.getParentFile().getAbsolutePath());
            }
        }
        hashMap.put("MainBundleDir", reactApplicationContext.getApplicationInfo().dataDir);
        return hashMap;
    }

    static String getExternalFilesDirPath(ReactApplicationContext reactApplicationContext, String str) {
        File externalFilesDir = reactApplicationContext.getExternalFilesDir(str);
        return externalFilesDir != null ? externalFilesDir.getAbsolutePath() : "";
    }

    static String getFilesDirPath(ReactApplicationContext reactApplicationContext) {
        File filesDir = reactApplicationContext.getFilesDir();
        return filesDir != null ? filesDir.getAbsolutePath() : "";
    }

    static String getCacheDirPath(ReactApplicationContext reactApplicationContext) {
        File cacheDir = reactApplicationContext.getCacheDir();
        return cacheDir != null ? cacheDir.getAbsolutePath() : "";
    }

    public static void getSDCardDir(ReactApplicationContext reactApplicationContext, Promise promise) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                promise.resolve(reactApplicationContext.getExternalFilesDir((String) null).getAbsolutePath());
            } catch (Exception e) {
                promise.reject("ReactNativeBlobUtil.getSDCardDir", e.getLocalizedMessage());
            }
        } else {
            promise.reject("ReactNativeBlobUtil.getSDCardDir", "External storage not mounted");
        }
    }

    public static void getSDCardApplicationDir(ReactApplicationContext reactApplicationContext, Promise promise) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                promise.resolve(reactApplicationContext.getExternalFilesDir((String) null).getParentFile().getAbsolutePath());
            } catch (Exception e) {
                promise.reject("ReactNativeBlobUtil.getSDCardApplicationDir", e.getLocalizedMessage());
            }
        } else {
            promise.reject("ReactNativeBlobUtil.getSDCardApplicationDir", "External storage not mounted");
        }
    }

    static String getTmpPath(String str) {
        return ReactNativeBlobUtil.RCTContext.getFilesDir() + "/ReactNativeBlobUtilTmp_" + str;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0068 A[SYNTHETIC, Splitter:B:23:0x0068] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009b A[Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0114 A[Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void readStream(java.lang.String r17, java.lang.String r18, int r19, int r20, java.lang.String r21) {
        /*
            r16 = this;
            r1 = r16
            r2 = r18
            r0 = r20
            r3 = r21
            java.lang.String r4 = "bundle-assets://"
            java.lang.String r5 = "base64"
            java.lang.String r6 = "error"
            java.lang.String r7 = normalizePath(r17)
            if (r7 == 0) goto L_0x0016
            r8 = r7
            goto L_0x0018
        L_0x0016:
            r8 = r17
        L_0x0018:
            boolean r9 = r2.equalsIgnoreCase(r5)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r9 == 0) goto L_0x0021
            r9 = 4095(0xfff, float:5.738E-42)
            goto L_0x0023
        L_0x0021:
            r9 = 4096(0x1000, float:5.74E-42)
        L_0x0023:
            if (r19 <= 0) goto L_0x0027
            r9 = r19
        L_0x0027:
            java.lang.String r10 = ""
            if (r7 == 0) goto L_0x0040
            boolean r11 = r8.startsWith(r4)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r11 == 0) goto L_0x0040
            com.facebook.react.bridge.ReactApplicationContext r7 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            android.content.res.AssetManager r7 = r7.getAssets()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.lang.String r4 = r8.replace(r4, r10)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.io.InputStream r4 = r7.open(r4)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x005b
        L_0x0040:
            if (r7 != 0) goto L_0x0051
            com.facebook.react.bridge.ReactApplicationContext r4 = com.ReactNativeBlobUtil.ReactNativeBlobUtil.RCTContext     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            android.net.Uri r7 = android.net.Uri.parse(r8)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.io.InputStream r4 = r4.openInputStream(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x005b
        L_0x0051:
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.io.File r7 = new java.io.File     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r7.<init>(r8)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r4.<init>(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
        L_0x005b:
            java.lang.String r7 = "utf8"
            boolean r7 = r2.equalsIgnoreCase(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r11 = -1
            java.lang.String r12 = "data"
            r13 = 0
            if (r7 == 0) goto L_0x009b
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.lang.String r7 = "UTF-8"
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r5.<init>(r4, r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.io.BufferedReader r7 = new java.io.BufferedReader     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r7.<init>(r5, r9)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            char[] r14 = new char[r9]     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
        L_0x007a:
            int r15 = r7.read(r14, r13, r9)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r15 == r11) goto L_0x0094
            java.lang.String r15 = new java.lang.String     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r15.<init>(r14)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r1.emitStreamEvent((java.lang.String) r3, (java.lang.String) r12, (java.lang.String) r15)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r0 <= 0) goto L_0x0090
            r15 = r14
            long r13 = (long) r0     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            android.os.SystemClock.sleep(r13)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x0091
        L_0x0090:
            r15 = r14
        L_0x0091:
            r14 = r15
            r13 = 0
            goto L_0x007a
        L_0x0094:
            r7.close()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r5.close()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x00c4
        L_0x009b:
            java.lang.String r7 = "ascii"
            boolean r7 = r2.equalsIgnoreCase(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r7 == 0) goto L_0x00c6
            byte[] r5 = new byte[r9]     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
        L_0x00a5:
            int r7 = r4.read(r5)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r7 == r11) goto L_0x00c4
            com.facebook.react.bridge.WritableArray r9 = com.facebook.react.bridge.Arguments.createArray()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r13 = 0
        L_0x00b0:
            if (r13 >= r7) goto L_0x00ba
            byte r14 = r5[r13]     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r9.pushInt(r14)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            int r13 = r13 + 1
            goto L_0x00b0
        L_0x00ba:
            r1.emitStreamEvent((java.lang.String) r3, (java.lang.String) r12, (com.facebook.react.bridge.WritableArray) r9)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r0 <= 0) goto L_0x00a5
            long r13 = (long) r0     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            android.os.SystemClock.sleep(r13)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x00a5
        L_0x00c4:
            r15 = 0
            goto L_0x00f4
        L_0x00c6:
            boolean r5 = r2.equalsIgnoreCase(r5)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r5 == 0) goto L_0x00f6
            byte[] r5 = new byte[r9]     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
        L_0x00ce:
            int r7 = r4.read(r5)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            if (r7 == r11) goto L_0x00c4
            r13 = 2
            if (r7 >= r9) goto L_0x00e5
            byte[] r14 = new byte[r7]     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r15 = 0
            java.lang.System.arraycopy(r5, r15, r14, r15, r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.lang.String r7 = android.util.Base64.encodeToString(r14, r13)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r1.emitStreamEvent((java.lang.String) r3, (java.lang.String) r12, (java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x00ed
        L_0x00e5:
            r15 = 0
            java.lang.String r7 = android.util.Base64.encodeToString(r5, r13)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r1.emitStreamEvent((java.lang.String) r3, (java.lang.String) r12, (java.lang.String) r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
        L_0x00ed:
            if (r0 <= 0) goto L_0x00ce
            long r13 = (long) r0     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            android.os.SystemClock.sleep(r13)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x00ce
        L_0x00f4:
            r13 = r15
            goto L_0x0112
        L_0x00f6:
            java.lang.String r0 = "EINVAL"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r5.<init>()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.lang.String r7 = "Unrecognized encoding `"
            r5.append(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r5.append(r2)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.lang.String r7 = "`, should be one of `base64`, `utf8`, `ascii`"
            r5.append(r7)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            java.lang.String r5 = r5.toString()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r1.emitStreamEvent(r3, r6, r0, r5)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            r13 = 1
        L_0x0112:
            if (r13 != 0) goto L_0x0119
            java.lang.String r0 = "end"
            r1.emitStreamEvent((java.lang.String) r3, (java.lang.String) r0, (java.lang.String) r10)     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
        L_0x0119:
            r4.close()     // Catch:{ FileNotFoundException -> 0x013d, Exception -> 0x011d }
            goto L_0x0158
        L_0x011d:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Failed to convert data to "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = " encoded string. This might be because this encoding cannot be used for this data."
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            java.lang.String r4 = "EUNSPECIFIED"
            r1.emitStreamEvent(r3, r6, r4, r2)
            r0.printStackTrace()
            goto L_0x0158
        L_0x013d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "No such file '"
            r0.append(r2)
            r0.append(r8)
            java.lang.String r2 = "'"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ENOENT"
            r1.emitStreamEvent(r3, r6, r2, r0)
        L_0x0158:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.readStream(java.lang.String, java.lang.String, int, int, java.lang.String):void");
    }

    /* access modifiers changed from: package-private */
    public void writeStream(String str, String str2, boolean z, Callback callback) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                    callback.invoke("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                } else if (!file.createNewFile()) {
                    callback.invoke("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            } else if (file.isDirectory()) {
                callback.invoke("EISDIR", "Expecting a file but '" + str + "' is a directory");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str, z);
            this.encoding = str2;
            String uuid = UUID.randomUUID().toString();
            fileStreams.put(uuid, this);
            this.writeStreamInstance = fileOutputStream;
            callback.invoke(null, null, uuid);
        } catch (Exception e) {
            callback.invoke("EUNSPECIFIED", "Failed to create write stream at path `" + str + "`; " + e.getLocalizedMessage());
        }
    }

    static void writeChunk(String str, String str2, Callback callback) {
        ReactNativeBlobUtilFS reactNativeBlobUtilFS = (ReactNativeBlobUtilFS) fileStreams.get(str);
        try {
            reactNativeBlobUtilFS.writeStreamInstance.write(stringToBytes(str2, reactNativeBlobUtilFS.encoding));
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    static void writeArrayChunk(String str, ReadableArray readableArray, Callback callback) {
        try {
            OutputStream outputStream = ((ReactNativeBlobUtilFS) fileStreams.get(str)).writeStreamInstance;
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            outputStream.write(bArr);
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    static void closeStream(String str, Callback callback) {
        try {
            OutputStream outputStream = ((ReactNativeBlobUtilFS) fileStreams.get(str)).writeStreamInstance;
            fileStreams.remove(str);
            outputStream.close();
            callback.invoke(new Object[0]);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    static void unlink(String str, Callback callback) {
        try {
            deleteRecursive(new File(normalizePath(str)));
            callback.invoke(null, Boolean.TRUE);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage(), Boolean.FALSE);
        }
    }

    private static void deleteRecursive(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File deleteRecursive : listFiles) {
                    deleteRecursive(deleteRecursive);
                }
            } else {
                throw new NullPointerException("Received null trying to list files of directory '" + file + "'");
            }
        }
        if (!file.delete()) {
            throw new IOException("Failed to delete '" + file + "'");
        }
    }

    static void mkdir(String str, Promise promise) {
        File file = new File(str);
        if (file.exists()) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.isDirectory() ? "Folder" : "File");
            sb.append(" '");
            sb.append(str);
            sb.append("' already exists");
            promise.reject("EEXIST", sb.toString());
            return;
        }
        try {
            if (!file.mkdirs()) {
                promise.reject("EUNSPECIFIED", "mkdir failed to create some or all directories in '" + str + "'");
                return;
            }
            promise.resolve(Boolean.TRUE);
        } catch (Exception e) {
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00be A[SYNTHETIC, Splitter:B:41:0x00be] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00c6 A[Catch:{ Exception -> 0x00c2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00f0 A[SYNTHETIC, Splitter:B:53:0x00f0] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f8 A[Catch:{ Exception -> 0x00f4 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void cp(java.lang.String r5, java.lang.String r6, com.facebook.react.bridge.Callback r7) {
        /*
            java.lang.String r5 = normalizePath(r5)
            java.lang.String r0 = ""
            r1 = 0
            r2 = 0
            boolean r3 = isPathExists(r5)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r4 = 1
            if (r3 != 0) goto L_0x002d
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r3.<init>()     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.String r4 = "Source file at path`"
            r3.append(r4)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r3.append(r5)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.String r5 = "` does not exist"
            r3.append(r5)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.String r5 = r3.toString()     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r6[r1] = r5     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r7.invoke(r6)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            return
        L_0x002d:
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r3.<init>(r6)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            boolean r3 = r3.exists()     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            if (r3 != 0) goto L_0x0061
            java.io.File r3 = new java.io.File     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r3.<init>(r6)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            boolean r3 = r3.createNewFile()     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            if (r3 != 0) goto L_0x0061
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r3.<init>()     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.String r4 = "Destination file at '"
            r3.append(r4)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r3.append(r6)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.String r6 = "' already exists"
            r3.append(r6)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.lang.String r6 = r3.toString()     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r5[r1] = r6     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            r7.invoke(r5)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            return
        L_0x0061:
            java.io.InputStream r5 = inputStreamFromPath(r5)     // Catch:{ Exception -> 0x00a7, all -> 0x00a4 }
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x009f, all -> 0x009a }
            r3.<init>(r6)     // Catch:{ Exception -> 0x009f, all -> 0x009a }
            r6 = 10240(0x2800, float:1.4349E-41)
            byte[] r6 = new byte[r6]     // Catch:{ Exception -> 0x0098, all -> 0x0096 }
        L_0x006e:
            int r2 = r5.read(r6)     // Catch:{ Exception -> 0x0098, all -> 0x0096 }
            if (r2 <= 0) goto L_0x0078
            r3.write(r6, r1, r2)     // Catch:{ Exception -> 0x0098, all -> 0x0096 }
            goto L_0x006e
        L_0x0078:
            r5.close()     // Catch:{ Exception -> 0x0081 }
            r3.close()     // Catch:{ Exception -> 0x0081 }
            r5 = r0
            goto L_0x00dd
        L_0x0081:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r0)
            java.lang.String r5 = r5.getLocalizedMessage()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            goto L_0x00dd
        L_0x0096:
            r6 = move-exception
            goto L_0x009c
        L_0x0098:
            r6 = move-exception
            goto L_0x00a1
        L_0x009a:
            r6 = move-exception
            r3 = r2
        L_0x009c:
            r2 = r5
            r5 = r6
            goto L_0x00ee
        L_0x009f:
            r6 = move-exception
            r3 = r2
        L_0x00a1:
            r2 = r5
            r5 = r6
            goto L_0x00a9
        L_0x00a4:
            r5 = move-exception
            r3 = r2
            goto L_0x00ee
        L_0x00a7:
            r5 = move-exception
            r3 = r2
        L_0x00a9:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ed }
            r6.<init>()     // Catch:{ all -> 0x00ed }
            r6.append(r0)     // Catch:{ all -> 0x00ed }
            java.lang.String r5 = r5.getLocalizedMessage()     // Catch:{ all -> 0x00ed }
            r6.append(r5)     // Catch:{ all -> 0x00ed }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x00ed }
            if (r2 == 0) goto L_0x00c4
            r2.close()     // Catch:{ Exception -> 0x00c2 }
            goto L_0x00c4
        L_0x00c2:
            r6 = move-exception
            goto L_0x00ca
        L_0x00c4:
            if (r3 == 0) goto L_0x00dd
            r3.close()     // Catch:{ Exception -> 0x00c2 }
            goto L_0x00dd
        L_0x00ca:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            java.lang.String r5 = r6.getLocalizedMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
        L_0x00dd:
            if (r5 == r0) goto L_0x00e7
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r7.invoke(r5)
            goto L_0x00ec
        L_0x00e7:
            java.lang.Object[] r5 = new java.lang.Object[r1]
            r7.invoke(r5)
        L_0x00ec:
            return
        L_0x00ed:
            r5 = move-exception
        L_0x00ee:
            if (r2 == 0) goto L_0x00f6
            r2.close()     // Catch:{ Exception -> 0x00f4 }
            goto L_0x00f6
        L_0x00f4:
            r6 = move-exception
            goto L_0x00fc
        L_0x00f6:
            if (r3 == 0) goto L_0x00ff
            r3.close()     // Catch:{ Exception -> 0x00f4 }
            goto L_0x00ff
        L_0x00fc:
            r6.getLocalizedMessage()
        L_0x00ff:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ReactNativeBlobUtil.ReactNativeBlobUtilFS.cp(java.lang.String, java.lang.String, com.facebook.react.bridge.Callback):void");
    }

    static void mv(String str, String str2, Callback callback) {
        File file = new File(str);
        if (!file.exists()) {
            callback.invoke("Source file at path `" + str + "` does not exist");
            return;
        }
        try {
            File file2 = new File(str2);
            File parentFile = file2.getParentFile();
            if (parentFile == null || parentFile.exists()) {
                if (file2.exists()) {
                    file2.delete();
                }
                if (!file.renameTo(file2)) {
                    callback.invoke("mv failed for unknown reasons");
                    return;
                }
                callback.invoke(new Object[0]);
                return;
            }
            callback.invoke("mv failed because the destination directory doesn't exist");
        } catch (Exception e) {
            callback.invoke(e.toString());
        }
    }

    static void exists(String str, Callback callback) {
        if (isAsset(str)) {
            try {
                ReactNativeBlobUtil.RCTContext.getAssets().openFd(str.replace("bundle-assets://", ""));
                callback.invoke(Boolean.TRUE, Boolean.FALSE);
            } catch (IOException unused) {
                Boolean bool = Boolean.FALSE;
                callback.invoke(bool, bool);
            }
        } else {
            String normalizePath = normalizePath(str);
            if (normalizePath != null) {
                callback.invoke(Boolean.valueOf(new File(normalizePath).exists()), Boolean.valueOf(new File(normalizePath).isDirectory()));
                return;
            }
            Boolean bool2 = Boolean.FALSE;
            callback.invoke(bool2, bool2);
        }
    }

    static void ls(String str, Promise promise) {
        try {
            String normalizePath = normalizePath(str);
            File file = new File(normalizePath);
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + normalizePath + "'");
            } else if (!file.isDirectory()) {
                promise.reject("ENOTDIR", "Not a directory '" + normalizePath + "'");
            } else {
                String[] list = new File(normalizePath).list();
                WritableArray createArray = Arguments.createArray();
                for (String pushString : list) {
                    createArray.pushString(pushString);
                }
                promise.resolve(createArray);
            }
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    static void slice(String str, String str2, int i, int i2, String str3, Promise promise) {
        try {
            String normalizePath = normalizePath(str);
            File file = new File(normalizePath);
            if (file.isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + normalizePath + "' is a directory");
            } else if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + normalizePath + "'");
            } else {
                int length = (int) file.length();
                int min = Math.min(length, i2) - i;
                FileInputStream fileInputStream = new FileInputStream(new File(normalizePath));
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                int skip = (int) fileInputStream.skip((long) i);
                if (skip != i) {
                    promise.reject("EUNSPECIFIED", "Skipped " + skip + " instead of the specified " + i + " bytes, size is " + length);
                    return;
                }
                byte[] bArr = new byte[10240];
                int i3 = 0;
                while (true) {
                    if (i3 >= min) {
                        break;
                    }
                    int read = fileInputStream.read(bArr, 0, 10240);
                    int i4 = min - i3;
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, Math.min(i4, read));
                    i3 += read;
                }
                fileInputStream.close();
                fileOutputStream.flush();
                fileOutputStream.close();
                promise.resolve(str2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    static void lstat(String str, final Callback callback) {
        new AsyncTask() {
            /* access modifiers changed from: protected */
            public Integer doInBackground(String... strArr) {
                WritableArray createArray = Arguments.createArray();
                if (strArr[0] == null) {
                    Callback.this.invoke("the path specified for lstat is either `null` or `undefined`.");
                    return 0;
                }
                File file = new File(strArr[0]);
                if (!file.exists()) {
                    Callback.this.invoke("failed to lstat path `" + strArr[0] + "` because it does not exist or it is not a folder");
                    return 0;
                }
                if (file.isDirectory()) {
                    for (String str : file.list()) {
                        createArray.pushMap(ReactNativeBlobUtilFS.statFile(file.getPath() + "/" + str));
                    }
                } else {
                    createArray.pushMap(ReactNativeBlobUtilFS.statFile(file.getAbsolutePath()));
                }
                Callback.this.invoke(null, createArray);
                return 0;
            }
        }.execute(new String[]{normalizePath(str)});
    }

    static void stat(String str, Callback callback) {
        try {
            String normalizePath = normalizePath(str);
            WritableMap statFile = statFile(normalizePath);
            if (statFile == null) {
                callback.invoke("failed to stat path `" + normalizePath + "` because it does not exist or it is not a folder", null);
                return;
            }
            callback.invoke(null, statFile);
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage());
        }
    }

    static WritableMap statFile(String str) {
        try {
            String normalizePath = normalizePath(str);
            WritableMap createMap = Arguments.createMap();
            if (isAsset(normalizePath)) {
                String replace = normalizePath.replace("bundle-assets://", "");
                AssetFileDescriptor openFd = ReactNativeBlobUtil.RCTContext.getAssets().openFd(replace);
                createMap.putString("filename", replace);
                createMap.putString("path", normalizePath);
                createMap.putString("type", "asset");
                createMap.putString("size", String.valueOf(openFd.getLength()));
                createMap.putInt("lastModified", 0);
            } else {
                File file = new File(normalizePath);
                if (!file.exists()) {
                    return null;
                }
                createMap.putString("filename", file.getName());
                createMap.putString("path", file.getPath());
                createMap.putString("type", file.isDirectory() ? "directory" : "file");
                createMap.putString("size", String.valueOf(file.length()));
                createMap.putString("lastModified", String.valueOf(file.lastModified()));
            }
            return createMap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public void scanFile(String[] strArr, String[] strArr2, final Callback callback) {
        try {
            MediaScannerConnection.scanFile(this.mCtx, strArr, strArr2, new MediaScannerConnection.OnScanCompletedListener() {
                public void onScanCompleted(String str, Uri uri) {
                    callback.invoke(null, Boolean.TRUE);
                }
            });
        } catch (Exception e) {
            callback.invoke(e.getLocalizedMessage(), null);
        }
    }

    static void hash(String str, String str2, Promise promise) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("md5", "MD5");
            hashMap.put("sha1", McElieceCCA2KeyGenParameterSpec.SHA1);
            hashMap.put("sha224", McElieceCCA2KeyGenParameterSpec.SHA224);
            hashMap.put("sha256", McElieceCCA2KeyGenParameterSpec.SHA256);
            hashMap.put("sha384", McElieceCCA2KeyGenParameterSpec.SHA384);
            hashMap.put("sha512", McElieceCCA2KeyGenParameterSpec.SHA512);
            if (!hashMap.containsKey(str2)) {
                promise.reject("EINVAL", "Invalid algorithm '" + str2 + "', must be one of md5, sha1, sha224, sha256, sha384, sha512");
                return;
            }
            File file = new File(str);
            if (file.isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
            } else if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + str + "'");
            } else {
                MessageDigest instance = MessageDigest.getInstance((String) hashMap.get(str2));
                FileInputStream fileInputStream = new FileInputStream(str);
                byte[] bArr = new byte[PKIFailureInfo.badCertTemplate];
                if (file.length() != 0) {
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        instance.update(bArr, 0, read);
                    }
                }
                StringBuilder sb = new StringBuilder();
                byte[] digest = instance.digest();
                int length = digest.length;
                for (int i = 0; i < length; i++) {
                    sb.append(String.format("%02x", new Object[]{Byte.valueOf(digest[i])}));
                }
                promise.resolve(sb.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    static void createFile(String str, String str2, String str3, Promise promise) {
        try {
            File file = new File(str);
            boolean createNewFile = file.createNewFile();
            if (str3.equals("uri")) {
                File file2 = new File(str2.replace("ReactNativeBlobUtil-file://", ""));
                if (!file2.exists()) {
                    promise.reject("ENOENT", "Source file : " + str2 + " does not exist");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[10240];
                for (int read = fileInputStream.read(bArr); read > 0; read = fileInputStream.read(bArr)) {
                    fileOutputStream.write(bArr, 0, read);
                }
                fileInputStream.close();
                fileOutputStream.close();
            } else if (!createNewFile) {
                promise.reject("EEXIST", "File `" + str + "` already exists");
                return;
            } else {
                new FileOutputStream(file).write(stringToBytes(str2, str3));
            }
            promise.resolve(str);
        } catch (Exception e) {
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    static void createFileASCII(String str, ReadableArray readableArray, Promise promise) {
        try {
            File file = new File(str);
            if (!file.createNewFile()) {
                promise.reject("EEXIST", "File at path `" + str + "` already exists");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            fileOutputStream.write(bArr);
            promise.resolve(str);
        } catch (Exception e) {
            promise.reject("EUNSPECIFIED", e.getLocalizedMessage());
        }
    }

    static void df(Callback callback, ReactApplicationContext reactApplicationContext) {
        StatFs statFs = new StatFs(reactApplicationContext.getFilesDir().getPath());
        WritableMap createMap = Arguments.createMap();
        createMap.putString("internal_free", String.valueOf(statFs.getFreeBytes()));
        createMap.putString("internal_total", String.valueOf(statFs.getTotalBytes()));
        File externalFilesDir = reactApplicationContext.getExternalFilesDir((String) null);
        if (externalFilesDir != null) {
            StatFs statFs2 = new StatFs(externalFilesDir.getPath());
            createMap.putString("external_free", String.valueOf(statFs2.getFreeBytes()));
            createMap.putString("external_total", String.valueOf(statFs2.getTotalBytes()));
        } else {
            createMap.putString("external_free", "-1");
            createMap.putString("external_total", "-1");
        }
        callback.invoke(null, createMap);
    }

    static void removeSession(ReadableArray readableArray, final Callback callback) {
        new AsyncTask() {
            /* access modifiers changed from: protected */
            public Integer doInBackground(ReadableArray... readableArrayArr) {
                try {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < readableArrayArr[0].size(); i++) {
                        String string = readableArrayArr[0].getString(i);
                        File file = new File(string);
                        if (file.exists() && !file.delete()) {
                            arrayList.add(string);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        Callback.this.invoke(null, Boolean.TRUE);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Failed to delete: ");
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            sb.append((String) it.next());
                            sb.append(", ");
                        }
                        Callback.this.invoke(sb.toString());
                    }
                } catch (Exception e) {
                    Callback.this.invoke(e.getLocalizedMessage());
                }
                return Integer.valueOf(readableArrayArr[0].size());
            }
        }.execute(new ReadableArray[]{readableArray});
    }

    private static byte[] stringToBytes(String str, String str2) {
        if (str2.equalsIgnoreCase("ascii")) {
            return str.getBytes(Charset.forName("US-ASCII"));
        }
        if (str2.toLowerCase().contains("base64")) {
            return Base64.decode(str, 2);
        }
        if (str2.equalsIgnoreCase("utf8")) {
            return str.getBytes(Charset.forName("UTF-8"));
        }
        return str.getBytes(Charset.forName("US-ASCII"));
    }

    private void emitStreamEvent(String str, String str2, String str3) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("event", str2);
        createMap.putString("detail", str3);
        this.emitter.emit(str, createMap);
    }

    private void emitStreamEvent(String str, String str2, WritableArray writableArray) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("event", str2);
        createMap.putArray("detail", writableArray);
        this.emitter.emit(str, createMap);
    }

    private void emitStreamEvent(String str, String str2, String str3, String str4) {
        WritableMap createMap = Arguments.createMap();
        createMap.putString("event", str2);
        createMap.putString("code", str3);
        createMap.putString("detail", str4);
        this.emitter.emit(str, createMap);
    }

    private static InputStream inputStreamFromPath(String str) {
        if (str.startsWith("bundle-assets://")) {
            return ReactNativeBlobUtil.RCTContext.getAssets().open(str.replace("bundle-assets://", ""));
        }
        return new FileInputStream(new File(str));
    }

    private static boolean isPathExists(String str) {
        if (!str.startsWith("bundle-assets://")) {
            return new File(str).exists();
        }
        try {
            ReactNativeBlobUtil.RCTContext.getAssets().open(str.replace("bundle-assets://", ""));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    static boolean isAsset(String str) {
        return str != null && str.startsWith("bundle-assets://");
    }

    static String normalizePath(String str) {
        if (str == null) {
            return null;
        }
        if (!str.matches("\\w+\\:.*")) {
            return str;
        }
        Uri parse = Uri.parse(str);
        if (str.startsWith("bundle-assets://")) {
            return str;
        }
        return PathResolver.getRealPathFromURI(ReactNativeBlobUtil.RCTContext, parse);
    }
}
