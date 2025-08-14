package com.facebook.soloader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.soloader.SysUtil;
import com.facebook.soloader.nativeloader.NativeLoader;
import com.facebook.soloader.nativeloader.SystemDelegate;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.bouncycastle.asn1.cmp.PKIFailureInfo;

public class SoLoader {
    private static final String[] DEFAULT_DENY_LIST = {System.mapLibraryName("breakpad")};
    static final boolean SYSTRACE_LIBRARY_LOADING = true;
    private static boolean isEnabled = true;
    private static int sAppType = 0;
    private static ApplicationSoSource sApplicationSoSource;
    private static UnpackingSoSource[] sBackupSoSources;
    private static int sFlags;
    private static final Set sLoadedAndMergedLibraries = Collections.newSetFromMap(new ConcurrentHashMap());
    private static final HashSet sLoadedLibraries = new HashSet();
    private static final Map sLoadingLibraries = new HashMap();
    static SoFileLoader sSoFileLoader;
    private static volatile SoSource[] sSoSources = null;
    private static final ReentrantReadWriteLock sSoSourcesLock = new ReentrantReadWriteLock();
    private static final AtomicInteger sSoSourcesVersion = new AtomicInteger(0);

    public static void init(Context context, int i) {
        init(context, i, (SoFileLoader) null, DEFAULT_DENY_LIST);
    }

    public static void init(Context context, int i, SoFileLoader soFileLoader, String[] strArr) {
        if (!isInitialized()) {
            StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
            try {
                boolean initEnableConfig = initEnableConfig(context);
                isEnabled = initEnableConfig;
                if (initEnableConfig) {
                    int appType = getAppType(context, i);
                    sAppType = appType;
                    if ((i & 128) == 0 && SysUtil.isSupportedDirectLoad(context, appType)) {
                        i |= 72;
                    }
                    initSoLoader(soFileLoader);
                    initSoSources(context, i, strArr);
                    Log.v("SoLoader", "Init SoLoader delegate");
                    NativeLoader.initIfUninitialized(new NativeLoaderToSoLoaderDelegate());
                } else {
                    initDummySoSource();
                    Log.v("SoLoader", "Init System Loader delegate");
                    NativeLoader.initIfUninitialized(new SystemDelegate());
                }
            } finally {
                StrictMode.setThreadPolicy(allowThreadDiskWrites);
            }
        }
    }

