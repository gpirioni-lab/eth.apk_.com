package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;

public abstract class SoSource {
    public abstract int loadLibrary(String str, int i, StrictMode.ThreadPolicy threadPolicy);

    /* access modifiers changed from: protected */
    public void prepare(int i) {
    }

    public abstract String toString();

    public abstract File unpackLibrary(String str);
}
