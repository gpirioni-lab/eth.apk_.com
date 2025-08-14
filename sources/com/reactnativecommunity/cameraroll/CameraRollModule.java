package com.reactnativecommunity.cameraroll;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.facebook.common.logging.FLog;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.module.annotations.ReactModule;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.crypto.tls.CipherSuite;
import org.bouncycastle.i18n.MessageBundle;

@ReactModule(name = "RNCCameraRoll")
public class CameraRollModule extends NativeCameraRollModuleSpec {
    private static final String ASSET_TYPE_ALL = "All";
    private static final String ASSET_TYPE_PHOTOS = "Photos";
    private static final String ASSET_TYPE_VIDEOS = "Videos";
    private static final String ERROR_UNABLE_TO_DELETE = "E_UNABLE_TO_DELETE";
    private static final String ERROR_UNABLE_TO_FILTER = "E_UNABLE_TO_FILTER";
    private static final String ERROR_UNABLE_TO_LOAD = "E_UNABLE_TO_LOAD";
    private static final String ERROR_UNABLE_TO_LOAD_PERMISSION = "E_UNABLE_TO_LOAD_PERMISSION";
    private static final String ERROR_UNABLE_TO_SAVE = "E_UNABLE_TO_SAVE";
    private static final String INCLUDE_ALBUMS = "albums";
    private static final String INCLUDE_FILENAME = "filename";
    private static final String INCLUDE_FILE_EXTENSION = "fileExtension";
    private static final String INCLUDE_FILE_SIZE = "fileSize";
    private static final String INCLUDE_IMAGE_SIZE = "imageSize";
    private static final String INCLUDE_LOCATION = "location";
    private static final String INCLUDE_ORIENTATION = "orientation";
    private static final String INCLUDE_PLAYABLE_DURATION = "playableDuration";
    private static final String INCLUDE_SOURCE_TYPE = "sourceType";
    public static final String NAME = "RNCCameraRoll";
    /* access modifiers changed from: private */
    public static final String[] PROJECTION = {"_id", "mime_type", "bucket_display_name", "datetaken", "date_added", "date_modified", Snapshot.WIDTH, Snapshot.HEIGHT, "_size", "_data", INCLUDE_ORIENTATION};
    private static final String SELECTION_BUCKET = "bucket_display_name = ?";

    public void addListener(String str) {
    }

    public String getName() {
        return NAME;
    }

    public void removeListeners(double d) {
    }