    public static void init(Context context, boolean z) {
        try {
            init(context, z ? 1 : 0, (SoFileLoader) null, DEFAULT_DENY_LIST);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x003d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean initEnableConfig(android.content.Context r4) {
        /*
            r0 = 0
            java.lang.String r1 = r4.getPackageName()     // Catch:{ Exception -> 0x0014 }
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch:{ Exception -> 0x0012 }
            r2 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r1, r2)     // Catch:{ Exception -> 0x0012 }
            android.os.Bundle r0 = r4.metaData     // Catch:{ Exception -> 0x0012 }
            goto L_0x0031
        L_0x0012:
            r4 = move-exception
            goto L_0x0016
        L_0x0014:
            r4 = move-exception
            r1 = r0
        L_0x0016:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unexpected issue with package manager ("
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = ")"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "SoLoader"
            android.util.Log.w(r2, r1, r4)
        L_0x0031:
            r4 = 1
            if (r0 == 0) goto L_0x003e
            java.lang.String r1 = "com.facebook.soloader.enabled"
            boolean r0 = r0.getBoolean(r1, r4)
            if (r0 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r4 = 0
        L_0x003e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.initEnableConfig(android.content.Context):boolean");
    }

    private static void initSoSources(Context context, int i, String[] strArr) {
        if (sSoSources == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
            reentrantReadWriteLock.writeLock().lock();
            try {
                if (sSoSources != null) {
                    reentrantReadWriteLock.writeLock().unlock();
                    return;
                }
                sFlags = i;
                ArrayList arrayList = new ArrayList();
                AddSystemLibSoSource(arrayList, strArr);
                if (context != null) {
                    if ((i & 1) != 0) {
                        addApplicationSoSource(context, arrayList, getApplicationSoSourceFlags());
                        sBackupSoSources = null;
                        if (Log.isLoggable("SoLoader", 3)) {
                            Log.d("SoLoader", "adding exo package source: lib-main");
                        }
                        arrayList.add(0, new ExoSoSource(context, "lib-main"));
                    } else {
                        if ((i & 64) != 0) {
                            addDirectApkSoSource(context, arrayList);
                        }
                        addApplicationSoSource(context, arrayList, getApplicationSoSourceFlags());
                        AddBackupSoSource(context, arrayList, 1);
                    }
                }
                SoSource[] soSourceArr = (SoSource[]) arrayList.toArray(new SoSource[arrayList.size()]);
                int makePrepareFlags = makePrepareFlags();
                int length = soSourceArr.length;
                while (true) {
                    int i2 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    if (Log.isLoggable("SoLoader", 3)) {
                        Log.d("SoLoader", "Preparing SO source: " + soSourceArr[i2]);
                    }
                    boolean z = SYSTRACE_LIBRARY_LOADING;
                    if (z) {
                        Api18TraceUtils.beginTraceSection("SoLoader", "_", soSourceArr[i2].getClass().getSimpleName());
                    }
                    soSourceArr[i2].prepare(makePrepareFlags);
                    if (z) {
                        Api18TraceUtils.endSection();
                    }
                    length = i2;
                }
                sSoSources = soSourceArr;
                sSoSourcesVersion.getAndIncrement();
                if (Log.isLoggable("SoLoader", 3)) {
                    Log.d("SoLoader", "init finish: " + sSoSources.length + " SO sources prepared");
                }
            } finally {
                sSoSourcesLock.writeLock().unlock();
            }
        }
    }

    private static void initDummySoSource() {
        if (sSoSources == null) {
            ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
            reentrantReadWriteLock.writeLock().lock();
            try {
                if (sSoSources != null) {
                    reentrantReadWriteLock.writeLock().unlock();
                    return;
                }
                sSoSources = new SoSource[0];
                reentrantReadWriteLock.writeLock().unlock();
            } catch (Throwable th) {
                sSoSourcesLock.writeLock().unlock();
                throw th;
            }
        }
    }

    private static int getApplicationSoSourceFlags() {
        int i = sAppType;
        if (i == 1) {
            return 0;
        }
        if (i == 2 || i == 3) {
            return 1;
        }
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    private static void addDirectApkSoSource(Context context, ArrayList arrayList) {
        if (context.getApplicationInfo().splitSourceDirs != null) {
            for (String file : context.getApplicationInfo().splitSourceDirs) {
                DirectApkSoSource directApkSoSource = new DirectApkSoSource(new File(file));
                if (Log.isLoggable("SoLoader", 3)) {
                    Log.d("SoLoader", "validating/adding directApk source from splitApk: " + directApkSoSource.toString());
                }
                if (directApkSoSource.isValid()) {
                    arrayList.add(0, directApkSoSource);
                }
            }
        }
        DirectApkSoSource directApkSoSource2 = new DirectApkSoSource(context);
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", "validating/adding directApk source: " + directApkSoSource2.toString());
        }
        if (directApkSoSource2.isValid()) {
            arrayList.add(0, directApkSoSource2);
        }
    }

    private static void addApplicationSoSource(Context context, ArrayList arrayList, int i) {
        sApplicationSoSource = new ApplicationSoSource(context, i);
        if (Log.isLoggable("SoLoader", 3)) {
            Log.d("SoLoader", "adding application source: " + sApplicationSoSource.toString());
        }
        arrayList.add(0, sApplicationSoSource);
    }

    private static void AddBackupSoSource(Context context, ArrayList arrayList, int i) {
        if ((sFlags & 8) != 0) {
            sBackupSoSources = null;
            File soStorePath = UnpackingSoSource.getSoStorePath(context, "lib-main");
            try {
                SysUtil.dumbDeleteRecursive(soStorePath);
            } catch (IOException e) {
                Log.w("SoLoader", "Failed to delete " + soStorePath.getCanonicalPath(), e);
            }
        } else {
            File file = new File(context.getApplicationInfo().sourceDir);
            ArrayList arrayList2 = new ArrayList();
            ApkSoSource apkSoSource = new ApkSoSource(context, file, "lib-main", i);
            arrayList2.add(apkSoSource);
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "adding backup source from : " + apkSoSource.toString());
            }
            addBackupSoSourceFromSplitApk(context, i, arrayList2);
            sBackupSoSources = (UnpackingSoSource[]) arrayList2.toArray(new UnpackingSoSource[arrayList2.size()]);
            arrayList.addAll(0, arrayList2);
        }
    }

    private static void addBackupSoSourceFromSplitApk(Context context, int i, ArrayList arrayList) {
        if (context.getApplicationInfo().splitSourceDirs != null) {
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "adding backup sources from split apks");
            }
            String[] strArr = context.getApplicationInfo().splitSourceDirs;
            int length = strArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                File file = new File(strArr[i2]);
                StringBuilder sb = new StringBuilder();
                sb.append("lib-");
                int i4 = i3 + 1;
                sb.append(i3);
                ApkSoSource apkSoSource = new ApkSoSource(context, file, sb.toString(), i);
                if (Log.isLoggable("SoLoader", 3)) {
                    Log.d("SoLoader", "adding backup source: " + apkSoSource.toString());
                }
                arrayList.add(apkSoSource);
                i2++;
                i3 = i4;
            }
        }
    }

    private static void AddSystemLibSoSource(ArrayList arrayList, String[] strArr) {
        String str = SysUtil.is64Bit() ? "/system/lib64:/vendor/lib64" : "/system/lib:/vendor/lib";
        String str2 = System.getenv("LD_LIBRARY_PATH");
        if (str2 != null && !str2.equals("")) {
            str = str + ":" + str2;
        }
        for (String str3 : new HashSet(Arrays.asList(str.split(":")))) {
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "adding system library source: " + str3);
            }
            arrayList.add(new DirectorySoSource(new File(str3), 2, strArr));
        }
    }

    private static int makePrepareFlags() {
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.writeLock().lock();
        try {
            int i = sFlags;
            int i2 = (i & 2) != 0 ? 1 : 0;
            if ((i & 256) != 0) {
                i2 |= 4;
            }
            reentrantReadWriteLock.writeLock().unlock();
            return i2;
        } catch (Throwable th) {
            sSoSourcesLock.writeLock().unlock();
            throw th;
        }
    }

    private static synchronized void initSoLoader(SoFileLoader soFileLoader) {
        synchronized (SoLoader.class) {
            if (soFileLoader == null) {
                if (sSoFileLoader != null) {
                    return;
                }
            }
            if (soFileLoader != null) {
                sSoFileLoader = soFileLoader;
                return;
            }
            final Runtime runtime = Runtime.getRuntime();
            final Method nativeLoadRuntimeMethod = getNativeLoadRuntimeMethod();
            final boolean z = nativeLoadRuntimeMethod != null;
            final String classLoaderLdLoadLibrary = z ? SysUtil.Api14Utils.getClassLoaderLdLoadLibrary() : null;
            final String makeNonZipPath = makeNonZipPath(classLoaderLdLoadLibrary);
            sSoFileLoader = new SoFileLoader() {
                public void loadBytes(String str, ElfByteChannel elfByteChannel, int i) {
                    throw new UnsupportedOperationException();
                }

                /* JADX WARNING: type inference failed for: r1v0 */
                /* JADX WARNING: type inference failed for: r1v10 */
                /* JADX WARNING: type inference failed for: r1v12 */
                /* JADX WARNING: Code restructure failed: missing block: B:18:0x0035, code lost:
                    if (r1 == null) goto L_?;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:19:0x0037, code lost:
                    android.util.Log.e("SoLoader", "Error when loading lib: " + r1 + " lib hash: " + getLibHash(r9) + " search path is " + r10);
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
                    return;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
                    return;
                 */
                /* JADX WARNING: Removed duplicated region for block: B:39:0x009e  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void load(java.lang.String r9, int r10) {
                    /*
                        r8 = this;
                        boolean r0 = r2
                        if (r0 == 0) goto L_0x00c9
                        r0 = 4
                        r10 = r10 & r0
                        r1 = 1
                        r2 = 0
                        if (r10 != r0) goto L_0x000c
                        r10 = r1
                        goto L_0x000d
                    L_0x000c:
                        r10 = r2
                    L_0x000d:
                        if (r10 == 0) goto L_0x0012
                        java.lang.String r10 = r3
                        goto L_0x0014
                    L_0x0012:
                        java.lang.String r10 = r4
                    L_0x0014:
                        r0 = 0
                        java.lang.Runtime r3 = r5     // Catch:{ IllegalAccessException -> 0x0080, IllegalArgumentException -> 0x007e, InvocationTargetException -> 0x007c, all -> 0x0077 }
                        monitor-enter(r3)     // Catch:{ IllegalAccessException -> 0x0080, IllegalArgumentException -> 0x007e, InvocationTargetException -> 0x007c, all -> 0x0077 }
                        java.lang.reflect.Method r4 = r6     // Catch:{ all -> 0x0069 }
                        java.lang.Runtime r5 = r5     // Catch:{ all -> 0x0069 }
                        r6 = 3
                        java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch:{ all -> 0x0069 }
                        r6[r2] = r9     // Catch:{ all -> 0x0069 }
                        java.lang.Class<com.facebook.soloader.SoLoader> r2 = com.facebook.soloader.SoLoader.class
                        java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch:{ all -> 0x0069 }
                        r6[r1] = r2     // Catch:{ all -> 0x0069 }
                        r1 = 2
                        r6[r1] = r10     // Catch:{ all -> 0x0069 }
                        java.lang.Object r1 = r4.invoke(r5, r6)     // Catch:{ all -> 0x0069 }
                        java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0069 }
                        if (r1 != 0) goto L_0x0063
                        monitor-exit(r3)     // Catch:{ all -> 0x0075 }
                        if (r1 == 0) goto L_0x00cc
                        java.lang.String r0 = "SoLoader"
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder
                        r2.<init>()
                        java.lang.String r3 = "Error when loading lib: "
                        r2.append(r3)
                        r2.append(r1)
                        java.lang.String r1 = " lib hash: "
                        r2.append(r1)
                        java.lang.String r9 = r8.getLibHash(r9)
                        r2.append(r9)
                        java.lang.String r9 = " search path is "
                        r2.append(r9)
                        r2.append(r10)
                        java.lang.String r9 = r2.toString()
                        android.util.Log.e(r0, r9)
                        goto L_0x00cc
                    L_0x0063:
                        java.lang.UnsatisfiedLinkError r0 = new java.lang.UnsatisfiedLinkError     // Catch:{ all -> 0x0075 }
                        r0.<init>(r1)     // Catch:{ all -> 0x0075 }
                        throw r0     // Catch:{ all -> 0x0075 }
                    L_0x0069:
                        r1 = move-exception
                        r7 = r1
                        r1 = r0
                        r0 = r7
                    L_0x006d:
                        monitor-exit(r3)     // Catch:{ all -> 0x0075 }
                        throw r0     // Catch:{ IllegalAccessException -> 0x0073, IllegalArgumentException -> 0x0071, InvocationTargetException -> 0x006f }
                    L_0x006f:
                        r0 = move-exception
                        goto L_0x0084
                    L_0x0071:
                        r0 = move-exception
                        goto L_0x0084
                    L_0x0073:
                        r0 = move-exception
                        goto L_0x0084
                    L_0x0075:
                        r0 = move-exception
                        goto L_0x006d
                    L_0x0077:
                        r1 = move-exception
                        r7 = r1
                        r1 = r0
                        r0 = r7
                        goto L_0x009c
                    L_0x007c:
                        r1 = move-exception
                        goto L_0x0081
                    L_0x007e:
                        r1 = move-exception
                        goto L_0x0081
                    L_0x0080:
                        r1 = move-exception
                    L_0x0081:
                        r7 = r1
                        r1 = r0
                        r0 = r7
                    L_0x0084:
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x009b }
                        r2.<init>()     // Catch:{ all -> 0x009b }
                        java.lang.String r3 = "Error: Cannot load "
                        r2.append(r3)     // Catch:{ all -> 0x009b }
                        r2.append(r9)     // Catch:{ all -> 0x009b }
                        java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x009b }
                        java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ all -> 0x009b }
                        r2.<init>(r1, r0)     // Catch:{ all -> 0x009b }
                        throw r2     // Catch:{ all -> 0x009b }
                    L_0x009b:
                        r0 = move-exception
                    L_0x009c:
                        if (r1 == 0) goto L_0x00c8
                        java.lang.String r2 = "SoLoader"
                        java.lang.StringBuilder r3 = new java.lang.StringBuilder
                        r3.<init>()
                        java.lang.String r4 = "Error when loading lib: "
                        r3.append(r4)
                        r3.append(r1)
                        java.lang.String r1 = " lib hash: "
                        r3.append(r1)
                        java.lang.String r9 = r8.getLibHash(r9)
                        r3.append(r9)
                        java.lang.String r9 = " search path is "
                        r3.append(r9)
                        r3.append(r10)
                        java.lang.String r9 = r3.toString()
                        android.util.Log.e(r2, r9)
                    L_0x00c8:
                        throw r0
                    L_0x00c9:
                        java.lang.System.load(r9)
                    L_0x00cc:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.AnonymousClass1.load(java.lang.String, int):void");
                }

                private String getLibHash(String str) {
                    FileInputStream fileInputStream;
                    try {
                        File file = new File(str);
                        MessageDigest instance = MessageDigest.getInstance("MD5");
                        fileInputStream = new FileInputStream(file);
                        byte[] bArr = new byte[PKIFailureInfo.certConfirmed];
                        while (true) {
                            int read = fileInputStream.read(bArr);
                            if (read > 0) {
                                instance.update(bArr, 0, read);
                            } else {
                                String format = String.format("%32x", new Object[]{new BigInteger(1, instance.digest())});
                                fileInputStream.close();
                                return format;
                            }
                        }
                    } catch (IOException | SecurityException | NoSuchAlgorithmException e) {
                        return e.toString();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            };
        }
    }

    private static Method getNativeLoadRuntimeMethod() {
        Class<String> cls = String.class;
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", new Class[]{cls, ClassLoader.class, cls});
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException | SecurityException e) {
            Log.w("SoLoader", "Cannot get nativeLoad method", e);
            return null;
        }
    }

    private static int getAppType(Context context, int i) {
        int i2 = sAppType;
        if (i2 != 0) {
            return i2;
        }
        int i3 = 1;
        if ((i & 32) == 0 && context != null) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i4 = applicationInfo.flags;
            if ((i4 & 1) != 0) {
                i3 = (i4 & 128) != 0 ? 3 : 2;
            }
            if (Log.isLoggable("SoLoader", 3)) {
                Log.d("SoLoader", "ApplicationInfo.flags is: " + applicationInfo.flags + " appType is: " + i3);
            }
        }
        return i3;
    }

    public static final class WrongAbiError extends UnsatisfiedLinkError {
        WrongAbiError(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.getSupportedAbis()) + " error: " + str);
            initCause(th);
        }
    }

    public static boolean loadLibrary(String str) {
        return isEnabled ? loadLibrary(str, 0) : NativeLoader.loadLibrary(str);
    }

    public static boolean loadLibrary(String str, int i) {
        Boolean loadLibraryOnNonAndroid = loadLibraryOnNonAndroid(str);
        if (loadLibraryOnNonAndroid != null) {
            return loadLibraryOnNonAndroid.booleanValue();
        }
        if (!isEnabled) {
            return NativeLoader.loadLibrary(str);
        }
        if (sAppType != 2) {
        }
        String mapLibName = MergedSoMapping.mapLibName(str);
        return loadLibraryBySoName(System.mapLibraryName(mapLibName != null ? mapLibName : str), str, mapLibName, i, (StrictMode.ThreadPolicy) null);
    }

    private static Boolean loadLibraryOnNonAndroid(String str) {
        Boolean valueOf;
        if (sSoSources != null) {
            return null;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (sSoSources == null) {
                if ("http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    assertInitialized();
                } else {
                    synchronized (SoLoader.class) {
                        boolean z = !sLoadedLibraries.contains(str);
                        if (z) {
                            System.loadLibrary(str);
                        }
                        valueOf = Boolean.valueOf(z);
                    }
                    reentrantReadWriteLock.readLock().unlock();
                    return valueOf;
                }
            }
            reentrantReadWriteLock.readLock().unlock();
            return null;
        } catch (Throwable th) {
            sSoSourcesLock.readLock().unlock();
            throw th;
        }
    }

    static void loadLibraryBySoName(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        loadLibraryBySoNameImpl(str, (String) null, (String) null, i, threadPolicy);
    }

    private static boolean loadLibraryBySoName(String str, String str2, String str3, int i, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        boolean z2 = false;
        do {
            try {
                z2 = loadLibraryBySoNameImpl(str, str2, str3, i, threadPolicy);
                z = false;
                continue;
            } catch (UnsatisfiedLinkError e) {
                int i2 = sSoSourcesVersion.get();
                sSoSourcesLock.writeLock().lock();
                try {
                    if (sApplicationSoSource == null || !sApplicationSoSource.checkAndMaybeUpdate()) {
                        z = false;
                    } else {
                        Log.w("SoLoader", "sApplicationSoSource updated during load: " + str + ", attempting load again.");
                        sSoSourcesVersion.getAndIncrement();
                        z = true;
                    }
                    sSoSourcesLock.writeLock().unlock();
                    if (sSoSourcesVersion.get() == i2) {
                        throw e;
                    }
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                } catch (Throwable th) {
                    sSoSourcesLock.writeLock().unlock();
                    throw th;
                }
            }
        } while (z);
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:102:0x014e, code lost:
        throw new java.lang.RuntimeException("Failed to call JNI_OnLoad from '" + r11 + "', which has been merged into '" + r10 + "'.  See comment for details.", r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0151, code lost:
        if (SYSTRACE_LIBRARY_LOADING != false) goto L_0x0153;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0153, code lost:
        com.facebook.soloader.Api18TraceUtils.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0156, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0157, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0158, code lost:
        r0.readLock().unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0161, code lost:
        return !r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:?, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0164, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0165, code lost:
        sSoSourcesLock.readLock().unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x016e, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003a, code lost:
        r0 = sSoSourcesLock;
        r0.readLock().lock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        monitor-enter(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if (r3 != false) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0047, code lost:
        r7 = com.facebook.soloader.SoLoader.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        monitor-enter(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x004e, code lost:
        if (r2.contains(r10) == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0050, code lost:
        if (r12 != null) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0052, code lost:
        monitor-exit(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        monitor-exit(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0054, code lost:
        r0.readLock().unlock();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x005b, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x005c, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        monitor-exit(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x005e, code lost:
        if (r3 != false) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0066, code lost:
        if (android.util.Log.isLoggable("SoLoader", 3) == false) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0068, code lost:
        android.util.Log.d("SoLoader", "About to load: " + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x007e, code lost:
        doLoadLibraryBySoName(r10, r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0087, code lost:
        if (android.util.Log.isLoggable("SoLoader", 3) == false) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0089, code lost:
        android.util.Log.d("SoLoader", "Loaded: " + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x009f, code lost:
        r14 = com.facebook.soloader.SoLoader.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00a1, code lost:
        monitor-enter(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        r2.add(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00a5, code lost:
        monitor-exit(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00aa, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00ab, code lost:
        r11 = r10.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00af, code lost:
        if (r11 == null) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ca, code lost:
        throw new com.facebook.soloader.SoLoader.WrongAbiError(r10, r11.substring(r11.lastIndexOf("unexpected e_machine:")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00cb, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00cf, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00d4, code lost:
        if ((r13 & 16) != 0) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00da, code lost:
        if (android.text.TextUtils.isEmpty(r11) != false) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00e2, code lost:
        if (sLoadedAndMergedLibraries.contains(r11) == false) goto L_0x00e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x00e4, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x00e5, code lost:
        if (r12 == null) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x00e7, code lost:
        if (r1 != false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x00e9, code lost:
        r12 = SYSTRACE_LIBRARY_LOADING;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x00eb, code lost:
        if (r12 == false) goto L_0x00f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x00ed, code lost:
        com.facebook.soloader.Api18TraceUtils.beginTraceSection("MergedSoMapping.invokeJniOnload[", r11, "]");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x00fa, code lost:
        if (android.util.Log.isLoggable("SoLoader", 3) == false) goto L_0x011a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x00fc, code lost:
        android.util.Log.d("SoLoader", "About to merge: " + r11 + " / " + r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x011a, code lost:
        com.facebook.soloader.MergedSoMapping.invokeJniOnload(r11);
        sLoadedAndMergedLibraries.add(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0122, code lost:
        if (r12 == false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        com.facebook.soloader.Api18TraceUtils.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0128, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x012a, code lost:
        r12 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean loadLibraryBySoNameImpl(java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, android.os.StrictMode.ThreadPolicy r14) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r1 = 0
            if (r0 != 0) goto L_0x0010
            java.util.Set r0 = sLoadedAndMergedLibraries
            boolean r0 = r0.contains(r11)
            if (r0 == 0) goto L_0x0010
            return r1
        L_0x0010:
            java.lang.Class<com.facebook.soloader.SoLoader> r0 = com.facebook.soloader.SoLoader.class
            monitor-enter(r0)
            java.util.HashSet r2 = sLoadedLibraries     // Catch:{ all -> 0x016f }
            boolean r3 = r2.contains(r10)     // Catch:{ all -> 0x016f }
            r4 = 1
            if (r3 == 0) goto L_0x0022
            if (r12 != 0) goto L_0x0020
            monitor-exit(r0)     // Catch:{ all -> 0x016f }
            return r1
        L_0x0020:
            r3 = r4
            goto L_0x0023
        L_0x0022:
            r3 = r1
        L_0x0023:
            java.util.Map r5 = sLoadingLibraries     // Catch:{ all -> 0x016f }
            boolean r6 = r5.containsKey(r10)     // Catch:{ all -> 0x016f }
            if (r6 == 0) goto L_0x0030
            java.lang.Object r5 = r5.get(r10)     // Catch:{ all -> 0x016f }
            goto L_0x0039
        L_0x0030:
            java.lang.Object r6 = new java.lang.Object     // Catch:{ all -> 0x016f }
            r6.<init>()     // Catch:{ all -> 0x016f }
            r5.put(r10, r6)     // Catch:{ all -> 0x016f }
            r5 = r6
        L_0x0039:
            monitor-exit(r0)     // Catch:{ all -> 0x016f }
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = sSoSourcesLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r6 = r0.readLock()
            r6.lock()
            monitor-enter(r5)     // Catch:{ all -> 0x0164 }
            r6 = 3
            if (r3 != 0) goto L_0x00d2
            java.lang.Class<com.facebook.soloader.SoLoader> r7 = com.facebook.soloader.SoLoader.class
            monitor-enter(r7)     // Catch:{ all -> 0x00cf }
            boolean r8 = r2.contains(r10)     // Catch:{ all -> 0x00cc }
            if (r8 == 0) goto L_0x005d
            if (r12 != 0) goto L_0x005c
            monitor-exit(r7)     // Catch:{ all -> 0x00cc }
            monitor-exit(r5)     // Catch:{ all -> 0x00cf }
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r10 = r0.readLock()
            r10.unlock()
            return r1
        L_0x005c:
            r3 = r4
        L_0x005d:
            monitor-exit(r7)     // Catch:{ all -> 0x00cc }
            if (r3 != 0) goto L_0x00d2
            java.lang.String r7 = "SoLoader"
            boolean r7 = android.util.Log.isLoggable(r7, r6)     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            if (r7 == 0) goto L_0x007e
            java.lang.String r7 = "SoLoader"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            r8.<init>()     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            java.lang.String r9 = "About to load: "
            r8.append(r9)     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            r8.append(r10)     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            java.lang.String r8 = r8.toString()     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            android.util.Log.d(r7, r8)     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
        L_0x007e:
            doLoadLibraryBySoName(r10, r13, r14)     // Catch:{ UnsatisfiedLinkError -> 0x00aa }
            java.lang.String r14 = "SoLoader"
            boolean r14 = android.util.Log.isLoggable(r14, r6)     // Catch:{ all -> 0x00cf }
            if (r14 == 0) goto L_0x009f
            java.lang.String r14 = "SoLoader"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00cf }
            r7.<init>()     // Catch:{ all -> 0x00cf }
            java.lang.String r8 = "Loaded: "
            r7.append(r8)     // Catch:{ all -> 0x00cf }
            r7.append(r10)     // Catch:{ all -> 0x00cf }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x00cf }
            android.util.Log.d(r14, r7)     // Catch:{ all -> 0x00cf }
        L_0x009f:
            java.lang.Class<com.facebook.soloader.SoLoader> r14 = com.facebook.soloader.SoLoader.class
            monitor-enter(r14)     // Catch:{ all -> 0x00cf }
            r2.add(r10)     // Catch:{ all -> 0x00a7 }
            monitor-exit(r14)     // Catch:{ all -> 0x00a7 }
            goto L_0x00d2
        L_0x00a7:
            r10 = move-exception
            monitor-exit(r14)     // Catch:{ all -> 0x00a7 }
            throw r10     // Catch:{ all -> 0x00cf }
        L_0x00aa:
            r10 = move-exception
            java.lang.String r11 = r10.getMessage()     // Catch:{ all -> 0x00cf }
            if (r11 == 0) goto L_0x00cb
            java.lang.String r12 = "unexpected e_machine:"
            boolean r12 = r11.contains(r12)     // Catch:{ all -> 0x00cf }
            if (r12 == 0) goto L_0x00cb
            java.lang.String r12 = "unexpected e_machine:"
            int r12 = r11.lastIndexOf(r12)     // Catch:{ all -> 0x00cf }
            java.lang.String r11 = r11.substring(r12)     // Catch:{ all -> 0x00cf }
            com.facebook.soloader.SoLoader$WrongAbiError r12 = new com.facebook.soloader.SoLoader$WrongAbiError     // Catch:{ all -> 0x00cf }
            r12.<init>(r10, r11)     // Catch:{ all -> 0x00cf }
            throw r12     // Catch:{ all -> 0x00cf }
        L_0x00cb:
            throw r10     // Catch:{ all -> 0x00cf }
        L_0x00cc:
            r10 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x00cc }
            throw r10     // Catch:{ all -> 0x00cf }
        L_0x00cf:
            r10 = move-exception
            goto L_0x0162
        L_0x00d2:
            r13 = r13 & 16
            if (r13 != 0) goto L_0x0157
            boolean r13 = android.text.TextUtils.isEmpty(r11)     // Catch:{ all -> 0x00cf }
            if (r13 != 0) goto L_0x00e5
            java.util.Set r13 = sLoadedAndMergedLibraries     // Catch:{ all -> 0x00cf }
            boolean r13 = r13.contains(r11)     // Catch:{ all -> 0x00cf }
            if (r13 == 0) goto L_0x00e5
            r1 = r4
        L_0x00e5:
            if (r12 == 0) goto L_0x0157
            if (r1 != 0) goto L_0x0157
            boolean r12 = SYSTRACE_LIBRARY_LOADING     // Catch:{ all -> 0x00cf }
            if (r12 == 0) goto L_0x00f4
            java.lang.String r13 = "MergedSoMapping.invokeJniOnload["
            java.lang.String r14 = "]"
            com.facebook.soloader.Api18TraceUtils.beginTraceSection(r13, r11, r14)     // Catch:{ all -> 0x00cf }
        L_0x00f4:
            java.lang.String r13 = "SoLoader"
            boolean r13 = android.util.Log.isLoggable(r13, r6)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            if (r13 == 0) goto L_0x011a
            java.lang.String r13 = "SoLoader"
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            r14.<init>()     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            java.lang.String r1 = "About to merge: "
            r14.append(r1)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            r14.append(r11)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            java.lang.String r1 = " / "
            r14.append(r1)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            r14.append(r10)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            java.lang.String r14 = r14.toString()     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            android.util.Log.d(r13, r14)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
        L_0x011a:
            com.facebook.soloader.MergedSoMapping.invokeJniOnload(r11)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            java.util.Set r13 = sLoadedAndMergedLibraries     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            r13.add(r11)     // Catch:{ UnsatisfiedLinkError -> 0x012a }
            if (r12 == 0) goto L_0x0157
            com.facebook.soloader.Api18TraceUtils.endSection()     // Catch:{ all -> 0x00cf }
            goto L_0x0157
        L_0x0128:
            r10 = move-exception
            goto L_0x014f
        L_0x012a:
            r12 = move-exception
            java.lang.RuntimeException r13 = new java.lang.RuntimeException     // Catch:{ all -> 0x0128 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0128 }
            r14.<init>()     // Catch:{ all -> 0x0128 }
            java.lang.String r0 = "Failed to call JNI_OnLoad from '"
            r14.append(r0)     // Catch:{ all -> 0x0128 }
            r14.append(r11)     // Catch:{ all -> 0x0128 }
            java.lang.String r11 = "', which has been merged into '"
            r14.append(r11)     // Catch:{ all -> 0x0128 }
            r14.append(r10)     // Catch:{ all -> 0x0128 }
            java.lang.String r10 = "'.  See comment for details."
            r14.append(r10)     // Catch:{ all -> 0x0128 }
            java.lang.String r10 = r14.toString()     // Catch:{ all -> 0x0128 }
            r13.<init>(r10, r12)     // Catch:{ all -> 0x0128 }
            throw r13     // Catch:{ all -> 0x0128 }
        L_0x014f:
            boolean r11 = SYSTRACE_LIBRARY_LOADING     // Catch:{ all -> 0x00cf }
            if (r11 == 0) goto L_0x0156
            com.facebook.soloader.Api18TraceUtils.endSection()     // Catch:{ all -> 0x00cf }
        L_0x0156:
            throw r10     // Catch:{ all -> 0x00cf }
        L_0x0157:
            monitor-exit(r5)     // Catch:{ all -> 0x00cf }
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r10 = r0.readLock()
            r10.unlock()
            r10 = r3 ^ 1
            return r10
        L_0x0162:
            monitor-exit(r5)     // Catch:{ all -> 0x00cf }
            throw r10     // Catch:{ all -> 0x0164 }
        L_0x0164:
            r10 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r11 = sSoSourcesLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r11 = r11.readLock()
            r11.unlock()
            throw r10
        L_0x016f:
            r10 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x016f }
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.loadLibraryBySoNameImpl(java.lang.String, java.lang.String, java.lang.String, int, android.os.StrictMode$ThreadPolicy):boolean");
    }

    public static File unpackLibraryAndDependencies(String str) {
        assertInitialized();
        try {
            return unpackLibraryBySoName(System.mapLibraryName(str));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:62:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0139  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void doLoadLibraryBySoName(java.lang.String r12, int r13, android.os.StrictMode.ThreadPolicy r14) {
        /*
            java.lang.String r0 = " result: "
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = sSoSourcesLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.readLock()
            r2.lock()
            com.facebook.soloader.SoSource[] r2 = sSoSources     // Catch:{ all -> 0x018c }
            java.lang.String r3 = "couldn't find DSO to load: "
            java.lang.String r4 = "SoLoader"
            if (r2 == 0) goto L_0x015e
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r1.readLock()
            r2.unlock()
            r2 = 1
            r5 = 0
            if (r14 != 0) goto L_0x0024
            android.os.StrictMode$ThreadPolicy r14 = android.os.StrictMode.allowThreadDiskReads()
            r6 = r2
            goto L_0x0025
        L_0x0024:
            r6 = r5
        L_0x0025:
            boolean r7 = SYSTRACE_LIBRARY_LOADING
            if (r7 == 0) goto L_0x0030
            java.lang.String r7 = "SoLoader.loadLibrary["
            java.lang.String r8 = "]"
            com.facebook.soloader.Api18TraceUtils.beginTraceSection(r7, r12, r8)
        L_0x0030:
            r7 = 3
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()     // Catch:{ all -> 0x0115 }
            r1.lock()     // Catch:{ all -> 0x0115 }
            r1 = r5
            r8 = r1
        L_0x003a:
            if (r1 != 0) goto L_0x008e
            com.facebook.soloader.SoSource[] r9 = sSoSources     // Catch:{ all -> 0x0082 }
            int r9 = r9.length     // Catch:{ all -> 0x0082 }
            if (r8 >= r9) goto L_0x008e
            com.facebook.soloader.SoSource[] r9 = sSoSources     // Catch:{ all -> 0x0082 }
            r9 = r9[r8]     // Catch:{ all -> 0x0082 }
            int r1 = r9.loadLibrary(r12, r13, r14)     // Catch:{ all -> 0x0082 }
            if (r1 != r7) goto L_0x007f
            com.facebook.soloader.UnpackingSoSource[] r9 = sBackupSoSources     // Catch:{ all -> 0x0082 }
            if (r9 == 0) goto L_0x007f
            boolean r8 = android.util.Log.isLoggable(r4, r7)     // Catch:{ all -> 0x0082 }
            if (r8 == 0) goto L_0x0069
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r8.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r9 = "Trying backup SoSource for "
            r8.append(r9)     // Catch:{ all -> 0x0082 }
            r8.append(r12)     // Catch:{ all -> 0x0082 }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x0082 }
            android.util.Log.d(r4, r8)     // Catch:{ all -> 0x0082 }
        L_0x0069:
            com.facebook.soloader.UnpackingSoSource[] r8 = sBackupSoSources     // Catch:{ all -> 0x0082 }
            int r9 = r8.length     // Catch:{ all -> 0x0082 }
            r10 = r5
        L_0x006d:
            if (r10 >= r9) goto L_0x008e
            r11 = r8[r10]     // Catch:{ all -> 0x0082 }
            r11.prepare((java.lang.String) r12)     // Catch:{ all -> 0x0082 }
            int r11 = r11.loadLibrary(r12, r13, r14)     // Catch:{ all -> 0x0082 }
            if (r11 != r2) goto L_0x007c
            r1 = r11
            goto L_0x008e
        L_0x007c:
            int r10 = r10 + 1
            goto L_0x006d
        L_0x007f:
            int r8 = r8 + 1
            goto L_0x003a
        L_0x0082:
            r13 = move-exception
            r5 = r1
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = sSoSourcesLock     // Catch:{ all -> 0x0115 }
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()     // Catch:{ all -> 0x0115 }
            r1.unlock()     // Catch:{ all -> 0x0115 }
            throw r13     // Catch:{ all -> 0x0115 }
        L_0x008e:
            java.util.concurrent.locks.ReentrantReadWriteLock r13 = sSoSourcesLock     // Catch:{ all -> 0x0112 }
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r2 = r13.readLock()     // Catch:{ all -> 0x0112 }
            r2.unlock()     // Catch:{ all -> 0x0112 }
            boolean r2 = SYSTRACE_LIBRARY_LOADING
            if (r2 == 0) goto L_0x009e
            com.facebook.soloader.Api18TraceUtils.endSection()
        L_0x009e:
            if (r6 == 0) goto L_0x00a3
            android.os.StrictMode.setThreadPolicy(r14)
        L_0x00a3:
            if (r1 == 0) goto L_0x00a7
            if (r1 != r7) goto L_0x0127
        L_0x00a7:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r3)
            r14.append(r12)
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r12 = r13.readLock()
            r12.lock()
        L_0x00b9:
            com.facebook.soloader.SoSource[] r12 = sSoSources
            int r12 = r12.length
            if (r5 >= r12) goto L_0x00d9
            java.lang.String r12 = "\n\tSoSource "
            r14.append(r12)
            r14.append(r5)
            java.lang.String r12 = ": "
            r14.append(r12)
            com.facebook.soloader.SoSource[] r12 = sSoSources
            r12 = r12[r5]
            java.lang.String r12 = r12.toString()
            r14.append(r12)
            int r5 = r5 + 1
            goto L_0x00b9
        L_0x00d9:
            com.facebook.soloader.ApplicationSoSource r12 = sApplicationSoSource
            if (r12 == 0) goto L_0x00f6
            android.content.Context r12 = r12.getUpdatedContext()
            java.io.File r12 = com.facebook.soloader.ApplicationSoSource.getNativeLibDirFromContext(r12)
            java.lang.String r13 = "\n\tNative lib dir: "
            r14.append(r13)
            java.lang.String r12 = r12.getAbsolutePath()
            r14.append(r12)
            java.lang.String r12 = "\n"
            r14.append(r12)
        L_0x00f6:
            java.util.concurrent.locks.ReentrantReadWriteLock r12 = sSoSourcesLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r12 = r12.readLock()
            r12.unlock()
            r14.append(r0)
            r14.append(r1)
            java.lang.String r12 = r14.toString()
            android.util.Log.e(r4, r12)
            java.lang.UnsatisfiedLinkError r13 = new java.lang.UnsatisfiedLinkError
            r13.<init>(r12)
            throw r13
        L_0x0112:
            r13 = move-exception
            r5 = r1
            goto L_0x0116
        L_0x0115:
            r13 = move-exception
        L_0x0116:
            boolean r1 = SYSTRACE_LIBRARY_LOADING
            if (r1 == 0) goto L_0x011d
            com.facebook.soloader.Api18TraceUtils.endSection()
        L_0x011d:
            if (r6 == 0) goto L_0x0122
            android.os.StrictMode.setThreadPolicy(r14)
        L_0x0122:
            if (r5 == 0) goto L_0x0128
            if (r5 != r7) goto L_0x0127
            goto L_0x0128
        L_0x0127:
            return
        L_0x0128:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r3)
            r14.append(r12)
            java.lang.String r12 = r13.getMessage()
            if (r12 != 0) goto L_0x013d
            java.lang.String r12 = r13.toString()
        L_0x013d:
            java.lang.String r1 = " caused by: "
            r14.append(r1)
            r14.append(r12)
            r13.printStackTrace()
            r14.append(r0)
            r14.append(r5)
            java.lang.String r12 = r14.toString()
            android.util.Log.e(r4, r12)
            java.lang.UnsatisfiedLinkError r14 = new java.lang.UnsatisfiedLinkError
            r14.<init>(r12)
            r14.initCause(r13)
            throw r14
        L_0x015e:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x018c }
            r13.<init>()     // Catch:{ all -> 0x018c }
            java.lang.String r14 = "Could not load: "
            r13.append(r14)     // Catch:{ all -> 0x018c }
            r13.append(r12)     // Catch:{ all -> 0x018c }
            java.lang.String r14 = " because no SO source exists"
            r13.append(r14)     // Catch:{ all -> 0x018c }
            java.lang.String r13 = r13.toString()     // Catch:{ all -> 0x018c }
            android.util.Log.e(r4, r13)     // Catch:{ all -> 0x018c }
            java.lang.UnsatisfiedLinkError r13 = new java.lang.UnsatisfiedLinkError     // Catch:{ all -> 0x018c }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x018c }
            r14.<init>()     // Catch:{ all -> 0x018c }
            r14.append(r3)     // Catch:{ all -> 0x018c }
            r14.append(r12)     // Catch:{ all -> 0x018c }
            java.lang.String r12 = r14.toString()     // Catch:{ all -> 0x018c }
            r13.<init>(r12)     // Catch:{ all -> 0x018c }
            throw r13     // Catch:{ all -> 0x018c }
        L_0x018c:
            r12 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r13 = sSoSourcesLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r13 = r13.readLock()
            r13.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.doLoadLibraryBySoName(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    public static String makeNonZipPath(String str) {
        if (str == null) {
            return null;
        }
        String[] split = str.split(":");
        ArrayList arrayList = new ArrayList(split.length);
        for (String str2 : split) {
            if (!str2.contains("!")) {
                arrayList.add(str2);
            }
        }
        return TextUtils.join(":", arrayList);
    }

    static File unpackLibraryBySoName(String str) {
        sSoSourcesLock.readLock().lock();
        try {
            for (SoSource unpackLibrary : sSoSources) {
                File unpackLibrary2 = unpackLibrary.unpackLibrary(str);
                if (unpackLibrary2 != null) {
                    return unpackLibrary2;
                }
            }
            sSoSourcesLock.readLock().unlock();
            throw new FileNotFoundException(str);
        } finally {
            sSoSourcesLock.readLock().unlock();
        }
    }

    private static void assertInitialized() {
        if (!isInitialized()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    public static boolean isInitialized() {
        boolean z = true;
        if (sSoSources != null) {
            return true;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = sSoSourcesLock;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (sSoSources == null) {
                z = false;
            }
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            sSoSourcesLock.readLock().unlock();
            throw th;
        }
    }
}
