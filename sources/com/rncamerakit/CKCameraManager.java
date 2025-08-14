package com.rncamerakit;

import android.util.Log;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CKCameraManager.kt */
public final class CKCameraManager extends SimpleViewManager<CKCamera> {

    /* compiled from: CKCameraManager.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.facebook.react.bridge.ReadableType[] r0 = com.facebook.react.bridge.ReadableType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.Null     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.Array     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.Boolean     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.Map     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.Number     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.String     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.rncamerakit.CKCameraManager.WhenMappings.<clinit>():void");
        }
    }

    public String getName() {
        return "CKCameraManager";
    }

    /* access modifiers changed from: protected */
    public CKCamera createViewInstance(ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "context");
        return new CKCamera(themedReactContext);
    }

    public void receiveCommand(CKCamera cKCamera, String str, ReadableArray readableArray) {
        String str2;
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        String str3 = "CameraManager received command " + str + "(";
        int size = readableArray != null ? readableArray.size() : 0;
        if (size >= 0) {
            int i = 0;
            while (true) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                ReadableType type = readableArray != null ? readableArray.getType(0) : null;
                switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                    case 1:
                        str2 = "Null";
                        break;
                    case 2:
                        str2 = "Array";
                        break;
                    case 3:
                        str2 = "Boolean";
                        break;
                    case 4:
                        str2 = "Map";
                        break;
                    case 5:
                        str2 = "Number";
                        break;
                    case 6:
                        str2 = "String";
                        break;
                    default:
                        str2 = "";
                        break;
                }
                str3 = str3 + str2;
                if (i != size) {
                    i++;
                }
            }
        }
        Log.d("ReactNative", str3 + ")");
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> of = MapBuilder.of("onOrientationChange", MapBuilder.of("registrationName", "onOrientationChange"), "onReadCode", MapBuilder.of("registrationName", "onReadCode"), "onPictureTaken", MapBuilder.of("registrationName", "onPictureTaken"), "onZoom", MapBuilder.of("registrationName", "onZoom"), "onError", MapBuilder.of("registrationName", "onError"));
        Intrinsics.checkNotNullExpressionValue(of, "of(...)");
        return of;
    }

    @ReactProp(name = "cameraType")
    public final void setCameraType(CKCamera cKCamera, String str) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        Intrinsics.checkNotNullParameter(str, "type");
        cKCamera.setCameraType(str);
    }

    @ReactProp(name = "flashMode")
    public final void setFlashMode(CKCamera cKCamera, String str) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setFlashMode(str);
    }

    @ReactProp(name = "torchMode")
    public final void setTorchMode(CKCamera cKCamera, String str) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setTorchMode(str);
    }

    @ReactProp(name = "focusMode")
    public final void setFocusMode(CKCamera cKCamera, String str) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        Intrinsics.checkNotNullParameter(str, "mode");
        cKCamera.setAutoFocus(str);
    }

    @ReactProp(name = "zoomMode")
    public final void setZoomMode(CKCamera cKCamera, String str) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setZoomMode(str);
    }

    @ReactProp(defaultDouble = -1.0d, name = "zoom")
    public final void setZoom(CKCamera cKCamera, double d) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setZoom((d > -1.0d ? 1 : (d == -1.0d ? 0 : -1)) == 0 ? null : Double.valueOf(d));
    }

    @ReactProp(defaultDouble = 420.0d, name = "maxZoom")
    public final void setMaxZoom(CKCamera cKCamera, double d) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setMaxZoom(Double.valueOf(d));
    }

    @ReactProp(name = "scanBarcode")
    public final void setScanBarcode(CKCamera cKCamera, boolean z) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setScanBarcode(z);
    }

    @ReactProp(name = "showFrame")
    public final void setShowFrame(CKCamera cKCamera, boolean z) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setShowFrame(z);
    }

    @ReactProp(defaultInt = -65536, name = "laserColor")
    public final void setLaserColor(CKCamera cKCamera, int i) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setLaserColor(i);
    }

    @ReactProp(defaultInt = -16711936, name = "frameColor")
    public final void setFrameColor(CKCamera cKCamera, int i) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setFrameColor(i);
    }

    @ReactProp(name = "outputPath")
    public final void setOutputPath(CKCamera cKCamera, String str) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        Intrinsics.checkNotNullParameter(str, "path");
        cKCamera.setOutputPath(str);
    }

    @ReactProp(name = "shutterAnimationDuration")
    public final void setShutterAnimationDuration(CKCamera cKCamera, int i) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setShutterAnimationDuration(i);
    }

    @ReactProp(name = "shutterPhotoSound")
    public final void setShutterPhotoSound(CKCamera cKCamera, boolean z) {
        Intrinsics.checkNotNullParameter(cKCamera, "view");
        cKCamera.setShutterPhotoSound(z);
    }
}
