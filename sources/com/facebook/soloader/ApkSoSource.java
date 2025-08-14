package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import com.facebook.soloader.ExtractFromZipSoSource;
import com.facebook.soloader.UnpackingSoSource;
import java.io.File;

public class ApkSoSource extends ExtractFromZipSoSource {
    /* access modifiers changed from: private */
    public final int mFlags;

    public ApkSoSource(Context context, File file, String str, int i) {
        super(context, str, file, "^lib/([^/]+)/([^/]+\\.so)$");
        this.mFlags = i;
    }

    /* access modifiers changed from: protected */
    public UnpackingSoSource.Unpacker makeUnpacker(byte b) {
        return new ApkUnpacker(this);
    }

    protected class ApkUnpacker extends ExtractFromZipSoSource.ZipUnpacker {
        private final int mFlags;
        private final File mLibDir;

        ApkUnpacker(ExtractFromZipSoSource extractFromZipSoSource) {
            super(extractFromZipSoSource);
            this.mLibDir = new File(ApkSoSource.this.mContext.getApplicationInfo().nativeLibraryDir);
            this.mFlags = ApkSoSource.this.mFlags;
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0076  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x00be  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean shouldExtract(java.util.zip.ZipEntry r8, java.lang.String r9) {
            /*
                r7 = this;
                java.lang.String r0 = r8.getName()
                com.facebook.soloader.ApkSoSource r1 = com.facebook.soloader.ApkSoSource.this
                java.lang.String r1 = r1.mCorruptedLib
                boolean r1 = r9.equals(r1)
                r2 = 1
                if (r1 == 0) goto L_0x0020
                com.facebook.soloader.ApkSoSource r8 = com.facebook.soloader.ApkSoSource.this
                r0 = 0
                r8.mCorruptedLib = r0
                java.lang.String r8 = "allowing consideration of corrupted lib %s"
                java.lang.Object[] r9 = new java.lang.Object[]{r9}
                java.lang.String r8 = java.lang.String.format(r8, r9)
                goto L_0x00c0
            L_0x0020:
                int r1 = r7.mFlags
                r1 = r1 & r2
                if (r1 != 0) goto L_0x003d
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r9 = "allowing consideration of "
                r8.append(r9)
                r8.append(r0)
                java.lang.String r9 = ": self-extraction preferred"
                r8.append(r9)
                java.lang.String r8 = r8.toString()
                goto L_0x00c0
            L_0x003d:
                java.io.File r1 = new java.io.File
                java.io.File r3 = r7.mLibDir
                r1.<init>(r3, r9)
                r3 = 0
                java.lang.String r4 = r1.getCanonicalPath()     // Catch:{ IOException -> 0x0064 }
                java.io.File r5 = r7.mLibDir     // Catch:{ IOException -> 0x0064 }
                java.lang.String r5 = r5.getCanonicalPath()     // Catch:{ IOException -> 0x0064 }
                boolean r4 = r4.startsWith(r5)     // Catch:{ IOException -> 0x0064 }
                if (r4 != 0) goto L_0x0060
                java.lang.String r4 = "not allowing consideration of %s: %s not in lib dir"
                java.lang.Object[] r5 = new java.lang.Object[]{r0, r9}     // Catch:{ IOException -> 0x0064 }
                java.lang.String r4 = java.lang.String.format(r4, r5)     // Catch:{ IOException -> 0x0064 }
                goto L_0x0073
            L_0x0060:
                java.lang.String r4 = ""
                r5 = r2
                goto L_0x0074
            L_0x0064:
                r4 = move-exception
                java.lang.String r4 = r4.toString()
                java.lang.Object[] r4 = new java.lang.Object[]{r0, r9, r4}
                java.lang.String r5 = "not allowing consideration of %s: %s, IOException when constructing path: %s"
                java.lang.String r4 = java.lang.String.format(r5, r4)
            L_0x0073:
                r5 = r3
            L_0x0074:
                if (r5 == 0) goto L_0x00be
                boolean r4 = r1.isFile()
                if (r4 != 0) goto L_0x0087
                java.lang.String r8 = "allowing consideration of %s: %s not in system lib dir"
                java.lang.Object[] r9 = new java.lang.Object[]{r0, r9}
                java.lang.String r8 = java.lang.String.format(r8, r9)
                goto L_0x00c0
            L_0x0087:
                long r4 = r1.length()
                long r8 = r8.getSize()
                int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r6 == 0) goto L_0x00a6
                java.lang.Long r0 = java.lang.Long.valueOf(r4)
                java.lang.Long r8 = java.lang.Long.valueOf(r8)
                java.lang.Object[] r8 = new java.lang.Object[]{r1, r0, r8}
                java.lang.String r9 = "allowing consideration of %s: sysdir file length is %s, but the file is %s bytes long in the APK"
                java.lang.String r8 = java.lang.String.format(r9, r8)
                goto L_0x00c0
            L_0x00a6:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r9 = "not allowing consideration of "
                r8.append(r9)
                r8.append(r0)
                java.lang.String r9 = ": deferring to libdir"
                r8.append(r9)
                java.lang.String r8 = r8.toString()
                r2 = r3
                goto L_0x00c0
            L_0x00be:
                r2 = r3
                r8 = r4
            L_0x00c0:
                java.lang.String r9 = "ApkSoSource"
                android.util.Log.d(r9, r8)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.ApkSoSource.ApkUnpacker.shouldExtract(java.util.zip.ZipEntry, java.lang.String):boolean");
        }
    }

    /* access modifiers changed from: protected */
    public byte[] getDepsBlock() {
        File canonicalFile = this.mZipFileName.getCanonicalFile();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeByte((byte) 2);
            obtain.writeString(canonicalFile.getPath());
            obtain.writeLong(canonicalFile.lastModified());
            obtain.writeInt(SysUtil.getAppVersionCode(this.mContext));
            if ((this.mFlags & 1) == 0) {
                obtain.writeByte((byte) 0);
                return obtain.marshall();
            }
            String str = this.mContext.getApplicationInfo().nativeLibraryDir;
            if (str == null) {
                obtain.writeByte((byte) 1);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                return marshall;
            }
            File canonicalFile2 = new File(str).getCanonicalFile();
            if (!canonicalFile2.exists()) {
                obtain.writeByte((byte) 1);
                byte[] marshall2 = obtain.marshall();
                obtain.recycle();
                return marshall2;
            }
            obtain.writeByte((byte) 2);
            obtain.writeString(canonicalFile2.getPath());
            obtain.writeLong(canonicalFile2.lastModified());
            byte[] marshall3 = obtain.marshall();
            obtain.recycle();
            return marshall3;
        } finally {
            obtain.recycle();
        }
    }
}
