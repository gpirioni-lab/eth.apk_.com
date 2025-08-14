package com.rnfs;

import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class Uploader extends AsyncTask {
    private AtomicBoolean mAbort = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public UploadParams mParams;
    /* access modifiers changed from: private */
    public UploadResult res;

    /* access modifiers changed from: protected */
    public UploadResult doInBackground(UploadParams... uploadParamsArr) {
        this.mParams = uploadParamsArr[0];
        this.res = new UploadResult();
        new Thread(new Runnable() {
            public void run() {
                try {
                    Uploader uploader = Uploader.this;
                    uploader.upload(uploader.mParams, Uploader.this.res);
                    Uploader.this.mParams.onUploadComplete.onUploadComplete(Uploader.this.res);
                } catch (Exception e) {
                    Uploader.this.res.exception = e;
                    Uploader.this.mParams.onUploadComplete.onUploadComplete(Uploader.this.res);
                }
            }
        }).start();
        return this.res;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:40|41) */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r21 = r15.getString(r3);
        r24 = r15.getString(r2);
        r8 = r1.getMimeType(r15.getString(r4));
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:40:0x0127 */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x037c  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0381  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0386  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x038b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void upload(com.rnfs.UploadParams r29, com.rnfs.UploadResult r30) {
        /*
            r28 = this;
            r1 = r28
            r0 = r29
            java.lang.String r2 = "filename"
            java.lang.String r3 = "name"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "\r\n"
            r4.append(r5)
            java.lang.String r6 = "--"
            r4.append(r6)
            java.lang.String r7 = "*****"
            r4.append(r7)
            r4.append(r6)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.util.ArrayList r9 = r0.files     // Catch:{ all -> 0x0375 }
            java.lang.Object[] r9 = r9.toArray()     // Catch:{ all -> 0x0375 }
            boolean r10 = r0.binaryStreamOnly     // Catch:{ all -> 0x0375 }
            java.net.URL r11 = r0.src     // Catch:{ all -> 0x0375 }
            java.net.URLConnection r11 = r11.openConnection()     // Catch:{ all -> 0x0375 }
            java.net.HttpURLConnection r11 = (java.net.HttpURLConnection) r11     // Catch:{ all -> 0x0375 }
            r12 = 1
            r11.setDoOutput(r12)     // Catch:{ all -> 0x036c }
            com.facebook.react.bridge.ReadableMap r13 = r0.headers     // Catch:{ all -> 0x036c }
            com.facebook.react.bridge.ReadableMapKeySetIterator r13 = r13.keySetIterator()     // Catch:{ all -> 0x036c }
            java.lang.String r14 = r0.method     // Catch:{ all -> 0x036c }
            r11.setRequestMethod(r14)     // Catch:{ all -> 0x036c }
            if (r10 != 0) goto L_0x0062
            java.lang.String r14 = "Content-Type"
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x005e }
            r15.<init>()     // Catch:{ all -> 0x005e }
            java.lang.String r8 = "multipart/form-data;boundary="
            r15.append(r8)     // Catch:{ all -> 0x005e }
            r15.append(r7)     // Catch:{ all -> 0x005e }
            java.lang.String r8 = r15.toString()     // Catch:{ all -> 0x005e }
            r11.setRequestProperty(r14, r8)     // Catch:{ all -> 0x005e }
            goto L_0x0062
        L_0x005e:
            r0 = move-exception
        L_0x005f:
            r8 = r11
            goto L_0x0371
        L_0x0062:
            boolean r8 = r13.hasNextKey()     // Catch:{ all -> 0x036c }
            if (r8 == 0) goto L_0x0076
            java.lang.String r8 = r13.nextKey()     // Catch:{ all -> 0x005e }
            com.facebook.react.bridge.ReadableMap r14 = r0.headers     // Catch:{ all -> 0x005e }
            java.lang.String r14 = r14.getString(r8)     // Catch:{ all -> 0x005e }
            r11.setRequestProperty(r8, r14)     // Catch:{ all -> 0x005e }
            goto L_0x0062
        L_0x0076:
            com.facebook.react.bridge.ReadableMap r8 = r0.fields     // Catch:{ all -> 0x036c }
            com.facebook.react.bridge.ReadableMapKeySetIterator r8 = r8.keySetIterator()     // Catch:{ all -> 0x036c }
            java.lang.String r13 = ""
            r14 = r13
        L_0x007f:
            boolean r15 = r8.hasNextKey()     // Catch:{ all -> 0x036c }
            java.lang.String r12 = "\""
            r17 = r11
            java.lang.String r11 = "Content-Disposition: form-data; name=\""
            if (r15 == 0) goto L_0x00cb
            java.lang.String r15 = r8.nextKey()     // Catch:{ all -> 0x036a }
            r18 = r8
            com.facebook.react.bridge.ReadableMap r8 = r0.fields     // Catch:{ all -> 0x036a }
            java.lang.String r8 = r8.getString(r15)     // Catch:{ all -> 0x036a }
            r19 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x036a }
            r4.<init>()     // Catch:{ all -> 0x036a }
            r4.append(r14)     // Catch:{ all -> 0x036a }
            r4.append(r6)     // Catch:{ all -> 0x036a }
            r4.append(r7)     // Catch:{ all -> 0x036a }
            r4.append(r5)     // Catch:{ all -> 0x036a }
            r4.append(r11)     // Catch:{ all -> 0x036a }
            r4.append(r15)     // Catch:{ all -> 0x036a }
            r4.append(r12)     // Catch:{ all -> 0x036a }
            r4.append(r5)     // Catch:{ all -> 0x036a }
            r4.append(r5)     // Catch:{ all -> 0x036a }
            r4.append(r8)     // Catch:{ all -> 0x036a }
            r4.append(r5)     // Catch:{ all -> 0x036a }
            java.lang.String r14 = r4.toString()     // Catch:{ all -> 0x036a }
            r11 = r17
            r8 = r18
            r4 = r19
            r12 = 1
            goto L_0x007f
        L_0x00cb:
            r19 = r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x036a }
            r4.<init>()     // Catch:{ all -> 0x036a }
            r4.append(r13)     // Catch:{ all -> 0x036a }
            r4.append(r14)     // Catch:{ all -> 0x036a }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x036a }
            int r8 = r9.length     // Catch:{ all -> 0x036a }
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch:{ all -> 0x036a }
            java.util.ArrayList r15 = r0.files     // Catch:{ all -> 0x036a }
            java.util.Iterator r15 = r15.iterator()     // Catch:{ all -> 0x036a }
            r18 = r4
            r20 = 0
            r4 = r18
            r0 = 0
            r18 = r13
            r26 = r20
            r20 = r14
            r13 = r26
        L_0x00f4:
            boolean r21 = r15.hasNext()     // Catch:{ all -> 0x036a }
            r22 = r4
            java.lang.String r4 = "filepath"
            if (r21 == 0) goto L_0x01ea
            java.lang.Object r21 = r15.next()     // Catch:{ all -> 0x01e0 }
            r23 = r15
            r15 = r21
            com.facebook.react.bridge.ReadableMap r15 = (com.facebook.react.bridge.ReadableMap) r15     // Catch:{ all -> 0x01e0 }
            java.lang.String r21 = r15.getString(r3)     // Catch:{ NoSuchKeyException -> 0x0125 }
            java.lang.String r24 = r15.getString(r2)     // Catch:{ NoSuchKeyException -> 0x0125 }
            r25 = r8
            java.lang.String r8 = "filetype"
            java.lang.String r8 = r15.getString(r8)     // Catch:{ NoSuchKeyException -> 0x0127 }
        L_0x0118:
            r26 = r21
            r21 = r2
            r2 = r26
            r27 = r24
            r24 = r3
            r3 = r27
            goto L_0x0138
        L_0x0125:
            r25 = r8
        L_0x0127:
            java.lang.String r21 = r15.getString(r3)     // Catch:{ all -> 0x01e0 }
            java.lang.String r24 = r15.getString(r2)     // Catch:{ all -> 0x01e0 }
            java.lang.String r8 = r15.getString(r4)     // Catch:{ all -> 0x01e0 }
            java.lang.String r8 = r1.getMimeType(r8)     // Catch:{ all -> 0x01e0 }
            goto L_0x0118
        L_0x0138:
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x01e0 }
            java.lang.String r4 = r15.getString(r4)     // Catch:{ all -> 0x01e0 }
            r1.<init>(r4)     // Catch:{ all -> 0x01e0 }
            r15 = r0
            long r0 = r1.length()     // Catch:{ all -> 0x01e0 }
            long r13 = r13 + r0
            if (r10 != 0) goto L_0x01cb
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x01e0 }
            r4.<init>()     // Catch:{ all -> 0x01e0 }
            r4.append(r6)     // Catch:{ all -> 0x01e0 }
            r4.append(r7)     // Catch:{ all -> 0x01e0 }
            r4.append(r5)     // Catch:{ all -> 0x01e0 }
            r4.append(r11)     // Catch:{ all -> 0x01e0 }
            r4.append(r2)     // Catch:{ all -> 0x01e0 }
            java.lang.String r2 = "\"; filename=\""
            r4.append(r2)     // Catch:{ all -> 0x01e0 }
            r4.append(r3)     // Catch:{ all -> 0x01e0 }
            r4.append(r12)     // Catch:{ all -> 0x01e0 }
            r4.append(r5)     // Catch:{ all -> 0x01e0 }
            java.lang.String r2 = "Content-Type: "
            r4.append(r2)     // Catch:{ all -> 0x01e0 }
            r4.append(r8)     // Catch:{ all -> 0x01e0 }
            r4.append(r5)     // Catch:{ all -> 0x01e0 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x01e0 }
            int r3 = r9.length     // Catch:{ all -> 0x01e0 }
            r4 = 1
            int r3 = r3 - r4
            r8 = r15
            if (r3 != r8) goto L_0x0188
            int r3 = r19.length()     // Catch:{ all -> 0x01e0 }
            r15 = r5
            long r4 = (long) r3     // Catch:{ all -> 0x01e0 }
            long r13 = r13 + r4
            goto L_0x0189
        L_0x0188:
            r15 = r5
        L_0x0189:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01e0 }
            r3.<init>()     // Catch:{ all -> 0x01e0 }
            java.lang.String r4 = "Content-length: "
            r3.append(r4)     // Catch:{ all -> 0x01e0 }
            r3.append(r0)     // Catch:{ all -> 0x01e0 }
            r0 = r15
            r3.append(r0)     // Catch:{ all -> 0x01e0 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x01e0 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01e0 }
            r3.<init>()     // Catch:{ all -> 0x01e0 }
            r3.append(r2)     // Catch:{ all -> 0x01e0 }
            r3.append(r1)     // Catch:{ all -> 0x01e0 }
            r3.append(r0)     // Catch:{ all -> 0x01e0 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x01e0 }
            r25[r8] = r3     // Catch:{ all -> 0x01e0 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x01e0 }
            r3.<init>()     // Catch:{ all -> 0x01e0 }
            r5 = r22
            r3.append(r5)     // Catch:{ all -> 0x01e0 }
            r3.append(r2)     // Catch:{ all -> 0x01e0 }
            r3.append(r1)     // Catch:{ all -> 0x01e0 }
            r3.append(r0)     // Catch:{ all -> 0x01e0 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x01e0 }
            r4 = r1
            goto L_0x01d0
        L_0x01cb:
            r0 = r5
            r8 = r15
            r5 = r22
            r4 = r5
        L_0x01d0:
            int r1 = r8 + 1
            r5 = r0
            r0 = r1
            r2 = r21
            r15 = r23
            r3 = r24
            r8 = r25
            r1 = r28
            goto L_0x00f4
        L_0x01e0:
            r0 = move-exception
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r28
        L_0x01e6:
            r8 = r17
            goto L_0x037a
        L_0x01ea:
            r0 = r5
            r25 = r8
            r5 = r22
            com.rnfs.UploadParams r2 = r1.mParams     // Catch:{ all -> 0x036a }
            com.rnfs.UploadParams$onUploadBegin r2 = r2.onUploadBegin     // Catch:{ all -> 0x036a }
            if (r2 == 0) goto L_0x01f8
            r2.onUploadBegin()     // Catch:{ all -> 0x036a }
        L_0x01f8:
            if (r10 != 0) goto L_0x0226
            int r2 = r5.length()     // Catch:{ all -> 0x0221 }
            int r3 = r9.length     // Catch:{ all -> 0x0221 }
            int r3 = r3 * 2
            int r2 = r2 + r3
            long r2 = (long) r2     // Catch:{ all -> 0x0221 }
            long r2 = r2 + r13
            java.lang.String r5 = "Content-length"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0221 }
            r6.<init>()     // Catch:{ all -> 0x0221 }
            r7 = r18
            r6.append(r7)     // Catch:{ all -> 0x0221 }
            int r2 = (int) r2     // Catch:{ all -> 0x0221 }
            r6.append(r2)     // Catch:{ all -> 0x0221 }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x0221 }
            r11 = r17
            r11.setRequestProperty(r5, r3)     // Catch:{ all -> 0x005e }
            r11.setFixedLengthStreamingMode(r2)     // Catch:{ all -> 0x005e }
            goto L_0x0228
        L_0x0221:
            r0 = move-exception
            r11 = r17
            goto L_0x005f
        L_0x0226:
            r11 = r17
        L_0x0228:
            r11.connect()     // Catch:{ all -> 0x036c }
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch:{ all -> 0x036c }
            java.io.OutputStream r3 = r11.getOutputStream()     // Catch:{ all -> 0x036c }
            r2.<init>(r3)     // Catch:{ all -> 0x036c }
            if (r10 != 0) goto L_0x0240
            r3 = r20
            r2.writeBytes(r3)     // Catch:{ all -> 0x023c }
            goto L_0x0240
        L_0x023c:
            r0 = move-exception
            r8 = r11
            goto L_0x0372
        L_0x0240:
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch:{ all -> 0x0364 }
            r5 = r29
            java.util.ArrayList r5 = r5.files     // Catch:{ all -> 0x0364 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x0364 }
            r6 = 0
            r7 = 0
        L_0x024e:
            boolean r8 = r5.hasNext()     // Catch:{ all -> 0x0364 }
            if (r8 == 0) goto L_0x02d5
            java.lang.Object r8 = r5.next()     // Catch:{ all -> 0x0364 }
            com.facebook.react.bridge.ReadableMap r8 = (com.facebook.react.bridge.ReadableMap) r8     // Catch:{ all -> 0x0364 }
            if (r10 != 0) goto L_0x0261
            r9 = r25[r7]     // Catch:{ all -> 0x023c }
            r2.writeBytes(r9)     // Catch:{ all -> 0x023c }
        L_0x0261:
            java.io.File r9 = new java.io.File     // Catch:{ all -> 0x0364 }
            java.lang.String r8 = r8.getString(r4)     // Catch:{ all -> 0x0364 }
            r9.<init>(r8)     // Catch:{ all -> 0x0364 }
            r8 = r4
            r29 = r5
            long r4 = r9.length()     // Catch:{ all -> 0x0364 }
            int r4 = (int) r4     // Catch:{ all -> 0x0364 }
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream     // Catch:{ all -> 0x0364 }
            java.io.FileInputStream r12 = new java.io.FileInputStream     // Catch:{ all -> 0x0364 }
            r12.<init>(r9)     // Catch:{ all -> 0x0364 }
            r5.<init>(r12)     // Catch:{ all -> 0x0364 }
            float r4 = (float) r4     // Catch:{ all -> 0x0364 }
            r9 = 1120403456(0x42c80000, float:100.0)
            float r4 = r4 / r9
            r12 = r8
            double r8 = (double) r4     // Catch:{ all -> 0x0364 }
            double r8 = java.lang.Math.ceil(r8)     // Catch:{ all -> 0x0364 }
            int r4 = (int) r8
            float r8 = (float) r4
            r17 = r11
            r9 = r12
            long r11 = r3.freeMemory()     // Catch:{ all -> 0x0362 }
            float r11 = (float) r11     // Catch:{ all -> 0x0362 }
            r12 = 1092616192(0x41200000, float:10.0)
            float r11 = r11 / r12
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r8 <= 0) goto L_0x02a7
            r15 = r13
            long r12 = r3.freeMemory()     // Catch:{ all -> 0x0362 }
            float r4 = (float) r12     // Catch:{ all -> 0x0362 }
            r8 = 1092616192(0x41200000, float:10.0)
            float r4 = r4 / r8
            double r11 = (double) r4     // Catch:{ all -> 0x0362 }
            double r11 = java.lang.Math.ceil(r11)     // Catch:{ all -> 0x0362 }
            int r4 = (int) r11     // Catch:{ all -> 0x0362 }
            goto L_0x02a8
        L_0x02a7:
            r15 = r13
        L_0x02a8:
            byte[] r4 = new byte[r4]     // Catch:{ all -> 0x0362 }
        L_0x02aa:
            int r8 = r5.read(r4)     // Catch:{ all -> 0x0362 }
            r11 = -1
            if (r8 == r11) goto L_0x02c3
            r11 = 0
            r2.write(r4, r11, r8)     // Catch:{ all -> 0x0362 }
            com.rnfs.UploadParams r11 = r1.mParams     // Catch:{ all -> 0x0362 }
            com.rnfs.UploadParams$onUploadProgress r11 = r11.onUploadProgress     // Catch:{ all -> 0x0362 }
            if (r11 == 0) goto L_0x02aa
            int r6 = r6 + r8
            r13 = r15
            int r8 = (int) r13     // Catch:{ all -> 0x0362 }
            r11.onUploadProgress(r8, r6)     // Catch:{ all -> 0x0362 }
            r15 = r13
            goto L_0x02aa
        L_0x02c3:
            r13 = r15
            if (r10 != 0) goto L_0x02c9
            r2.writeBytes(r0)     // Catch:{ all -> 0x0362 }
        L_0x02c9:
            int r7 = r7 + 1
            r5.close()     // Catch:{ all -> 0x0362 }
            r5 = r29
            r4 = r9
            r11 = r17
            goto L_0x024e
        L_0x02d5:
            r17 = r11
            if (r10 != 0) goto L_0x02de
            r0 = r19
            r2.writeBytes(r0)     // Catch:{ all -> 0x0362 }
        L_0x02de:
            r2.flush()     // Catch:{ all -> 0x0362 }
            r2.close()     // Catch:{ all -> 0x0362 }
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ all -> 0x0362 }
            java.io.InputStream r0 = r17.getInputStream()     // Catch:{ all -> 0x0362 }
            r3.<init>(r0)     // Catch:{ all -> 0x0362 }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ all -> 0x035e }
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch:{ all -> 0x035e }
            r0.<init>(r3)     // Catch:{ all -> 0x035e }
            r4.<init>(r0)     // Catch:{ all -> 0x035e }
            com.facebook.react.bridge.WritableMap r0 = com.facebook.react.bridge.Arguments.createMap()     // Catch:{ all -> 0x035b }
            java.util.Map r5 = r17.getHeaderFields()     // Catch:{ all -> 0x035b }
            java.util.Set r5 = r5.entrySet()     // Catch:{ all -> 0x035b }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x035b }
        L_0x0307:
            boolean r6 = r5.hasNext()     // Catch:{ all -> 0x035b }
            if (r6 == 0) goto L_0x032a
            java.lang.Object r6 = r5.next()     // Catch:{ all -> 0x035b }
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ all -> 0x035b }
            java.lang.Object r7 = r6.getKey()     // Catch:{ all -> 0x035b }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x035b }
            java.lang.Object r6 = r6.getValue()     // Catch:{ all -> 0x035b }
            java.util.List r6 = (java.util.List) r6     // Catch:{ all -> 0x035b }
            r8 = 0
            java.lang.Object r6 = r6.get(r8)     // Catch:{ all -> 0x035b }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x035b }
            r0.putString(r7, r6)     // Catch:{ all -> 0x035b }
            goto L_0x0307
        L_0x032a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x035b }
            r5.<init>()     // Catch:{ all -> 0x035b }
        L_0x032f:
            java.lang.String r6 = r4.readLine()     // Catch:{ all -> 0x035b }
            if (r6 == 0) goto L_0x033e
            r5.append(r6)     // Catch:{ all -> 0x035b }
            java.lang.String r6 = "\n"
            r5.append(r6)     // Catch:{ all -> 0x035b }
            goto L_0x032f
        L_0x033e:
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x035b }
            int r6 = r17.getResponseCode()     // Catch:{ all -> 0x035b }
            com.rnfs.UploadResult r7 = r1.res     // Catch:{ all -> 0x035b }
            r7.headers = r0     // Catch:{ all -> 0x035b }
            r7.body = r5     // Catch:{ all -> 0x035b }
            r7.statusCode = r6     // Catch:{ all -> 0x035b }
            r17.disconnect()
            r2.close()
            r3.close()
            r4.close()
            return
        L_0x035b:
            r0 = move-exception
            goto L_0x01e6
        L_0x035e:
            r0 = move-exception
            r8 = r17
            goto L_0x0373
        L_0x0362:
            r0 = move-exception
            goto L_0x0367
        L_0x0364:
            r0 = move-exception
            r17 = r11
        L_0x0367:
            r8 = r17
            goto L_0x0372
        L_0x036a:
            r0 = move-exception
            goto L_0x036f
        L_0x036c:
            r0 = move-exception
            r17 = r11
        L_0x036f:
            r8 = r17
        L_0x0371:
            r2 = 0
        L_0x0372:
            r3 = 0
        L_0x0373:
            r4 = 0
            goto L_0x037a
        L_0x0375:
            r0 = move-exception
            r2 = 0
            r3 = 0
            r4 = 0
            r8 = 0
        L_0x037a:
            if (r8 == 0) goto L_0x037f
            r8.disconnect()
        L_0x037f:
            if (r2 == 0) goto L_0x0384
            r2.close()
        L_0x0384:
            if (r3 == 0) goto L_0x0389
            r3.close()
        L_0x0389:
            if (r4 == 0) goto L_0x038e
            r4.close()
        L_0x038e:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rnfs.Uploader.upload(com.rnfs.UploadParams, com.rnfs.UploadResult):void");
    }

    /* access modifiers changed from: protected */
    public String getMimeType(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        String mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase()) : null;
        return mimeTypeFromExtension == null ? "*/*" : mimeTypeFromExtension;
    }

    /* access modifiers changed from: protected */
    public void stop() {
        this.mAbort.set(true);
    }
}
