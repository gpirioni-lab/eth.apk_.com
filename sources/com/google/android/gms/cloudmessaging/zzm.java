package com.google.android.gms.cloudmessaging;

import android.os.Handler;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
public final /* synthetic */ class zzm implements Handler.Callback {
    public final /* synthetic */ zzp zza;

    public /* synthetic */ zzm(zzp zzp) {
        this.zza = zzp;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004f, code lost:
        r5 = r5.getData();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005b, code lost:
        if (r5.getBoolean("unsupported", false) == false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005d, code lost:
        r2.zzc(new com.google.android.gms.cloudmessaging.zzt(4, "Not supported by GmsCore", (java.lang.Throwable) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x006a, code lost:
        r2.zza(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean handleMessage(android.os.Message r5) {
        /*
            r4 = this;
            java.lang.String r0 = "MessengerIpcClient"
            int r1 = r5.arg1
            r2 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r2)
            if (r0 == 0) goto L_0x0021
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Received response to request: "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MessengerIpcClient"
            android.util.Log.d(r2, r0)
        L_0x0021:
            com.google.android.gms.cloudmessaging.zzp r0 = r4.zza
            monitor-enter(r0)
            android.util.SparseArray r2 = r0.zze     // Catch:{ all -> 0x006f }
            java.lang.Object r2 = r2.get(r1)     // Catch:{ all -> 0x006f }
            com.google.android.gms.cloudmessaging.zzs r2 = (com.google.android.gms.cloudmessaging.zzs) r2     // Catch:{ all -> 0x006f }
            if (r2 != 0) goto L_0x0046
            java.lang.String r5 = "MessengerIpcClient"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x006f }
            r2.<init>()     // Catch:{ all -> 0x006f }
            java.lang.String r3 = "Received response for unknown request: "
            r2.append(r3)     // Catch:{ all -> 0x006f }
            r2.append(r1)     // Catch:{ all -> 0x006f }
            java.lang.String r1 = r2.toString()     // Catch:{ all -> 0x006f }
            android.util.Log.w(r5, r1)     // Catch:{ all -> 0x006f }
            monitor-exit(r0)     // Catch:{ all -> 0x006f }
            goto L_0x006d
        L_0x0046:
            android.util.SparseArray r3 = r0.zze     // Catch:{ all -> 0x006f }
            r3.remove(r1)     // Catch:{ all -> 0x006f }
            r0.zzf()     // Catch:{ all -> 0x006f }
            monitor-exit(r0)     // Catch:{ all -> 0x006f }
            android.os.Bundle r5 = r5.getData()
            java.lang.String r0 = "unsupported"
            r1 = 0
            boolean r0 = r5.getBoolean(r0, r1)
            if (r0 == 0) goto L_0x006a
            java.lang.String r5 = "Not supported by GmsCore"
            com.google.android.gms.cloudmessaging.zzt r0 = new com.google.android.gms.cloudmessaging.zzt
            r1 = 4
            r3 = 0
            r0.<init>(r1, r5, r3)
            r2.zzc(r0)
            goto L_0x006d
        L_0x006a:
            r2.zza(r5)
        L_0x006d:
            r5 = 1
            return r5
        L_0x006f:
            r5 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x006f }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cloudmessaging.zzm.handleMessage(android.os.Message):boolean");
    }
}