    public CameraRollModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void saveToCameraRoll(String str, ReadableMap readableMap, Promise promise) {
        new SaveToCameraRoll(getReactApplicationContext(), Uri.parse(str), readableMap, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    private static class SaveToCameraRoll extends GuardedAsyncTask {
        private final Context mContext;
        private final ReadableMap mOptions;
        private final Promise mPromise;
        private final Uri mUri;

        public SaveToCameraRoll(ReactContext reactContext, Uri uri, ReadableMap readableMap, Promise promise) {
            super(reactContext);
            this.mContext = reactContext;
            this.mUri = uri;
            this.mPromise = promise;
            this.mOptions = readableMap;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:101:0x01de A[SYNTHETIC, Splitter:B:101:0x01de] */
        /* JADX WARNING: Removed duplicated region for block: B:106:0x01e9 A[SYNTHETIC, Splitter:B:106:0x01e9] */
        /* JADX WARNING: Removed duplicated region for block: B:113:0x01f7 A[SYNTHETIC, Splitter:B:113:0x01f7] */
        /* JADX WARNING: Removed duplicated region for block: B:118:0x0202 A[SYNTHETIC, Splitter:B:118:0x0202] */
        /* JADX WARNING: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void doInBackgroundGuarded(java.lang.Void... r19) {
            /*
                r18 = this;
                r1 = r18
                java.lang.String r0 = "is_pending"
                java.lang.String r2 = "Could not close output channel"
                java.lang.String r3 = "Could not close input channel"
                java.lang.String r4 = "ReactNative"
                java.io.File r5 = new java.io.File
                android.net.Uri r6 = r1.mUri
                java.lang.String r6 = r6.getPath()
                r5.<init>(r6)
                android.net.Uri r6 = r1.mUri
                java.lang.String r6 = r6.toString()
                java.lang.String r6 = com.reactnativecommunity.cameraroll.Utils.getMimeType(r6)
                java.lang.String r7 = "video"
                r8 = 1
                r9 = 0
                if (r6 == 0) goto L_0x002e
                boolean r10 = r6.contains(r7)
                if (r10 == 0) goto L_0x002e
                r10 = r8
                goto L_0x002f
            L_0x002e:
                r10 = r9
            L_0x002f:
                java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
                com.facebook.react.bridge.ReadableMap r12 = r1.mOptions     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                java.lang.String r13 = "album"
                java.lang.String r12 = r12.getString(r13)     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                boolean r13 = android.text.TextUtils.isEmpty(r12)     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                if (r13 != 0) goto L_0x0043
                r13 = r8
                goto L_0x0044
            L_0x0043:
                r13 = r9
            L_0x0044:
                int r14 = android.os.Build.VERSION.SDK_INT     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                r15 = 29
                java.lang.String r11 = "E_UNABLE_TO_LOAD"
                if (r14 < r15) goto L_0x00dd
                android.content.ContentValues r7 = new android.content.ContentValues     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r7.<init>()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                if (r13 == 0) goto L_0x006e
                java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r13.<init>()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r14 = android.os.Environment.DIRECTORY_DCIM     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r13.append(r14)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r14 = java.io.File.separator     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r13.append(r14)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r13.append(r12)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r12 = r13.toString()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r13 = "relative_path"
                r7.put(r13, r12)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
            L_0x006e:
                java.lang.String r12 = "mime_type"
                r7.put(r12, r6)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r6 = "_display_name"
                java.lang.String r12 = r5.getName()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r7.put(r6, r12)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.Integer r6 = java.lang.Integer.valueOf(r8)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r7.put(r0, r6)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                android.content.Context r6 = r1.mContext     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                android.content.ContentResolver r6 = r6.getContentResolver()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                boolean r8 = r10.booleanValue()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                if (r8 == 0) goto L_0x0096
                android.net.Uri r8 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                android.net.Uri r8 = r6.insert(r8, r7)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                goto L_0x009c
            L_0x0096:
                android.net.Uri r8 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                android.net.Uri r8 = r6.insert(r8, r7)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
            L_0x009c:
                if (r8 != 0) goto L_0x00a5
                com.facebook.react.bridge.Promise r10 = r1.mPromise     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r12 = "ContentResolver#insert() returns null, insert failed"
                r10.reject((java.lang.String) r11, (java.lang.String) r12)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
            L_0x00a5:
                java.io.OutputStream r10 = r6.openOutputStream(r8)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch:{ IOException -> 0x00d0, all -> 0x00cd }
                r11.<init>(r5)     // Catch:{ IOException -> 0x00d0, all -> 0x00cd }
                long unused = android.os.FileUtils.copy(r11, r10)     // Catch:{ IOException -> 0x00ca }
                r7.clear()     // Catch:{ IOException -> 0x00ca }
                java.lang.Integer r5 = java.lang.Integer.valueOf(r9)     // Catch:{ IOException -> 0x00ca }
                r7.put(r0, r5)     // Catch:{ IOException -> 0x00ca }
                r5 = 0
                r6.update(r8, r7, r5, r5)     // Catch:{ IOException -> 0x00ca }
                com.facebook.react.bridge.WritableMap r0 = r1.getSingleAssetInfo(r8)     // Catch:{ IOException -> 0x00ca }
                com.facebook.react.bridge.Promise r5 = r1.mPromise     // Catch:{ IOException -> 0x00ca }
                r5.resolve(r0)     // Catch:{ IOException -> 0x00ca }
                goto L_0x01b5
            L_0x00ca:
                r0 = move-exception
                goto L_0x01d7
            L_0x00cd:
                r0 = move-exception
                r5 = r0
                goto L_0x00d5
            L_0x00d0:
                r0 = move-exception
                goto L_0x00da
            L_0x00d2:
                r0 = move-exception
                r5 = r0
                r10 = 0
            L_0x00d5:
                r11 = 0
                goto L_0x01f5
            L_0x00d8:
                r0 = move-exception
                r10 = 0
            L_0x00da:
                r11 = 0
                goto L_0x01d7
            L_0x00dd:
                if (r13 == 0) goto L_0x00fc
                com.facebook.react.bridge.ReadableMap r0 = r1.mOptions     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r6 = "type"
                java.lang.String r0 = r0.getString(r6)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                boolean r0 = r7.equals(r0)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                if (r0 == 0) goto L_0x00f5
                java.lang.String r0 = android.os.Environment.DIRECTORY_MOVIES     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                goto L_0x0102
            L_0x00f5:
                java.lang.String r0 = android.os.Environment.DIRECTORY_PICTURES     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                goto L_0x0102
            L_0x00fc:
                java.lang.String r0 = android.os.Environment.DIRECTORY_DCIM     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
            L_0x0102:
                if (r13 == 0) goto L_0x011e
                java.io.File r6 = new java.io.File     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r6.<init>(r0, r12)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                boolean r0 = r6.exists()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                if (r0 != 0) goto L_0x011d
                boolean r0 = r6.mkdirs()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                if (r0 != 0) goto L_0x011d
                com.facebook.react.bridge.Promise r0 = r1.mPromise     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r5 = "Album Directory not created. Did you request WRITE_EXTERNAL_STORAGE?"
                r0.reject((java.lang.String) r11, (java.lang.String) r5)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                return
            L_0x011d:
                r0 = r6
            L_0x011e:
                boolean r6 = r0.isDirectory()     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                if (r6 != 0) goto L_0x012c
                com.facebook.react.bridge.Promise r0 = r1.mPromise     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r5 = "External media storage directory not available"
                r0.reject((java.lang.String) r11, (java.lang.String) r5)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                return
            L_0x012c:
                java.io.File r6 = new java.io.File     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                java.lang.String r7 = r5.getName()     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                r6.<init>(r0, r7)     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                java.lang.String r7 = r5.getName()     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                r10 = 46
                int r11 = r7.indexOf(r10)     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                if (r11 < 0) goto L_0x0154
                int r11 = r7.lastIndexOf(r10)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r11 = r7.substring(r9, r11)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                int r10 = r7.lastIndexOf(r10)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r7 = r7.substring(r10)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r10 = r7
                r7 = r11
                goto L_0x0156
            L_0x0154:
                java.lang.String r10 = ""
            L_0x0156:
                r11 = r9
            L_0x0157:
                boolean r12 = r6.createNewFile()     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                if (r12 != 0) goto L_0x017d
                java.io.File r6 = new java.io.File     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r12.<init>()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r12.append(r7)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r13 = "_"
                r12.append(r13)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                int r13 = r11 + 1
                r12.append(r11)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r12.append(r10)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                java.lang.String r11 = r12.toString()     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r6.<init>(r0, r11)     // Catch:{ IOException -> 0x00d8, all -> 0x00d2 }
                r11 = r13
                goto L_0x0157
            L_0x017d:
                java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                r11.<init>(r5)     // Catch:{ IOException -> 0x01d3, all -> 0x01cd }
                java.io.FileOutputStream r10 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x01c9, all -> 0x01c4 }
                r10.<init>(r6)     // Catch:{ IOException -> 0x01c9, all -> 0x01c4 }
                java.nio.channels.FileChannel r12 = r10.getChannel()     // Catch:{ IOException -> 0x00ca }
                java.nio.channels.FileChannel r13 = r11.getChannel()     // Catch:{ IOException -> 0x00ca }
                r14 = 0
                java.nio.channels.FileChannel r0 = r11.getChannel()     // Catch:{ IOException -> 0x00ca }
                long r16 = r0.size()     // Catch:{ IOException -> 0x00ca }
                r12.transferFrom(r13, r14, r16)     // Catch:{ IOException -> 0x00ca }
                r11.close()     // Catch:{ IOException -> 0x00ca }
                r10.close()     // Catch:{ IOException -> 0x00ca }
                android.content.Context r0 = r1.mContext     // Catch:{ IOException -> 0x00ca }
                java.lang.String[] r5 = new java.lang.String[r8]     // Catch:{ IOException -> 0x00ca }
                java.lang.String r6 = r6.getAbsolutePath()     // Catch:{ IOException -> 0x00ca }
                r5[r9] = r6     // Catch:{ IOException -> 0x00ca }
                com.reactnativecommunity.cameraroll.CameraRollModule$SaveToCameraRoll$$ExternalSyntheticLambda3 r6 = new com.reactnativecommunity.cameraroll.CameraRollModule$SaveToCameraRoll$$ExternalSyntheticLambda3     // Catch:{ IOException -> 0x00ca }
                r6.<init>(r1)     // Catch:{ IOException -> 0x00ca }
                r7 = 0
                android.media.MediaScannerConnection.scanFile(r0, r5, r7, r6)     // Catch:{ IOException -> 0x00ca }
            L_0x01b5:
                r11.close()     // Catch:{ IOException -> 0x01b9 }
                goto L_0x01be
            L_0x01b9:
                r0 = move-exception
                r5 = r0
                com.facebook.common.logging.FLog.e((java.lang.String) r4, (java.lang.String) r3, (java.lang.Throwable) r5)
            L_0x01be:
                if (r10 == 0) goto L_0x01f2
                r10.close()     // Catch:{ IOException -> 0x01ed }
                goto L_0x01f2
            L_0x01c4:
                r0 = move-exception
                r7 = 0
                r5 = r0
                r10 = r7
                goto L_0x01f5
            L_0x01c9:
                r0 = move-exception
                r7 = 0
                r10 = r7
                goto L_0x01d7
            L_0x01cd:
                r0 = move-exception
                r7 = 0
                r5 = r0
                r10 = r7
                r11 = r10
                goto L_0x01f5
            L_0x01d3:
                r0 = move-exception
                r7 = 0
                r10 = r7
                r11 = r10
            L_0x01d7:
                com.facebook.react.bridge.Promise r5 = r1.mPromise     // Catch:{ all -> 0x01f3 }
                r5.reject((java.lang.Throwable) r0)     // Catch:{ all -> 0x01f3 }
                if (r11 == 0) goto L_0x01e7
                r11.close()     // Catch:{ IOException -> 0x01e2 }
                goto L_0x01e7
            L_0x01e2:
                r0 = move-exception
                r5 = r0
                com.facebook.common.logging.FLog.e((java.lang.String) r4, (java.lang.String) r3, (java.lang.Throwable) r5)
            L_0x01e7:
                if (r10 == 0) goto L_0x01f2
                r10.close()     // Catch:{ IOException -> 0x01ed }
                goto L_0x01f2
            L_0x01ed:
                r0 = move-exception
                r3 = r0
                com.facebook.common.logging.FLog.e((java.lang.String) r4, (java.lang.String) r2, (java.lang.Throwable) r3)
            L_0x01f2:
                return
            L_0x01f3:
                r0 = move-exception
                r5 = r0
            L_0x01f5:
                if (r11 == 0) goto L_0x0200
                r11.close()     // Catch:{ IOException -> 0x01fb }
                goto L_0x0200
            L_0x01fb:
                r0 = move-exception
                r6 = r0
                com.facebook.common.logging.FLog.e((java.lang.String) r4, (java.lang.String) r3, (java.lang.Throwable) r6)
            L_0x0200:
                if (r10 == 0) goto L_0x020b
                r10.close()     // Catch:{ IOException -> 0x0206 }
                goto L_0x020b
            L_0x0206:
                r0 = move-exception
                r3 = r0
                com.facebook.common.logging.FLog.e((java.lang.String) r4, (java.lang.String) r2, (java.lang.Throwable) r3)
            L_0x020b:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.reactnativecommunity.cameraroll.CameraRollModule.SaveToCameraRoll.doInBackgroundGuarded(java.lang.Void[]):void");
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$doInBackgroundGuarded$0(String str, Uri uri) {
            if (uri != null) {
                try {
                    this.mPromise.resolve(getSingleAssetInfo(uri));
                } catch (Exception e) {
                    this.mPromise.reject(CameraRollModule.ERROR_UNABLE_TO_SAVE, e.getMessage());
                }
            } else {
                this.mPromise.reject(CameraRollModule.ERROR_UNABLE_TO_SAVE, "Could not add image to gallery");
            }
        }

        private WritableMap getSingleAssetInfo(Uri uri) {
            ContentResolver contentResolver = this.mContext.getContentResolver();
            Cursor query = contentResolver.query(uri, CameraRollModule.PROJECTION, (String) null, (String[]) null, (String) null);
            if (query != null) {
                query.moveToFirst();
                WritableMap r0 = CameraRollModule.convertMediaToMap(contentResolver, query, CameraRollModule$SaveToCameraRoll$$ExternalSyntheticBackport2.m(new Object[]{CameraRollModule.INCLUDE_LOCATION, CameraRollModule.INCLUDE_FILENAME, CameraRollModule.INCLUDE_FILE_SIZE, CameraRollModule.INCLUDE_FILE_EXTENSION, CameraRollModule.INCLUDE_IMAGE_SIZE, CameraRollModule.INCLUDE_PLAYABLE_DURATION, CameraRollModule.INCLUDE_ORIENTATION, CameraRollModule.INCLUDE_ALBUMS, CameraRollModule.INCLUDE_SOURCE_TYPE}));
                query.close();
                return r0;
            }
            throw new RuntimeException("Failed to find the photo that was just saved!");
        }
    }

    @ReactMethod
    public void getPhotos(ReadableMap readableMap, Promise promise) {
        ReadableMap readableMap2 = readableMap;
        new GetMediaTask(getReactApplicationContext(), readableMap2.getInt("first"), readableMap2.hasKey("after") ? readableMap2.getString("after") : null, readableMap2.hasKey("groupName") ? readableMap2.getString("groupName") : null, readableMap2.hasKey("mimeTypes") ? readableMap2.getArray("mimeTypes") : null, readableMap2.hasKey("assetType") ? readableMap2.getString("assetType") : ASSET_TYPE_PHOTOS, readableMap2.hasKey("fromTime") ? (long) readableMap2.getDouble("fromTime") : 0, readableMap2.hasKey("toTime") ? (long) readableMap2.getDouble("toTime") : 0, readableMap2.hasKey("include") ? readableMap2.getArray("include") : null, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    private static class GetMediaTask extends GuardedAsyncTask {
        private final String mAfter;
        private final String mAssetType;
        private final Context mContext;
        private final int mFirst;
        private final long mFromTime;
        private final String mGroupName;
        private final Set mInclude;
        private final ReadableArray mMimeTypes;
        private final Promise mPromise;
        private final long mToTime;

        private GetMediaTask(ReactContext reactContext, int i, String str, String str2, ReadableArray readableArray, String str3, long j, long j2, ReadableArray readableArray2, Promise promise) {
            super(reactContext);
            this.mContext = reactContext;
            this.mFirst = i;
            this.mAfter = str;
            this.mGroupName = str2;
            this.mMimeTypes = readableArray;
            this.mPromise = promise;
            this.mAssetType = str3;
            this.mFromTime = j;
            this.mToTime = j2;
            this.mInclude = createSetFromIncludeArray(readableArray2);
        }

        private static Set createSetFromIncludeArray(ReadableArray readableArray) {
            HashSet hashSet = new HashSet();
            if (readableArray == null) {
                return hashSet;
            }
            for (int i = 0; i < readableArray.size(); i++) {
                String string = readableArray.getString(i);
                if (string != null) {
                    hashSet.add(string);
                }
            }
            return hashSet;
        }

        /* access modifiers changed from: protected */
        public void doInBackgroundGuarded(Void... voidArr) {
            Cursor cursor;
            StringBuilder sb = new StringBuilder("1");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.mGroupName)) {
                sb.append(" AND bucket_display_name = ?");
                arrayList.add(this.mGroupName);
            }
            if (this.mAssetType.equals(CameraRollModule.ASSET_TYPE_PHOTOS)) {
                sb.append(" AND media_type = 1");
            } else if (this.mAssetType.equals(CameraRollModule.ASSET_TYPE_VIDEOS)) {
                sb.append(" AND media_type = 3");
            } else if (this.mAssetType.equals(CameraRollModule.ASSET_TYPE_ALL)) {
                sb.append(" AND media_type IN (3,1)");
            } else {
                this.mPromise.reject(CameraRollModule.ERROR_UNABLE_TO_FILTER, "Invalid filter option: '" + this.mAssetType + "'. Expected one of '" + CameraRollModule.ASSET_TYPE_PHOTOS + "', '" + CameraRollModule.ASSET_TYPE_VIDEOS + "' or '" + CameraRollModule.ASSET_TYPE_ALL + "'.");
                return;
            }
            ReadableArray readableArray = this.mMimeTypes;
            int i = 0;
            if (readableArray != null && readableArray.size() > 0) {
                sb.append(" AND mime_type IN (");
                for (int i2 = 0; i2 < this.mMimeTypes.size(); i2++) {
                    sb.append("?,");
                    arrayList.add(this.mMimeTypes.getString(i2));
                }
                sb.replace(sb.length() - 1, sb.length(), ")");
            }
            long j = this.mFromTime;
            if (j > 0) {
                sb.append(" AND (datetaken > ? OR ( datetaken IS NULL AND date_added> ? ))");
                arrayList.add(this.mFromTime + "");
                arrayList.add((j / 1000) + "");
            }
            long j2 = this.mToTime;
            if (j2 > 0) {
                sb.append(" AND (datetaken <= ? OR ( datetaken IS NULL AND date_added <= ? ))");
                arrayList.add(this.mToTime + "");
                arrayList.add((j2 / 1000) + "");
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            ContentResolver contentResolver = this.mContext.getContentResolver();
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    Bundle bundle = new Bundle();
                    bundle.putString("android:query-arg-sql-selection", sb.toString());
                    bundle.putStringArray("android:query-arg-sql-selection-args", (String[]) arrayList.toArray(new String[arrayList.size()]));
                    bundle.putString("android:query-arg-sql-sort-order", "date_added DESC, date_modified DESC");
                    bundle.putInt("android:query-arg-limit", this.mFirst + 1);
                    if (!TextUtils.isEmpty(this.mAfter)) {
                        bundle.putInt("android:query-arg-offset", Integer.parseInt(this.mAfter));
                    }
                    cursor = contentResolver.query(MediaStore.Files.getContentUri("external"), CameraRollModule.PROJECTION, bundle, (CancellationSignal) null);
                } else {
                    String str = "limit=" + (this.mFirst + 1);
                    if (!TextUtils.isEmpty(this.mAfter)) {
                        str = "limit=" + this.mAfter + "," + (this.mFirst + 1);
                    }
                    cursor = contentResolver.query(MediaStore.Files.getContentUri("external").buildUpon().encodedQuery(str).build(), CameraRollModule.PROJECTION, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]), "date_added DESC, date_modified DESC");
                }
                if (cursor == null) {
                    this.mPromise.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD, "Could not get media");
                    return;
                }
                CameraRollModule.putEdges(contentResolver, cursor, writableNativeMap, this.mFirst, this.mInclude);
                int i3 = this.mFirst;
                if (!TextUtils.isEmpty(this.mAfter)) {
                    i = Integer.parseInt(this.mAfter);
                }
                CameraRollModule.putPageInfo(cursor, writableNativeMap, i3, i);
                cursor.close();
                this.mPromise.resolve(writableNativeMap);
            } catch (SecurityException e) {
                this.mPromise.reject(CameraRollModule.ERROR_UNABLE_TO_LOAD_PERMISSION, "Could not get media: need READ_EXTERNAL_STORAGE permission", (Throwable) e);
            } catch (Throwable th) {
                cursor.close();
                this.mPromise.resolve(writableNativeMap);
                throw th;
            }
        }
    }

    @ReactMethod
    public void getAlbums(ReadableMap readableMap, Promise promise) {
        Cursor query;
        WritableNativeArray writableNativeArray;
        String string = readableMap.hasKey("assetType") ? readableMap.getString("assetType") : ASSET_TYPE_ALL;
        StringBuilder sb = new StringBuilder("1");
        ArrayList arrayList = new ArrayList();
        if (string.equals(ASSET_TYPE_PHOTOS)) {
            sb.append(" AND media_type = 1");
        } else if (string.equals(ASSET_TYPE_VIDEOS)) {
            sb.append(" AND media_type = 3");
        } else if (string.equals(ASSET_TYPE_ALL)) {
            sb.append(" AND media_type IN (3,1)");
        } else {
            promise.reject(ERROR_UNABLE_TO_FILTER, "Invalid filter option: '" + string + "'. Expected one of '" + ASSET_TYPE_PHOTOS + "', '" + ASSET_TYPE_VIDEOS + "' or '" + ASSET_TYPE_ALL + "'.");
            return;
        }
        try {
            query = getReactApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"bucket_display_name"}, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]), (String) null);
            if (query == null) {
                promise.reject(ERROR_UNABLE_TO_LOAD, "Could not get media");
                return;
            }
            writableNativeArray = new WritableNativeArray();
            if (query.moveToFirst()) {
                HashMap hashMap = new HashMap();
                do {
                    int columnIndex = query.getColumnIndex("bucket_display_name");
                    if (columnIndex >= 0) {
                        String string2 = query.getString(columnIndex);
                        if (string2 != null) {
                            Integer num = (Integer) hashMap.get(string2);
                            if (num == null) {
                                hashMap.put(string2, 1);
                            } else {
                                hashMap.put(string2, Integer.valueOf(num.intValue() + 1));
                            }
                        }
                    } else {
                        throw new IndexOutOfBoundsException();
                    }
                } while (query.moveToNext());
                for (Map.Entry entry : hashMap.entrySet()) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putString(MessageBundle.TITLE_ENTRY, (String) entry.getKey());
                    writableNativeMap.putInt("count", ((Integer) entry.getValue()).intValue());
                    writableNativeArray.pushMap(writableNativeMap);
                }
            }
            query.close();
            promise.resolve(writableNativeArray);
        } catch (Exception e) {
            promise.reject(ERROR_UNABLE_TO_LOAD, "Could not get media", (Throwable) e);
        } catch (Throwable th) {
            query.close();
            promise.resolve(writableNativeArray);
            throw th;
        }
    }

    /* access modifiers changed from: private */
    public static void putPageInfo(Cursor cursor, WritableMap writableMap, int i, int i2) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putBoolean("has_next_page", i < cursor.getCount());
        if (i < cursor.getCount()) {
            writableNativeMap.putString("end_cursor", Integer.toString(i2 + i));
        }
        writableMap.putMap("page_info", writableNativeMap);
    }

    /* access modifiers changed from: private */
    public static WritableMap convertMediaToMap(ContentResolver contentResolver, Cursor cursor, Set<String> set) {
        Cursor cursor2 = cursor;
        Set<String> set2 = set;
        int columnIndex = cursor2.getColumnIndex("_id");
        int columnIndex2 = cursor2.getColumnIndex("mime_type");
        int columnIndex3 = cursor2.getColumnIndex("bucket_display_name");
        int columnIndex4 = cursor2.getColumnIndex("datetaken");
        int columnIndex5 = cursor2.getColumnIndex("date_added");
        int columnIndex6 = cursor2.getColumnIndex("date_modified");
        int columnIndex7 = cursor2.getColumnIndex(Snapshot.WIDTH);
        int columnIndex8 = cursor2.getColumnIndex(Snapshot.HEIGHT);
        int columnIndex9 = cursor2.getColumnIndex("_size");
        int columnIndex10 = cursor2.getColumnIndex("_data");
        int columnIndex11 = cursor2.getColumnIndex(INCLUDE_ORIENTATION);
        boolean contains = set2.contains(INCLUDE_LOCATION);
        boolean contains2 = set2.contains(INCLUDE_FILENAME);
        boolean contains3 = set2.contains(INCLUDE_FILE_SIZE);
        boolean contains4 = set2.contains(INCLUDE_FILE_EXTENSION);
        boolean contains5 = set2.contains(INCLUDE_IMAGE_SIZE);
        boolean contains6 = set2.contains(INCLUDE_PLAYABLE_DURATION);
        boolean contains7 = set2.contains(INCLUDE_ORIENTATION);
        boolean contains8 = set2.contains(INCLUDE_ALBUMS);
        boolean contains9 = set2.contains(INCLUDE_SOURCE_TYPE);
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        WritableNativeMap writableNativeMap2 = new WritableNativeMap();
        WritableNativeMap writableNativeMap3 = writableNativeMap2;
        WritableNativeMap writableNativeMap4 = writableNativeMap;
        if (!putImageInfo(contentResolver, cursor, writableNativeMap2, columnIndex7, columnIndex8, columnIndex9, columnIndex10, columnIndex11, columnIndex2, contains2, contains3, contains4, contains5, contains6, contains7)) {
            return null;
        }
        Cursor cursor3 = cursor;
        WritableNativeMap writableNativeMap5 = writableNativeMap3;
        putBasicNodeInfo(cursor3, writableNativeMap5, columnIndex, columnIndex2, columnIndex3, columnIndex4, columnIndex5, columnIndex6, contains8, contains9);
        putLocationInfo(cursor3, writableNativeMap5, columnIndex10, contains, columnIndex2, contentResolver);
        writableNativeMap4.putMap("node", writableNativeMap5);
        return writableNativeMap4;
    }

    /* access modifiers changed from: private */
    public static void putEdges(ContentResolver contentResolver, Cursor cursor, WritableMap writableMap, int i, Set<String> set) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        cursor.moveToFirst();
        int i2 = 0;
        while (i2 < i && !cursor.isAfterLast()) {
            WritableMap convertMediaToMap = convertMediaToMap(contentResolver, cursor, set);
            if (convertMediaToMap != null) {
                writableNativeArray.pushMap(convertMediaToMap);
            } else {
                i2--;
            }
            cursor.moveToNext();
            i2++;
        }
        writableMap.putArray("edges", writableNativeArray);
    }

    private static void putBasicNodeInfo(Cursor cursor, WritableMap writableMap, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        writableMap.putString("id", Long.toString(cursor.getLong(i)));
        writableMap.putString("type", cursor.getString(i2));
        writableMap.putArray("subTypes", Arguments.createArray());
        if (z2) {
            writableMap.putString(INCLUDE_SOURCE_TYPE, "UserLibrary");
        } else {
            writableMap.putNull(INCLUDE_SOURCE_TYPE);
        }
        WritableArray createArray = Arguments.createArray();
        if (z) {
            createArray.pushString(cursor.getString(i3));
        }
        writableMap.putArray("group_name", createArray);
        long j = cursor.getLong(i4);
        if (j == 0) {
            j = cursor.getLong(i5) * 1000;
        }
        writableMap.putDouble("timestamp", ((double) j) / 1000.0d);
        writableMap.putDouble("modificationTimestamp", (double) cursor.getLong(i6));
    }

    private static boolean putImageInfo(ContentResolver contentResolver, Cursor cursor, WritableMap writableMap, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Cursor cursor2 = cursor;
        int i7 = i5;
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        int columnIndex = cursor2.getColumnIndex("_id");
        Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), columnIndex >= 0 ? cursor2.getLong(columnIndex) : -1);
        writableNativeMap.putString("uri", withAppendedId.toString());
        String string = cursor2.getString(i6);
        boolean z7 = string != null && string.startsWith("video");
        boolean putImageSize = putImageSize(contentResolver, cursor, writableNativeMap, i, i2, i5, withAppendedId, z7, z4);
        boolean putPlayableDuration = putPlayableDuration(contentResolver, writableNativeMap, withAppendedId, z7, z5);
        if (z) {
            writableNativeMap.putString(INCLUDE_FILENAME, new File(cursor2.getString(i4)).getName());
        } else {
            writableNativeMap.putNull(INCLUDE_FILENAME);
        }
        if (z2) {
            writableNativeMap.putDouble(INCLUDE_FILE_SIZE, (double) cursor2.getLong(i3));
        } else {
            writableNativeMap.putNull(INCLUDE_FILE_SIZE);
        }
        if (z3) {
            writableNativeMap.putString("extension", Utils.getExtension(string));
        } else {
            writableNativeMap.putNull("extension");
        }
        if (!z6) {
            writableNativeMap.putNull(INCLUDE_ORIENTATION);
        } else if (cursor2.isNull(i7)) {
            writableNativeMap.putInt(INCLUDE_ORIENTATION, cursor2.getInt(i7));
        } else {
            writableNativeMap.putInt(INCLUDE_ORIENTATION, 0);
        }
        writableMap.putMap("image", writableNativeMap);
        return putImageSize && putPlayableDuration;
    }

    private static boolean putPlayableDuration(ContentResolver contentResolver, WritableMap writableMap, Uri uri, boolean z, boolean z2) {
        AssetFileDescriptor assetFileDescriptor;
        writableMap.putNull(INCLUDE_PLAYABLE_DURATION);
        boolean z3 = true;
        if (z2 && z) {
            boolean z4 = false;
            Integer num = null;
            try {
                assetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            } catch (FileNotFoundException e) {
                FLog.e("ReactNative", "Could not open asset file " + uri.toString(), (Throwable) e);
                z3 = false;
                assetFileDescriptor = null;
            }
            if (assetFileDescriptor != null) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor());
                } catch (RuntimeException unused) {
                }
                try {
                    num = Integer.valueOf(Integer.parseInt(mediaMetadataRetriever.extractMetadata(9)) / 1000);
                    z4 = z3;
                } catch (NumberFormatException e2) {
                    FLog.e("ReactNative", "Number format exception occurred while trying to fetch video metadata for " + uri.toString(), (Throwable) e2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception unused2) {
                }
                z3 = z4;
            }
            if (assetFileDescriptor != null) {
                try {
                    assetFileDescriptor.close();
                } catch (IOException unused3) {
                }
            }
            if (num != null) {
                writableMap.putInt(INCLUDE_PLAYABLE_DURATION, num.intValue());
            }
        }
        return z3;
    }

    private static boolean putImageSize(ContentResolver contentResolver, Cursor cursor, WritableMap writableMap, int i, int i2, int i3, Uri uri, boolean z, boolean z2) {
        int i4;
        AssetFileDescriptor assetFileDescriptor;
        boolean z3;
        Cursor cursor2 = cursor;
        WritableMap writableMap2 = writableMap;
        int i5 = i3;
        writableMap2.putNull(Snapshot.WIDTH);
        writableMap2.putNull(Snapshot.HEIGHT);
        boolean z4 = true;
        if (!z2) {
            return true;
        }
        int i6 = cursor2.getInt(i);
        int i7 = cursor2.getInt(i2);
        if (i6 <= 0 || i7 <= 0) {
            boolean z5 = false;
            try {
                assetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                z3 = true;
            } catch (FileNotFoundException e) {
                FLog.e("ReactNative", "Could not open asset file " + uri.toString(), (Throwable) e);
                z3 = false;
                assetFileDescriptor = null;
            }
            if (assetFileDescriptor != null) {
                if (z) {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    try {
                        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor());
                    } catch (RuntimeException unused) {
                    }
                    try {
                        i6 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                        i7 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                        z5 = z3;
                    } catch (NumberFormatException e2) {
                        FLog.e("ReactNative", "Number format exception occurred while trying to fetch video metadata for " + uri.toString(), (Throwable) e2);
                    }
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused2) {
                    }
                    z4 = z5;
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFileDescriptor(assetFileDescriptor.getFileDescriptor(), (Rect) null, options);
                    int i8 = options.outWidth;
                    i7 = options.outHeight;
                    i6 = i8;
                    z4 = z3;
                }
                try {
                    assetFileDescriptor.close();
                } catch (IOException e3) {
                    FLog.e("ReactNative", "Can't close media descriptor " + uri.toString(), (Throwable) e3);
                }
            } else {
                z4 = z3;
            }
        }
        if (!cursor2.isNull(i5) && (i4 = cursor2.getInt(i5)) >= 0 && i4 % CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA256 != 0) {
            int i9 = i7;
            i7 = i6;
            i6 = i9;
        }
        writableMap2.putInt(Snapshot.WIDTH, i6);
        writableMap2.putInt(Snapshot.HEIGHT, i7);
        return z4;
    }

    private static void putLocationInfo(Cursor cursor, WritableMap writableMap, int i, boolean z, int i2, ContentResolver contentResolver) {
        AssetFileDescriptor assetFileDescriptor;
        writableMap.putNull(INCLUDE_LOCATION);
        if (z) {
            try {
                String string = cursor.getString(i2);
                if (string != null && string.startsWith("video")) {
                    Uri parse = Uri.parse("file://" + cursor.getString(i));
                    try {
                        assetFileDescriptor = contentResolver.openAssetFileDescriptor(parse, "r");
                    } catch (FileNotFoundException e) {
                        FLog.e("ReactNative", "Could not open asset file " + parse.toString(), (Throwable) e);
                        assetFileDescriptor = null;
                    }
                    if (assetFileDescriptor != null) {
                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                        try {
                            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor());
                        } catch (RuntimeException unused) {
                        }
                        try {
                            String extractMetadata = mediaMetadataRetriever.extractMetadata(23);
                            if (extractMetadata != null) {
                                String replaceAll = extractMetadata.replaceAll("/", "");
                                WritableNativeMap writableNativeMap = new WritableNativeMap();
                                writableNativeMap.putDouble("latitude", Double.parseDouble(replaceAll.split("[+]|[-]")[1]));
                                writableNativeMap.putDouble("longitude", Double.parseDouble(replaceAll.split("[+]|[-]")[2]));
                                writableMap.putMap(INCLUDE_LOCATION, writableNativeMap);
                            }
                        } catch (NumberFormatException e2) {
                            FLog.e("ReactNative", "Number format exception occurred while trying to fetch video metadata for " + parse.toString(), (Throwable) e2);
                        }
                        try {
                            mediaMetadataRetriever.release();
                        } catch (Exception unused2) {
                        }
                    }
                    if (assetFileDescriptor != null) {
                        try {
                            assetFileDescriptor.close();
                        } catch (IOException unused3) {
                        }
                    }
                } else {
                    ExifInterface exifInterface = new ExifInterface(cursor.getString(i));
                    float[] fArr = new float[2];
                    if (exifInterface.getLatLong(fArr)) {
                        double d = (double) fArr[0];
                        WritableNativeMap writableNativeMap2 = new WritableNativeMap();
                        writableNativeMap2.putDouble("longitude", (double) fArr[1]);
                        writableNativeMap2.putDouble("latitude", d);
                        writableMap.putMap(INCLUDE_LOCATION, writableNativeMap2);
                    }
                }
            } catch (IOException e3) {
                FLog.e("ReactNative", "Could not read the metadata", (Throwable) e3);
            }
        }
    }

    @ReactMethod
    public void deletePhotos(ReadableArray readableArray, Promise promise) {
        if (readableArray.size() == 0) {
            promise.reject(ERROR_UNABLE_TO_DELETE, "Need at least one URI to delete");
        } else {
            new DeletePhotos(getReactApplicationContext(), readableArray, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    @ReactMethod
    public void getPhotoByInternalID(String str, ReadableMap readableMap, Promise promise) {
        promise.reject("CameraRoll:getPhotoByInternalID", "getPhotoByInternalID is not supported on Android");
    }

    private static class DeletePhotos extends GuardedAsyncTask {
        private final Context mContext;
        private final Promise mPromise;
        private final ReadableArray mUris;

        public DeletePhotos(ReactContext reactContext, ReadableArray readableArray, Promise promise) {
            super(reactContext);
            this.mContext = reactContext;
            this.mUris = readableArray;
            this.mPromise = promise;
        }

        /* access modifiers changed from: protected */
        public void doInBackgroundGuarded(Void... voidArr) {
            ContentResolver contentResolver = this.mContext.getContentResolver();
            String[] strArr = {"_id"};
            String str = "?";
            for (int i = 1; i < this.mUris.size(); i++) {
                str = str + ", ?";
            }
            String str2 = "_data IN (" + str + ")";
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String[] strArr2 = new String[this.mUris.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < this.mUris.size(); i3++) {
                strArr2[i3] = Uri.parse(this.mUris.getString(i3)).getPath();
            }
            Cursor query = contentResolver.query(uri, strArr, str2, strArr2, (String) null);
            while (query.moveToNext()) {
                if (contentResolver.delete(ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, query.getLong(query.getColumnIndexOrThrow("_id"))), (String) null, (String[]) null) == 1) {
                    i2++;
                }
            }
            query.close();
            if (i2 == this.mUris.size()) {
                this.mPromise.resolve(Boolean.TRUE);
                return;
            }
            this.mPromise.reject(CameraRollModule.ERROR_UNABLE_TO_DELETE, "Could not delete all media, only deleted " + i2 + " photos.");
        }
    }

    @ReactMethod
    public void getPhotoThumbnail(String str, ReadableMap readableMap, Promise promise) {
        promise.reject("CameraRoll:getPhotoThumbnail", "getPhotoThumbnail is not supported on Android");
    }

    @ReactMethod
    public void getPhotosCountiOS(String str, Promise promise) {
        promise.reject("CameraRoll:getPhotosCountiOS", "getPhotosCountiOS is not supported on Android");
    }

    @ReactMethod
    public void getFavoritesiOS(String str, Promise promise) {
        promise.reject("CameraRoll:getFavoritesiOS", "getFavoritesiOS is not supported on Android");
    }
}
