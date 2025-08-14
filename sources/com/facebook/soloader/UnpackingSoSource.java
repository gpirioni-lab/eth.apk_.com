package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public abstract class UnpackingSoSource extends DirectorySoSource {
    private String[] mAbis;
    protected final Context mContext;
    protected String mCorruptedLib;
    protected FileLocker mInstanceLock;
    private final Map mLibsBeingLoaded = new HashMap();

    protected interface InputDso extends Closeable {
        int available();

        Dso getDso();

        String getFileName();

        void write(DataOutput dataOutput, byte[] bArr);
    }

    protected static abstract class InputDsoIterator implements Closeable {
        protected InputDsoIterator() {
        }

        public void close() {
        }

        public abstract boolean hasNext();

        public abstract InputDso next();
    }

    protected static abstract class Unpacker implements Closeable {
        protected Unpacker() {
        }

        public void close() {
        }

        public abstract DsoManifest getDsoManifest();

        public abstract InputDsoIterator openDsoIterator();
    }

    /* access modifiers changed from: protected */
    public String getSoNameFromFileName(String str) {
        return str;
    }

    /* access modifiers changed from: protected */
    public abstract Unpacker makeUnpacker(byte b);

    protected UnpackingSoSource(Context context, String str) {
        super(getSoStorePath(context, str), 1);
        this.mContext = context;
    }

    public static File getSoStorePath(Context context, String str) {
        return new File(context.getApplicationInfo().dataDir + "/" + str);
    }

    public void setSoSourceAbis(String[] strArr) {
        this.mAbis = strArr;
    }

    public static class Dso {
        public final String hash;
        public final String name;

        public Dso(String str, String str2) {
            this.name = str;
            this.hash = str2;
        }
    }

    public static final class DsoManifest {
        public final Dso[] dsos;

        public DsoManifest(Dso[] dsoArr) {
            this.dsos = dsoArr;
        }

        static final DsoManifest read(DataInput dataInput) {
            if (dataInput.readByte() == 1) {
                int readInt = dataInput.readInt();
                if (readInt >= 0) {
                    Dso[] dsoArr = new Dso[readInt];
                    for (int i = 0; i < readInt; i++) {
                        dsoArr[i] = new Dso(dataInput.readUTF(), dataInput.readUTF());
                    }
                    return new DsoManifest(dsoArr);
                }
                throw new RuntimeException("illegal number of shared libraries");
            }
            throw new RuntimeException("wrong dso manifest version");
        }

        public final void write(DataOutput dataOutput) {
            dataOutput.writeByte(1);
            dataOutput.writeInt(this.dsos.length);
            int i = 0;
            while (true) {
                Dso[] dsoArr = this.dsos;
                if (i < dsoArr.length) {
                    dataOutput.writeUTF(dsoArr[i].name);
                    dataOutput.writeUTF(this.dsos[i].hash);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public static class InputDsoStream implements InputDso {
        private final InputStream content;
        private final Dso dso;

        public InputDsoStream(Dso dso2, InputStream inputStream) {
            this.dso = dso2;
            this.content = inputStream;
        }

        public void write(DataOutput dataOutput, byte[] bArr) {
            SysUtil.copyBytes(dataOutput, this.content, Integer.MAX_VALUE, bArr);
        }

        public Dso getDso() {
            return this.dso;
        }

        public String getFileName() {
            return this.dso.name;
        }

        public int available() {
            return this.content.available();
        }

        public void close() {
            this.content.close();
        }
    }

    /* access modifiers changed from: private */
    public static void writeState(File file, byte b) {
        RandomAccessFile randomAccessFile;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(0);
            randomAccessFile.write(b);
            randomAccessFile.setLength(randomAccessFile.getFilePointer());
            randomAccessFile.getFD().sync();
            randomAccessFile.close();
            return;
        } catch (SyncFailedException e) {
            Log.w("fb-UnpackingSoSource", "state file sync failed", e);
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    private void deleteUnmentionedFiles(Dso[] dsoArr) {
        String[] list = this.soDirectory.list();
        if (list != null) {
            for (String str : list) {
                if (!str.equals("dso_state") && !str.equals("dso_lock") && !str.equals("dso_instance_lock") && !str.equals("dso_deps") && !str.equals("dso_manifest")) {
                    boolean z = false;
                    int i = 0;
                    while (!z && i < dsoArr.length) {
                        if (dsoArr[i].name.equals(getSoNameFromFileName(str))) {
                            z = true;
                        }
                        i++;
                    }
                    if (!z) {
                        File file = new File(this.soDirectory, str);
                        Log.v("fb-UnpackingSoSource", "deleting unaccounted-for file " + file);
                        SysUtil.dumbDeleteRecursive(file);
                    }
                }
            }
            return;
        }
        throw new IOException("unable to list directory " + this.soDirectory);
    }

    private void extractDso(InputDso inputDso, byte[] bArr) {
        boolean writable;
        Log.i("fb-UnpackingSoSource", "extracting DSO " + inputDso.getDso().name);
        try {
            if (this.soDirectory.setWritable(true)) {
                extractDsoImpl(inputDso, bArr);
                if (writable) {
                    return;
                }
                return;
            }
            throw new IOException("cannot make directory writable for us: " + this.soDirectory);
        } finally {
            if (!this.soDirectory.setWritable(false)) {
                Log.w("fb-UnpackingSoSource", "error removing " + this.soDirectory.getCanonicalPath() + " write permission");
            }
        }
    }

    private void extractDsoImpl(InputDso inputDso, byte[] bArr) {
        RandomAccessFile randomAccessFile;
        File file = new File(this.soDirectory, inputDso.getFileName());
        RandomAccessFile randomAccessFile2 = null;
        try {
            if (file.exists() && !file.setWritable(true)) {
                Log.w("fb-UnpackingSoSource", "error adding write permission to: " + file);
            }
            try {
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (IOException e) {
                Log.w("fb-UnpackingSoSource", "error overwriting " + file + " trying to delete and start over", e);
                SysUtil.dumbDeleteRecursive(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
            }
            randomAccessFile2 = randomAccessFile;
            int available = inputDso.available();
            if (available > 1) {
                SysUtil.fallocateIfSupported(randomAccessFile2.getFD(), (long) available);
            }
            inputDso.write(randomAccessFile2, bArr);
            randomAccessFile2.setLength(randomAccessFile2.getFilePointer());
            if (file.setExecutable(true, false)) {
                if (!file.setWritable(false)) {
                    Log.w("fb-UnpackingSoSource", "error removing " + file + " write permission");
                }
                randomAccessFile2.close();
                return;
            }
            throw new IOException("cannot make file executable: " + file);
        } catch (IOException e2) {
            SysUtil.dumbDeleteRecursive(file);
            throw e2;
        } catch (Throwable th) {
            if (!file.setWritable(false)) {
                Log.w("fb-UnpackingSoSource", "error removing " + file + " write permission");
            }
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0043 A[Catch:{ all -> 0x00aa, all -> 0x00b1, all -> 0x0036, all -> 0x00da }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a A[Catch:{ all -> 0x00aa, all -> 0x00b1, all -> 0x0036, all -> 0x00da }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void regenerate(byte r10, com.facebook.soloader.UnpackingSoSource.DsoManifest r11, com.facebook.soloader.UnpackingSoSource.InputDsoIterator r12) {
        /*
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "regenerating DSO store "
            r0.append(r1)
            java.lang.Class r1 = r9.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "fb-UnpackingSoSource"
            android.util.Log.v(r1, r0)
            java.io.File r0 = new java.io.File
            java.io.File r2 = r9.soDirectory
            java.lang.String r3 = "dso_manifest"
            r0.<init>(r2, r3)
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile
            java.lang.String r3 = "rw"
            r2.<init>(r0, r3)
            r0 = 1
            if (r10 != r0) goto L_0x003f
            com.facebook.soloader.UnpackingSoSource$DsoManifest r10 = com.facebook.soloader.UnpackingSoSource.DsoManifest.read(r2)     // Catch:{ Exception -> 0x0039 }
            goto L_0x0040
        L_0x0036:
            r10 = move-exception
            goto L_0x00d6
        L_0x0039:
            r10 = move-exception
            java.lang.String r3 = "error reading existing DSO manifest"
            android.util.Log.i(r1, r3, r10)     // Catch:{ all -> 0x0036 }
        L_0x003f:
            r10 = 0
        L_0x0040:
            r3 = 0
            if (r10 != 0) goto L_0x004a
            com.facebook.soloader.UnpackingSoSource$DsoManifest r10 = new com.facebook.soloader.UnpackingSoSource$DsoManifest     // Catch:{ all -> 0x0036 }
            com.facebook.soloader.UnpackingSoSource$Dso[] r4 = new com.facebook.soloader.UnpackingSoSource.Dso[r3]     // Catch:{ all -> 0x0036 }
            r10.<init>(r4)     // Catch:{ all -> 0x0036 }
        L_0x004a:
            com.facebook.soloader.UnpackingSoSource$Dso[] r11 = r11.dsos     // Catch:{ all -> 0x0036 }
            r9.deleteUnmentionedFiles(r11)     // Catch:{ all -> 0x0036 }
            r11 = 32768(0x8000, float:4.5918E-41)
            byte[] r11 = new byte[r11]     // Catch:{ all -> 0x0036 }
        L_0x0054:
            boolean r4 = r12.hasNext()     // Catch:{ all -> 0x0036 }
            if (r4 == 0) goto L_0x00b6
            com.facebook.soloader.UnpackingSoSource$InputDso r4 = r12.next()     // Catch:{ all -> 0x0036 }
            r5 = r0
            r6 = r3
        L_0x0060:
            if (r5 == 0) goto L_0x008f
            com.facebook.soloader.UnpackingSoSource$Dso[] r7 = r10.dsos     // Catch:{ all -> 0x00aa }
            int r7 = r7.length     // Catch:{ all -> 0x00aa }
            if (r6 >= r7) goto L_0x008f
            com.facebook.soloader.UnpackingSoSource$Dso r7 = r4.getDso()     // Catch:{ all -> 0x00aa }
            java.lang.String r7 = r7.name     // Catch:{ all -> 0x00aa }
            com.facebook.soloader.UnpackingSoSource$Dso[] r8 = r10.dsos     // Catch:{ all -> 0x00aa }
            r8 = r8[r6]     // Catch:{ all -> 0x00aa }
            java.lang.String r8 = r8.name     // Catch:{ all -> 0x00aa }
            boolean r7 = r8.equals(r7)     // Catch:{ all -> 0x00aa }
            if (r7 == 0) goto L_0x008c
            com.facebook.soloader.UnpackingSoSource$Dso[] r7 = r10.dsos     // Catch:{ all -> 0x00aa }
            r7 = r7[r6]     // Catch:{ all -> 0x00aa }
            java.lang.String r7 = r7.hash     // Catch:{ all -> 0x00aa }
            com.facebook.soloader.UnpackingSoSource$Dso r8 = r4.getDso()     // Catch:{ all -> 0x00aa }
            java.lang.String r8 = r8.hash     // Catch:{ all -> 0x00aa }
            boolean r7 = r7.equals(r8)     // Catch:{ all -> 0x00aa }
            if (r7 == 0) goto L_0x008c
            r5 = r3
        L_0x008c:
            int r6 = r6 + 1
            goto L_0x0060
        L_0x008f:
            java.io.File r6 = new java.io.File     // Catch:{ all -> 0x00aa }
            java.io.File r7 = r9.soDirectory     // Catch:{ all -> 0x00aa }
            java.lang.String r8 = r4.getFileName()     // Catch:{ all -> 0x00aa }
            r6.<init>(r7, r8)     // Catch:{ all -> 0x00aa }
            boolean r6 = r6.exists()     // Catch:{ all -> 0x00aa }
            if (r6 != 0) goto L_0x00a1
            r5 = r0
        L_0x00a1:
            if (r5 == 0) goto L_0x00a6
            r9.extractDso(r4, r11)     // Catch:{ all -> 0x00aa }
        L_0x00a6:
            r4.close()     // Catch:{ all -> 0x0036 }
            goto L_0x0054
        L_0x00aa:
            r10 = move-exception
            if (r4 == 0) goto L_0x00b5
            r4.close()     // Catch:{ all -> 0x00b1 }
            goto L_0x00b5
        L_0x00b1:
            r11 = move-exception
            r10.addSuppressed(r11)     // Catch:{ all -> 0x0036 }
        L_0x00b5:
            throw r10     // Catch:{ all -> 0x0036 }
        L_0x00b6:
            r2.close()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Finished regenerating DSO store "
            r10.append(r11)
            java.lang.Class r11 = r9.getClass()
            java.lang.String r11 = r11.getName()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            android.util.Log.v(r1, r10)
            return
        L_0x00d6:
            r2.close()     // Catch:{ all -> 0x00da }
            goto L_0x00de
        L_0x00da:
            r11 = move-exception
            r10.addSuppressed(r11)
        L_0x00de:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.regenerate(byte, com.facebook.soloader.UnpackingSoSource$DsoManifest, com.facebook.soloader.UnpackingSoSource$InputDsoIterator):void");
    }

    /* access modifiers changed from: protected */
    public boolean depsChanged(byte[] bArr, byte[] bArr2) {
        return !Arrays.equals(bArr, bArr2);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x009f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean refreshLocked(com.facebook.soloader.FileLocker r12, int r13, byte[] r14) {
        /*
            r11 = this;
            java.lang.String r0 = "fb-UnpackingSoSource"
            java.io.File r4 = new java.io.File
            java.io.File r1 = r11.soDirectory
            java.lang.String r2 = "dso_state"
            r4.<init>(r1, r2)
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile
            java.lang.String r2 = "rw"
            r1.<init>(r4, r2)
            r8 = 1
            r3 = 0
            byte r5 = r1.readByte()     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            if (r5 == r8) goto L_0x0041
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            r5.<init>()     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            java.lang.String r6 = "dso store "
            r5.append(r6)     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            java.io.File r6 = r11.soDirectory     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            r5.append(r6)     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            java.lang.String r6 = " regeneration interrupted: wiping clean"
            r5.append(r6)     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            java.lang.String r5 = r5.toString()     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            android.util.Log.v(r0, r5)     // Catch:{ EOFException -> 0x0040, all -> 0x0036 }
            goto L_0x0040
        L_0x0036:
            r12 = move-exception
            r1.close()     // Catch:{ all -> 0x003b }
            goto L_0x003f
        L_0x003b:
            r13 = move-exception
            r12.addSuppressed(r13)
        L_0x003f:
            throw r12
        L_0x0040:
            r5 = r3
        L_0x0041:
            r1.close()
            java.io.File r6 = new java.io.File
            java.io.File r1 = r11.soDirectory
            java.lang.String r7 = "dso_deps"
            r6.<init>(r1, r7)
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile
            r1.<init>(r6, r2)
            long r9 = r1.length()     // Catch:{ all -> 0x00ef }
            int r2 = (int) r9     // Catch:{ all -> 0x00ef }
            byte[] r7 = new byte[r2]     // Catch:{ all -> 0x00ef }
            int r9 = r1.read(r7)     // Catch:{ all -> 0x00ef }
            if (r9 == r2) goto L_0x0065
            java.lang.String r2 = "short read of so store deps file: marking unclean"
            android.util.Log.v(r0, r2)     // Catch:{ all -> 0x00ef }
            r5 = r3
        L_0x0065:
            boolean r2 = r11.depsChanged(r7, r14)     // Catch:{ all -> 0x00ef }
            if (r2 == 0) goto L_0x0071
            java.lang.String r2 = "deps mismatch on deps store: regenerating"
            android.util.Log.v(r0, r2)     // Catch:{ all -> 0x00ef }
            r5 = r3
        L_0x0071:
            if (r5 == 0) goto L_0x007a
            r2 = r13 & 2
            if (r2 == 0) goto L_0x0078
            goto L_0x007a
        L_0x0078:
            r0 = 0
            goto L_0x009a
        L_0x007a:
            java.lang.String r2 = "so store dirty: regenerating"
            android.util.Log.v(r0, r2)     // Catch:{ all -> 0x00ef }
            writeState(r4, r3)     // Catch:{ all -> 0x00ef }
            com.facebook.soloader.UnpackingSoSource$Unpacker r0 = r11.makeUnpacker(r5)     // Catch:{ all -> 0x00ef }
            com.facebook.soloader.UnpackingSoSource$DsoManifest r2 = r0.getDsoManifest()     // Catch:{ all -> 0x00e3 }
            com.facebook.soloader.UnpackingSoSource$InputDsoIterator r7 = r0.openDsoIterator()     // Catch:{ all -> 0x00e3 }
            r11.regenerate(r5, r2, r7)     // Catch:{ all -> 0x00d7 }
            if (r7 == 0) goto L_0x0096
            r7.close()     // Catch:{ all -> 0x00e3 }
        L_0x0096:
            r0.close()     // Catch:{ all -> 0x00ef }
            r0 = r2
        L_0x009a:
            r1.close()
            if (r0 != 0) goto L_0x00a0
            return r3
        L_0x00a0:
            r1 = r13 & 4
            if (r1 == 0) goto L_0x00a5
            return r8
        L_0x00a5:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            r1 = r11
            r2 = r12
            r3 = r14
            r5 = r6
            r6 = r0
            java.lang.Runnable r12 = r1.createSyncer(r2, r3, r4, r5, r6, r7)
            r13 = r13 & r8
            if (r13 == 0) goto L_0x00d3
            java.lang.Thread r13 = new java.lang.Thread
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "SoSync:"
            r14.append(r0)
            java.io.File r0 = r11.soDirectory
            java.lang.String r0 = r0.getName()
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.<init>(r12, r14)
            r13.start()
            goto L_0x00d6
        L_0x00d3:
            r12.run()
        L_0x00d6:
            return r8
        L_0x00d7:
            r12 = move-exception
            if (r7 == 0) goto L_0x00e2
            r7.close()     // Catch:{ all -> 0x00de }
            goto L_0x00e2
        L_0x00de:
            r13 = move-exception
            r12.addSuppressed(r13)     // Catch:{ all -> 0x00e3 }
        L_0x00e2:
            throw r12     // Catch:{ all -> 0x00e3 }
        L_0x00e3:
            r12 = move-exception
            if (r0 == 0) goto L_0x00ee
            r0.close()     // Catch:{ all -> 0x00ea }
            goto L_0x00ee
        L_0x00ea:
            r13 = move-exception
            r12.addSuppressed(r13)     // Catch:{ all -> 0x00ef }
        L_0x00ee:
            throw r12     // Catch:{ all -> 0x00ef }
        L_0x00ef:
            r12 = move-exception
            r1.close()     // Catch:{ all -> 0x00f4 }
            goto L_0x00f8
        L_0x00f4:
            r13 = move-exception
            r12.addSuppressed(r13)
        L_0x00f8:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.refreshLocked(com.facebook.soloader.FileLocker, int, byte[]):boolean");
    }

    private Runnable createSyncer(FileLocker fileLocker, byte[] bArr, File file, File file2, DsoManifest dsoManifest, Boolean bool) {
        final File file3 = file2;
        final byte[] bArr2 = bArr;
        final DsoManifest dsoManifest2 = dsoManifest;
        final File file4 = file;
        final FileLocker fileLocker2 = fileLocker;
        final Boolean bool2 = bool;
        return new Runnable() {
            public void run() {
                RandomAccessFile randomAccessFile;
                RandomAccessFile randomAccessFile2;
                try {
                    Log.v("fb-UnpackingSoSource", "starting syncer worker");
                    randomAccessFile = new RandomAccessFile(file3, "rw");
                    randomAccessFile.write(bArr2);
                    randomAccessFile.setLength(randomAccessFile.getFilePointer());
                    randomAccessFile.close();
                    randomAccessFile2 = new RandomAccessFile(new File(UnpackingSoSource.this.soDirectory, "dso_manifest"), "rw");
                    dsoManifest2.write(randomAccessFile2);
                    randomAccessFile2.close();
                    SysUtil.fsyncRecursive(UnpackingSoSource.this.soDirectory);
                    UnpackingSoSource.writeState(file4, (byte) 1);
                    try {
                        Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + UnpackingSoSource.this.soDirectory + " (from syncer thread)");
                        fileLocker2.close();
                        return;
                    } catch (IOException e) {
                        if (!bool2.booleanValue()) {
                            throw new RuntimeException(e);
                        }
                        return;
                    }
                    throw th;
                    throw th;
                } catch (Throwable th) {
                    Log.v("fb-UnpackingSoSource", "releasing dso store lock for " + UnpackingSoSource.this.soDirectory + " (from syncer thread)");
                    fileLocker2.close();
                    throw th;
                }
            }
        };
    }

    /* access modifiers changed from: protected */
    public byte[] getDepsBlock() {
        Parcel obtain = Parcel.obtain();
        Unpacker makeUnpacker = makeUnpacker((byte) 1);
        try {
            Dso[] dsoArr = makeUnpacker.getDsoManifest().dsos;
            obtain.writeByte((byte) 1);
            obtain.writeInt(dsoArr.length);
            for (int i = 0; i < dsoArr.length; i++) {
                obtain.writeString(dsoArr[i].name);
                obtain.writeString(dsoArr[i].hash);
            }
            makeUnpacker.close();
            byte[] marshall = obtain.marshall();
            obtain.recycle();
            return marshall;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    /* access modifiers changed from: protected */
    public FileLocker getOrCreateLock(File file, boolean z) {
        return SysUtil.getOrCreateLockOnDir(this.soDirectory, file, z);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0133  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void prepare(int r14) {
        /*
            r13 = this;
            java.io.File r0 = r13.soDirectory
            com.facebook.soloader.SysUtil.mkdirOrThrow(r0)
            java.io.File r0 = r13.soDirectory
            boolean r0 = r0.canWrite()
            java.lang.String r1 = "error removing "
            java.lang.String r2 = "releasing dso store lock for "
            java.lang.String r3 = " (syncer thread started)"
            java.lang.String r4 = "not releasing dso store lock for "
            r5 = 1
            java.lang.String r6 = " write permission"
            r7 = 0
            java.lang.String r8 = "fb-UnpackingSoSource"
            r9 = 0
            if (r0 != 0) goto L_0x0041
            java.io.File r10 = r13.soDirectory     // Catch:{ all -> 0x00f3 }
            boolean r10 = r10.setWritable(r5)     // Catch:{ all -> 0x00f3 }
            if (r10 != 0) goto L_0x0041
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f3 }
            r10.<init>()     // Catch:{ all -> 0x00f3 }
            java.lang.String r11 = "error adding "
            r10.append(r11)     // Catch:{ all -> 0x00f3 }
            java.io.File r11 = r13.soDirectory     // Catch:{ all -> 0x00f3 }
            java.lang.String r11 = r11.getCanonicalPath()     // Catch:{ all -> 0x00f3 }
            r10.append(r11)     // Catch:{ all -> 0x00f3 }
            r10.append(r6)     // Catch:{ all -> 0x00f3 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x00f3 }
            android.util.Log.w(r8, r10)     // Catch:{ all -> 0x00f3 }
        L_0x0041:
            java.io.File r10 = new java.io.File     // Catch:{ all -> 0x00f3 }
            java.io.File r11 = r13.soDirectory     // Catch:{ all -> 0x00f3 }
            java.lang.String r12 = "dso_lock"
            r10.<init>(r11, r12)     // Catch:{ all -> 0x00f3 }
            com.facebook.soloader.FileLocker r5 = r13.getOrCreateLock(r10, r5)     // Catch:{ all -> 0x00f3 }
            com.facebook.soloader.FileLocker r10 = r13.mInstanceLock     // Catch:{ all -> 0x00f0 }
            if (r10 != 0) goto L_0x0061
            java.io.File r10 = new java.io.File     // Catch:{ all -> 0x00f0 }
            java.io.File r11 = r13.soDirectory     // Catch:{ all -> 0x00f0 }
            java.lang.String r12 = "dso_instance_lock"
            r10.<init>(r11, r12)     // Catch:{ all -> 0x00f0 }
            com.facebook.soloader.FileLocker r10 = r13.getOrCreateLock(r10, r7)     // Catch:{ all -> 0x00f0 }
            r13.mInstanceLock = r10     // Catch:{ all -> 0x00f0 }
        L_0x0061:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f0 }
            r10.<init>()     // Catch:{ all -> 0x00f0 }
            java.lang.String r11 = "locked dso store "
            r10.append(r11)     // Catch:{ all -> 0x00f0 }
            java.io.File r11 = r13.soDirectory     // Catch:{ all -> 0x00f0 }
            r10.append(r11)     // Catch:{ all -> 0x00f0 }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x00f0 }
            android.util.Log.v(r8, r10)     // Catch:{ all -> 0x00f0 }
            byte[] r10 = r13.getDepsBlock()     // Catch:{ all -> 0x00f0 }
            boolean r14 = r13.refreshLocked(r5, r14, r10)     // Catch:{ all -> 0x00f0 }
            if (r14 == 0) goto L_0x0082
            goto L_0x0099
        L_0x0082:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f0 }
            r14.<init>()     // Catch:{ all -> 0x00f0 }
            java.lang.String r9 = "dso store is up-to-date: "
            r14.append(r9)     // Catch:{ all -> 0x00f0 }
            java.io.File r9 = r13.soDirectory     // Catch:{ all -> 0x00f0 }
            r14.append(r9)     // Catch:{ all -> 0x00f0 }
            java.lang.String r14 = r14.toString()     // Catch:{ all -> 0x00f0 }
            android.util.Log.i(r8, r14)     // Catch:{ all -> 0x00f0 }
            r9 = r5
        L_0x0099:
            if (r0 != 0) goto L_0x00be
            java.io.File r14 = r13.soDirectory
            boolean r14 = r14.setWritable(r7)
            if (r14 != 0) goto L_0x00be
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r1)
            java.io.File r0 = r13.soDirectory
            java.lang.String r0 = r0.getCanonicalPath()
            r14.append(r0)
            r14.append(r6)
            java.lang.String r14 = r14.toString()
            android.util.Log.w(r8, r14)
        L_0x00be:
            if (r9 == 0) goto L_0x00d8
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r2)
            java.io.File r0 = r13.soDirectory
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            android.util.Log.v(r8, r14)
            r9.close()
            goto L_0x00ef
        L_0x00d8:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r4)
            java.io.File r0 = r13.soDirectory
            r14.append(r0)
            r14.append(r3)
            java.lang.String r14 = r14.toString()
            android.util.Log.v(r8, r14)
        L_0x00ef:
            return
        L_0x00f0:
            r14 = move-exception
            r9 = r5
            goto L_0x00f4
        L_0x00f3:
            r14 = move-exception
        L_0x00f4:
            if (r0 != 0) goto L_0x0119
            java.io.File r0 = r13.soDirectory
            boolean r0 = r0.setWritable(r7)
            if (r0 != 0) goto L_0x0119
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.io.File r1 = r13.soDirectory
            java.lang.String r1 = r1.getCanonicalPath()
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r8, r0)
        L_0x0119:
            if (r9 == 0) goto L_0x0133
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.io.File r1 = r13.soDirectory
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r8, r0)
            r9.close()
            goto L_0x014a
        L_0x0133:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.io.File r1 = r13.soDirectory
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.util.Log.v(r8, r0)
        L_0x014a:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.UnpackingSoSource.prepare(int):void");
    }

    private Object getLibraryLock(String str) {
        Object obj;
        synchronized (this.mLibsBeingLoaded) {
            obj = this.mLibsBeingLoaded.get(str);
            if (obj == null) {
                obj = new Object();
                this.mLibsBeingLoaded.put(str, obj);
            }
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public synchronized void prepare(String str) {
        synchronized (getLibraryLock(str)) {
            this.mCorruptedLib = str;
            prepare(2);
        }
    }

    public int loadLibrary(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        int loadLibraryFrom;
        synchronized (getLibraryLock(str)) {
            loadLibraryFrom = loadLibraryFrom(str, i, this.soDirectory, threadPolicy);
        }
        return loadLibraryFrom;
    }
}
