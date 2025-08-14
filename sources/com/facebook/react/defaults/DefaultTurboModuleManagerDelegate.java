package com.facebook.react.defaults;

import com.facebook.jni.HybridData;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.ReactPackageTurboModuleManagerDelegate;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultTurboModuleManagerDelegate.kt */
public final class DefaultTurboModuleManagerDelegate extends ReactPackageTurboModuleManagerDelegate {
    public /* synthetic */ DefaultTurboModuleManagerDelegate(ReactApplicationContext reactApplicationContext, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, list);
    }

    /* access modifiers changed from: protected */
    @DoNotStrip
    public native HybridData initHybrid();

    private DefaultTurboModuleManagerDelegate(ReactApplicationContext reactApplicationContext, List list) {
        super(reactApplicationContext, list);
    }

    /* compiled from: DefaultTurboModuleManagerDelegate.kt */
    public static final class Builder extends ReactPackageTurboModuleManagerDelegate.Builder {
        /* access modifiers changed from: protected */
        public DefaultTurboModuleManagerDelegate build(ReactApplicationContext reactApplicationContext, List list) {
            Intrinsics.checkNotNullParameter(reactApplicationContext, "context");
            Intrinsics.checkNotNullParameter(list, "packages");
            return new DefaultTurboModuleManagerDelegate(reactApplicationContext, list, (DefaultConstructorMarker) null);
        }
    }
}
