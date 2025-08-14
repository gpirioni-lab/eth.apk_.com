package com.rncamerakit;

import android.view.View;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.UIManagerModule;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNCameraKitModule.kt */
public final class RNCameraKitModule extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final int LANDSCAPE_LEFT = 1;
    public static final int LANDSCAPE_RIGHT = 3;
    public static final int PORTRAIT = 0;
    public static final int PORTRAIT_UPSIDE_DOWN = 2;
    private final ReactApplicationContext reactContext;

    /* compiled from: RNCameraKitModule.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getName() {
        return "RNCameraKitModule";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RNCameraKitModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
    }

    public Map<String, Object> getConstants() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("PORTRAIT", 0), TuplesKt.to("PORTRAIT_UPSIDE_DOWN", 2), TuplesKt.to("LANDSCAPE_LEFT", 1), TuplesKt.to("LANDSCAPE_RIGHT", 3));
    }

    @ReactMethod
    public final void capture(ReadableMap readableMap, int i, Promise promise) {
        Intrinsics.checkNotNullParameter(readableMap, "options");
        Intrinsics.checkNotNullParameter(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        ReactApplicationContext reactApplicationContext = this.reactContext;
        reactApplicationContext.runOnUiQueueThread(new RNCameraKitModule$$ExternalSyntheticLambda0((UIManagerModule) reactApplicationContext.getNativeModule(UIManagerModule.class), i, readableMap, promise));
    }

    /* access modifiers changed from: private */
    public static final void capture$lambda$0(UIManagerModule uIManagerModule, int i, ReadableMap readableMap, Promise promise) {
        Intrinsics.checkNotNullParameter(readableMap, "$options");
        Intrinsics.checkNotNullParameter(promise, "$promise");
        View resolveView = uIManagerModule != null ? uIManagerModule.resolveView(i) : null;
        Intrinsics.checkNotNull(resolveView, "null cannot be cast to non-null type com.rncamerakit.CKCamera");
        HashMap<String, Object> hashMap = readableMap.toHashMap();
        Intrinsics.checkNotNullExpressionValue(hashMap, "toHashMap(...)");
        ((CKCamera) resolveView).capture(hashMap, promise);
    }
}
