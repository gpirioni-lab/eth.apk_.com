package im.status.ethereum;

import android.os.Build;
import java.io.File;

/* compiled from: RootUtil.kt */
public final class RootUtil {
    public static final RootUtil INSTANCE = new RootUtil();

    private RootUtil() {
    }

    public final boolean isDeviceRooted() {
        return checkRootMethod1() || checkRootMethod2() || checkRootMethod3();
    }

    private final boolean checkRootMethod1() {
        String str = Build.TAGS;
        if (str != null) {
            return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "test-keys", false, 2, (Object) null);
        }
        return false;
    }

    private final boolean checkRootMethod2() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (int i = 0; i < 9; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002f, code lost:
        if (0 == 0) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean checkRootMethod3() {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch:{ all -> 0x002f }
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch:{ all -> 0x002f }
            java.lang.String r4 = "/system/xbin/which"
            r3[r0] = r4     // Catch:{ all -> 0x002f }
            java.lang.String r4 = "su"
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x002f }
            java.lang.Process r1 = r2.exec(r3)     // Catch:{ all -> 0x002f }
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch:{ all -> 0x002f }
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch:{ all -> 0x002f }
            java.io.InputStream r4 = r1.getInputStream()     // Catch:{ all -> 0x002f }
            r3.<init>(r4)     // Catch:{ all -> 0x002f }
            r2.<init>(r3)     // Catch:{ all -> 0x002f }
            java.lang.String r2 = r2.readLine()     // Catch:{ all -> 0x002f }
            if (r2 == 0) goto L_0x002b
            r0 = r5
        L_0x002b:
            r1.destroy()
            goto L_0x0032
        L_0x002f:
            if (r1 == 0) goto L_0x0032
            goto L_0x002b
        L_0x0032:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.RootUtil.checkRootMethod3():boolean");
    }
}
