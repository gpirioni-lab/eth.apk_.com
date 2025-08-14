package com.facebook.react.jscexecutor;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.soloader.SoLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@DoNotStrip
/* compiled from: JSCExecutor.kt */
public final class JSCExecutor extends JavaScriptExecutor {
    public static final Companion Companion;

    /* access modifiers changed from: private */
    public static final native HybridData initHybrid(ReadableNativeMap readableNativeMap);

    public static final void loadLibrary() {
        Companion.loadLibrary();
    }

    public String getName() {
        return "JSCExecutor";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public JSCExecutor(ReadableNativeMap readableNativeMap) {
        super(Companion.initHybrid(readableNativeMap));
        Intrinsics.checkNotNullParameter(readableNativeMap, "jscConfig");
    }

    static {
        Companion companion = new Companion((DefaultConstructorMarker) null);
        Companion = companion;
        companion.loadLibrary();
    }

    /* compiled from: JSCExecutor.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final HybridData initHybrid(ReadableNativeMap readableNativeMap) {
            return JSCExecutor.initHybrid(readableNativeMap);
        }

        public final void loadLibrary() {
            SoLoader.loadLibrary("jscexecutor");
        }
    }
}
