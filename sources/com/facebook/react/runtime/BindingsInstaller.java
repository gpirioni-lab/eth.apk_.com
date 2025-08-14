package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: BindingsInstaller.kt */
public abstract class BindingsInstaller {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @DoNotStrip
    private final HybridData mHybridData;

    /* compiled from: BindingsInstaller.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BindingsInstaller(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    static {
        SoLoader.loadLibrary("rninstance");
    }
}
