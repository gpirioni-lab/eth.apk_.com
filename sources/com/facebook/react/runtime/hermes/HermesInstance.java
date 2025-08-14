package com.facebook.react.runtime.hermes;

import com.facebook.jni.HybridData;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.runtime.JSEngineInstance;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: HermesInstance.kt */
public final class HermesInstance extends JSEngineInstance {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);

    /* compiled from: HermesInstance.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @DoNotStrip
    protected static final native HybridData initHybrid();

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HermesInstance() {
        /*
            r1 = this;
            com.facebook.jni.HybridData r0 = initHybrid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.runtime.hermes.HermesInstance.<init>():void");
    }

    static {
        SoLoader.loadLibrary("hermesinstancejni");
    }
}
