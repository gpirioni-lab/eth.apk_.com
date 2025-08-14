package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.parser.LottieCompositionMoshiParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import okio.Okio;

public abstract class LottieCompositionFactory {
    /* access modifiers changed from: private */
    public static final Map taskCache = new HashMap();

    public static LottieTask fromUrl(Context context, String str) {
        return fromUrl(context, str, "url_" + str);
    }

    public static LottieTask fromUrl(final Context context, final String str, final String str2) {
        return cache(str2, new Callable() {
            public LottieResult call() {
                return NetworkFetcher.fetchSync(context, str, str2);
            }
        });
    }

    public static LottieTask fromAsset(Context context, String str) {
        return fromAsset(context, str, "asset_" + str);
    }

    public static LottieTask fromAsset(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return cache(str2, new Callable() {
            public LottieResult call() {
                return LottieCompositionFactory.fromAssetSync(applicationContext, str, str2);
            }
        });
    }

    public static LottieResult fromAssetSync(Context context, String str) {
        return fromAssetSync(context, str, "asset_" + str);
    }

    public static LottieResult fromAssetSync(Context context, String str, String str2) {
        try {
            if (str.endsWith(".zip")) {
                return fromZipStreamSync(new ZipInputStream(context.getAssets().open(str)), str2);
            }
            return fromJsonInputStreamSync(context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new LottieResult((Throwable) e);
        }
    }

    public static LottieTask fromRawRes(Context context, int i) {
        return fromRawRes(context, i, rawResCacheKey(context, i));
    }

    public static LottieTask fromRawRes(Context context, final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return cache(str, new Callable() {
            public LottieResult call() {
                Context context = (Context) weakReference.get();
                if (context == null) {
                    context = applicationContext;
                }
                return LottieCompositionFactory.fromRawResSync(context, i, str);
            }
        });
    }

    public static LottieResult fromRawResSync(Context context, int i) {
        return fromRawResSync(context, i, rawResCacheKey(context, i));
    }

    public static LottieResult fromRawResSync(Context context, int i, String str) {
        try {
            return fromJsonInputStreamSync(context.getResources().openRawResource(i), str);
        } catch (Resources.NotFoundException e) {
            return new LottieResult((Throwable) e);
        }
    }

    private static String rawResCacheKey(Context context, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(isNightMode(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    private static boolean isNightMode(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static LottieTask fromJsonInputStream(final InputStream inputStream, final String str) {
        return cache(str, new Callable() {
            public LottieResult call() {
                return LottieCompositionFactory.fromJsonInputStreamSync(inputStream, str);
            }
        });
    }

    public static LottieResult fromJsonInputStreamSync(InputStream inputStream, String str) {
        return fromJsonInputStreamSync(inputStream, str, true);
    }

    private static LottieResult fromJsonInputStreamSync(InputStream inputStream, String str, boolean z) {
        try {
            return fromJsonReaderSync(JsonReader.of(Okio.buffer(Okio.source(inputStream))), str);
        } finally {
            if (z) {
                Utils.closeQuietly(inputStream);
            }
        }
    }

    public static LottieResult fromJsonReaderSync(JsonReader jsonReader, String str) {
        return fromJsonReaderSyncInternal(jsonReader, str, true);
    }

    private static LottieResult fromJsonReaderSyncInternal(JsonReader jsonReader, String str, boolean z) {
        try {
            LottieComposition parse = LottieCompositionMoshiParser.parse(jsonReader);
            if (str != null) {
                LottieCompositionCache.getInstance().put(str, parse);
            }
            LottieResult lottieResult = new LottieResult((Object) parse);
            if (z) {
                Utils.closeQuietly(jsonReader);
            }
            return lottieResult;
        } catch (Exception e) {
            LottieResult lottieResult2 = new LottieResult((Throwable) e);
            if (z) {
                Utils.closeQuietly(jsonReader);
            }
            return lottieResult2;
        } catch (Throwable th) {
            if (z) {
                Utils.closeQuietly(jsonReader);
            }
            throw th;
        }
    }

    public static LottieResult fromZipStreamSync(ZipInputStream zipInputStream, String str) {
        try {
            return fromZipStreamSyncInternal(zipInputStream, str);
        } finally {
            Utils.closeQuietly(zipInputStream);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.airbnb.lottie.LottieComposition} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.airbnb.lottie.LottieResult fromZipStreamSyncInternal(java.util.zip.ZipInputStream r6, java.lang.String r7) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.zip.ZipEntry r1 = r6.getNextEntry()     // Catch:{ IOException -> 0x010c }
            r2 = 0
            r3 = r2
        L_0x000b:
            if (r1 == 0) goto L_0x006e
            java.lang.String r4 = r1.getName()     // Catch:{ IOException -> 0x010c }
            java.lang.String r5 = "__MACOSX"
            boolean r5 = r4.contains(r5)     // Catch:{ IOException -> 0x010c }
            if (r5 == 0) goto L_0x001d
            r6.closeEntry()     // Catch:{ IOException -> 0x010c }
            goto L_0x0069
        L_0x001d:
            java.lang.String r1 = r1.getName()     // Catch:{ IOException -> 0x010c }
            java.lang.String r5 = ".json"
            boolean r1 = r1.contains(r5)     // Catch:{ IOException -> 0x010c }
            if (r1 == 0) goto L_0x0042
            okio.Source r1 = okio.Okio.source((java.io.InputStream) r6)     // Catch:{ IOException -> 0x010c }
            okio.BufferedSource r1 = okio.Okio.buffer((okio.Source) r1)     // Catch:{ IOException -> 0x010c }
            com.airbnb.lottie.parser.moshi.JsonReader r1 = com.airbnb.lottie.parser.moshi.JsonReader.of(r1)     // Catch:{ IOException -> 0x010c }
            r3 = 0
            com.airbnb.lottie.LottieResult r1 = fromJsonReaderSyncInternal(r1, r2, r3)     // Catch:{ IOException -> 0x010c }
            java.lang.Object r1 = r1.getValue()     // Catch:{ IOException -> 0x010c }
            r3 = r1
            com.airbnb.lottie.LottieComposition r3 = (com.airbnb.lottie.LottieComposition) r3     // Catch:{ IOException -> 0x010c }
            goto L_0x0069
        L_0x0042:
            java.lang.String r1 = ".png"
            boolean r1 = r4.contains(r1)     // Catch:{ IOException -> 0x010c }
            if (r1 != 0) goto L_0x0057
            java.lang.String r1 = ".webp"
            boolean r1 = r4.contains(r1)     // Catch:{ IOException -> 0x010c }
            if (r1 == 0) goto L_0x0053
            goto L_0x0057
        L_0x0053:
            r6.closeEntry()     // Catch:{ IOException -> 0x010c }
            goto L_0x0069
        L_0x0057:
            java.lang.String r1 = "/"
            java.lang.String[] r1 = r4.split(r1)     // Catch:{ IOException -> 0x010c }
            int r4 = r1.length     // Catch:{ IOException -> 0x010c }
            int r4 = r4 + -1
            r1 = r1[r4]     // Catch:{ IOException -> 0x010c }
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeStream(r6)     // Catch:{ IOException -> 0x010c }
            r0.put(r1, r4)     // Catch:{ IOException -> 0x010c }
        L_0x0069:
            java.util.zip.ZipEntry r1 = r6.getNextEntry()     // Catch:{ IOException -> 0x010c }
            goto L_0x000b
        L_0x006e:
            if (r3 != 0) goto L_0x007d
            com.airbnb.lottie.LottieResult r6 = new com.airbnb.lottie.LottieResult
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to parse composition"
            r7.<init>(r0)
            r6.<init>((java.lang.Throwable) r7)
            return r6
        L_0x007d:
            java.util.Set r6 = r0.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0085:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00b3
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            com.airbnb.lottie.LottieImageAsset r1 = findImageAssetForFileName(r3, r1)
            if (r1 == 0) goto L_0x0085
            java.lang.Object r0 = r0.getValue()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            int r2 = r1.getWidth()
            int r4 = r1.getHeight()
            android.graphics.Bitmap r0 = com.airbnb.lottie.utils.Utils.resizeBitmapIfNeeded(r0, r2, r4)
            r1.setBitmap(r0)
            goto L_0x0085
        L_0x00b3:
            java.util.Map r6 = r3.getImages()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x00bf:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00fd
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getValue()
            com.airbnb.lottie.LottieImageAsset r1 = (com.airbnb.lottie.LottieImageAsset) r1
            android.graphics.Bitmap r1 = r1.getBitmap()
            if (r1 != 0) goto L_0x00bf
            com.airbnb.lottie.LottieResult r6 = new com.airbnb.lottie.LottieResult
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "There is no image for "
            r1.append(r2)
            java.lang.Object r0 = r0.getValue()
            com.airbnb.lottie.LottieImageAsset r0 = (com.airbnb.lottie.LottieImageAsset) r0
            java.lang.String r0 = r0.getFileName()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r7.<init>(r0)
            r6.<init>((java.lang.Throwable) r7)
            return r6
        L_0x00fd:
            if (r7 == 0) goto L_0x0106
            com.airbnb.lottie.model.LottieCompositionCache r6 = com.airbnb.lottie.model.LottieCompositionCache.getInstance()
            r6.put(r7, r3)
        L_0x0106:
            com.airbnb.lottie.LottieResult r6 = new com.airbnb.lottie.LottieResult
            r6.<init>((java.lang.Object) r3)
            return r6
        L_0x010c:
            r6 = move-exception
            com.airbnb.lottie.LottieResult r7 = new com.airbnb.lottie.LottieResult
            r7.<init>((java.lang.Throwable) r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieCompositionFactory.fromZipStreamSyncInternal(java.util.zip.ZipInputStream, java.lang.String):com.airbnb.lottie.LottieResult");
    }

    private static LottieImageAsset findImageAssetForFileName(LottieComposition lottieComposition, String str) {
        for (LottieImageAsset lottieImageAsset : lottieComposition.getImages().values()) {
            if (lottieImageAsset.getFileName().equals(str)) {
                return lottieImageAsset;
            }
        }
        return null;
    }

    private static LottieTask cache(final String str, Callable callable) {
        final LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.getInstance().get(str);
        if (lottieComposition != null) {
            return new LottieTask(new Callable() {
                public LottieResult call() {
                    return new LottieResult((Object) LottieComposition.this);
                }
            });
        }
        if (str != null) {
            Map map = taskCache;
            if (map.containsKey(str)) {
                return (LottieTask) map.get(str);
            }
        }
        LottieTask lottieTask = new LottieTask(callable);
        if (str != null) {
            lottieTask.addListener(new LottieListener() {
                public void onResult(LottieComposition lottieComposition) {
                    LottieCompositionFactory.taskCache.remove(str);
                }
            });
            lottieTask.addFailureListener(new LottieListener() {
                public void onResult(Throwable th) {
                    LottieCompositionFactory.taskCache.remove(str);
                }
            });
            taskCache.put(str, lottieTask);
        }
        return lottieTask;
    }
}
