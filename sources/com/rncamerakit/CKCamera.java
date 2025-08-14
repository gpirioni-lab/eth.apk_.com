package com.rncamerakit;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.media.AudioManager;
import android.media.MediaActionSound;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.FocusMeteringAction;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.zxing.Result;
import com.rncamerakit.barcode.BarcodeFrame;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@SuppressLint({"ViewConstructor"})
/* compiled from: CKCamera.kt */
public final class CKCamera extends FrameLayout implements LifecycleObserver {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private String autoFocus;
    private BarcodeFrame barcodeFrame;
    /* access modifiers changed from: private */
    public Camera camera;
    private ExecutorService cameraExecutor;
    private ProcessCameraProvider cameraProvider;
    private final ThemedReactContext currentContext;
    /* access modifiers changed from: private */
    public View effectLayer;
    private int frameColor;
    private ImageAnalysis imageAnalyzer;
    /* access modifiers changed from: private */
    public ImageCapture imageCapture;
    private int laserColor;
    private double lastOnZoom;
    private int lensType;
    private Double maxZoom;
    private OrientationEventListener orientationListener;
    private String outputPath;
    /* access modifiers changed from: private */
    public float pinchGestureStartedAt;
    private Preview preview;
    private RectOverlay rectOverlay;
    private boolean scanBarcode;
    /* access modifiers changed from: private */
    public int shutterAnimationDuration = 50;
    private boolean shutterPhotoSound = true;
    private PreviewView viewFinder;
    /* access modifiers changed from: private */
    public Double zoom;
    /* access modifiers changed from: private */
    public String zoomMode;
    /* access modifiers changed from: private */
    public float zoomStartedAt;

    /* compiled from: CKCamera.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CKCamera(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        Intrinsics.checkNotNullParameter(themedReactContext, "context");
        this.currentContext = themedReactContext;
        this.viewFinder = new PreviewView(themedReactContext);
        this.rectOverlay = new RectOverlay(themedReactContext);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.cameraExecutor = newSingleThreadExecutor;
        this.effectLayer = new View(themedReactContext);
        this.lensType = 1;
        this.autoFocus = "on";
        this.zoomMode = "on";
        this.zoomStartedAt = 1.0f;
        this.frameColor = -16711936;
        this.laserColor = -65536;
        this.viewFinder.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        installHierarchyFitter(this.viewFinder);
        addView(this.viewFinder);
        this.effectLayer.setAlpha(0.0f);
        this.effectLayer.setBackgroundColor(-16777216);
        addView(this.effectLayer);
        addView(this.rectOverlay);
    }

    private final Activity getActivity() {
        Activity currentActivity = this.currentContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        return currentActivity;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (hasPermissions()) {
            this.viewFinder.post(new CKCamera$$ExternalSyntheticLambda0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$0(CKCamera cKCamera) {
        Intrinsics.checkNotNullParameter(cKCamera, "this$0");
        cKCamera.setupCamera();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.cameraExecutor.shutdown();
        OrientationEventListener orientationEventListener = this.orientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        ProcessCameraProvider processCameraProvider = this.cameraProvider;
        if (processCameraProvider != null) {
            processCameraProvider.unbindAll();
        }
    }

    private final void installHierarchyFitter(ViewGroup viewGroup) {
        Log.d("CameraKit", "CameraView looking for ThemedReactContext");
        if (getContext() instanceof ThemedReactContext) {
            Log.d("CameraKit", "CameraView found ThemedReactContext");
            viewGroup.setOnHierarchyChangeListener(new CKCamera$installHierarchyFitter$1(this));
        }
    }

    private final void setupCamera() {
        ListenableFuture instance = ProcessCameraProvider.getInstance(getActivity());
        Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
        instance.addListener(new CKCamera$$ExternalSyntheticLambda1(this, instance), ContextCompat.getMainExecutor(getActivity()));
    }

    /* access modifiers changed from: private */
    public static final void setupCamera$lambda$2(CKCamera cKCamera, ListenableFuture listenableFuture) {
        Intrinsics.checkNotNullParameter(cKCamera, "this$0");
        Intrinsics.checkNotNullParameter(listenableFuture, "$cameraProviderFuture");
        cKCamera.cameraProvider = (ProcessCameraProvider) listenableFuture.get();
        CKCamera$setupCamera$1$1 cKCamera$setupCamera$1$1 = new CKCamera$setupCamera$1$1(cKCamera, cKCamera.getContext());
        cKCamera.orientationListener = cKCamera$setupCamera$1$1;
        Intrinsics.checkNotNull(cKCamera$setupCamera$1$1);
        cKCamera$setupCamera$1$1.enable();
        cKCamera.viewFinder.setOnTouchListener(new CKCamera$$ExternalSyntheticLambda2(new ScaleGestureDetector(cKCamera.getContext(), new CKCamera$setupCamera$1$scaleDetector$1(cKCamera)), cKCamera));
        cKCamera.bindCameraUseCases();
    }

    /* access modifiers changed from: private */
    public static final boolean setupCamera$lambda$2$lambda$1(ScaleGestureDetector scaleGestureDetector, CKCamera cKCamera, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(scaleGestureDetector, "$scaleDetector");
        Intrinsics.checkNotNullParameter(cKCamera, "this$0");
        if (motionEvent.getAction() != 1) {
            return scaleGestureDetector.onTouchEvent(motionEvent);
        }
        cKCamera.focusOnPoint(Float.valueOf(motionEvent.getX()), Float.valueOf(motionEvent.getY()));
        return true;
    }

    private final void setZoomFor(Camera camera2, double d) {
        camera2.getCameraControl().setZoomRatio((float) d);
    }

    private final void resetZoom(Camera camera2) {
        double validZoom = getValidZoom(camera2, 1.0d);
        Double d = this.zoom;
        if (d != null) {
            validZoom = getValidZoom(camera2, d.doubleValue());
        }
        setZoomFor(camera2, validZoom);
        onZoom(Double.valueOf(validZoom));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000f, code lost:
        r1 = (androidx.camera.core.ZoomState) (r1 = (r1 = r7.getCameraInfo()).getZoomState()).getValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double getValidZoom(androidx.camera.core.Camera r7, double r8) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x0021
            androidx.camera.core.CameraInfo r1 = r7.getCameraInfo()
            if (r1 == 0) goto L_0x0021
            androidx.lifecycle.LiveData r1 = r1.getZoomState()
            if (r1 == 0) goto L_0x0021
            java.lang.Object r1 = r1.getValue()
            androidx.camera.core.ZoomState r1 = (androidx.camera.core.ZoomState) r1
            if (r1 == 0) goto L_0x0021
            float r1 = r1.getMinZoomRatio()
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            goto L_0x0022
        L_0x0021:
            r1 = r0
        L_0x0022:
            if (r7 == 0) goto L_0x0041
            androidx.camera.core.CameraInfo r7 = r7.getCameraInfo()
            if (r7 == 0) goto L_0x0041
            androidx.lifecycle.LiveData r7 = r7.getZoomState()
            if (r7 == 0) goto L_0x0041
            java.lang.Object r7 = r7.getValue()
            androidx.camera.core.ZoomState r7 = (androidx.camera.core.ZoomState) r7
            if (r7 == 0) goto L_0x0041
            float r7 = r7.getMaxZoomRatio()
            double r2 = (double) r7
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
        L_0x0041:
            java.lang.Double r7 = r6.maxZoom
            if (r7 == 0) goto L_0x005c
            if (r0 == 0) goto L_0x004c
            double r2 = r0.doubleValue()
            goto L_0x0050
        L_0x004c:
            double r2 = r7.doubleValue()
        L_0x0050:
            double r4 = r7.doubleValue()
            double r2 = java.lang.Math.min(r2, r4)
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
        L_0x005c:
            if (r0 == 0) goto L_0x0066
            double r2 = r0.doubleValue()
            double r8 = java.lang.Math.min(r8, r2)
        L_0x0066:
            if (r1 == 0) goto L_0x0070
            double r0 = r1.doubleValue()
            double r8 = java.lang.Math.max(r8, r0)
        L_0x0070:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.rncamerakit.CKCamera.getValidZoom(androidx.camera.core.Camera, double):double");
    }

    private final void bindCameraUseCases() {
        if (this.viewFinder.getDisplay() != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            this.viewFinder.getDisplay().getRealMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            Log.d("CameraKit", "Screen metrics: " + i + " x " + i2);
            int aspectRatio = aspectRatio(displayMetrics.widthPixels, displayMetrics.heightPixels);
            StringBuilder sb = new StringBuilder();
            sb.append("Preview aspect ratio: ");
            sb.append(aspectRatio);
            Log.d("CameraKit", sb.toString());
            int rotation = this.viewFinder.getDisplay().getRotation();
            ProcessCameraProvider processCameraProvider = this.cameraProvider;
            if (processCameraProvider != null) {
                CameraSelector build = new CameraSelector.Builder().requireLensFacing(this.lensType).build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                this.preview = new Preview.Builder().setTargetAspectRatio(aspectRatio).setTargetRotation(rotation).build();
                this.imageCapture = new ImageCapture.Builder().setCaptureMode(1).setTargetAspectRatio(aspectRatio).setTargetRotation(rotation).build();
                this.imageAnalyzer = new ImageAnalysis.Builder().setBackpressureStrategy(0).setTargetAspectRatio(aspectRatio).build();
                List mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.preview, this.imageCapture);
                if (this.scanBarcode) {
                    QRCodeAnalyzer qRCodeAnalyzer = new QRCodeAnalyzer(new CKCamera$bindCameraUseCases$analyzer$1(this));
                    ImageAnalysis imageAnalysis = this.imageAnalyzer;
                    Intrinsics.checkNotNull(imageAnalysis);
                    imageAnalysis.setAnalyzer(this.cameraExecutor, qRCodeAnalyzer);
                    mutableListOf.add(this.imageAnalyzer);
                }
                processCameraProvider.unbindAll();
                try {
                    Activity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                    UseCase[] useCaseArr = (UseCase[]) mutableListOf.toArray(new UseCase[0]);
                    Camera bindToLifecycle = processCameraProvider.bindToLifecycle((AppCompatActivity) activity, build, (UseCase[]) Arrays.copyOf(useCaseArr, useCaseArr.length));
                    Intrinsics.checkNotNullExpressionValue(bindToLifecycle, "bindToLifecycle(...)");
                    this.camera = bindToLifecycle;
                    resetZoom(bindToLifecycle);
                    Preview preview2 = this.preview;
                    if (preview2 != null) {
                        preview2.setSurfaceProvider(this.viewFinder.getSurfaceProvider());
                    }
                } catch (Exception e) {
                    Log.e("CameraKit", "Use case binding failed", e);
                    WritableMap createMap = Arguments.createMap();
                    Intrinsics.checkNotNullExpressionValue(createMap, "createMap(...)");
                    createMap.putString("errorMessage", e.getMessage());
                    ((RCTEventEmitter) this.currentContext.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onError", createMap);
                }
            } else {
                throw new IllegalStateException("Camera initialization failed.");
            }
        }
    }

    private final int aspectRatio(int i, int i2) {
        double max = ((double) Math.max(i, i2)) / ((double) Math.min(i, i2));
        return Math.abs(max - 1.3333333333333333d) <= Math.abs(max - 1.7777777777777777d) ? 0 : 1;
    }

    private final void flashViewFinder() {
        if (this.shutterAnimationDuration != 0) {
            this.effectLayer.animate().alpha(1.0f).setDuration((long) this.shutterAnimationDuration).setListener(new CKCamera$flashViewFinder$1(this)).start();
        }
    }

    public final void setShutterAnimationDuration(int i) {
        this.shutterAnimationDuration = i;
    }

    public final void setShutterPhotoSound(boolean z) {
        this.shutterPhotoSound = z;
    }

    public final void capture(Map map, Promise promise) {
        Intrinsics.checkNotNullParameter(map, "options");
        Intrinsics.checkNotNullParameter(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        String str = this.outputPath;
        if (str != null) {
            Intrinsics.checkNotNull(str);
        } else {
            File createTempFile = File.createTempFile("ckcap", ".jpg", getContext().getCacheDir());
            createTempFile.deleteOnExit();
            str = createTempFile.getCanonicalPath();
            Intrinsics.checkNotNull(str);
        }
        File file = new File(str);
        ImageCapture.OutputFileOptions build = new ImageCapture.OutputFileOptions.Builder(file).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        flashViewFinder();
        if (this.shutterPhotoSound) {
            Object systemService = getActivity().getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            if (((AudioManager) systemService).getRingerMode() == 2) {
                new MediaActionSound().play(0);
            }
        }
        ImageCapture imageCapture2 = this.imageCapture;
        if (imageCapture2 != null) {
            imageCapture2.lambda$takePicture$4(build, ContextCompat.getMainExecutor(getActivity()), new CKCamera$capture$1(promise, file, str, this));
        }
    }

    private final void focusOnPoint(Float f, Float f2) {
        CameraControl cameraControl;
        CameraControl cameraControl2;
        if (f == null || f2 == null) {
            Camera camera2 = this.camera;
            if (camera2 != null && (cameraControl = camera2.getCameraControl()) != null) {
                cameraControl.cancelFocusAndMetering();
                return;
            }
            return;
        }
        MeteringPointFactory meteringPointFactory = this.viewFinder.getMeteringPointFactory();
        Intrinsics.checkNotNullExpressionValue(meteringPointFactory, "getMeteringPointFactory(...)");
        FocusMeteringAction.Builder builder = new FocusMeteringAction.Builder(meteringPointFactory.createPoint(f.floatValue(), f2.floatValue()));
        if (Intrinsics.areEqual(this.autoFocus, "off")) {
            builder.disableAutoCancel();
        }
        Camera camera3 = this.camera;
        if (!(camera3 == null || (cameraControl2 = camera3.getCameraControl()) == null)) {
            cameraControl2.startFocusAndMetering(builder.build());
        }
        float f3 = (float) 75;
        this.rectOverlay.drawRectBounds(CollectionsKt__CollectionsJVMKt.listOf(new RectF(f.floatValue() - f3, f2.floatValue() - f3, f.floatValue() + f3, f2.floatValue() + f3)));
    }

    /* access modifiers changed from: private */
    public final void onBarcodeRead(Result result) {
        WritableMap createMap = Arguments.createMap();
        Intrinsics.checkNotNullExpressionValue(createMap, "createMap(...)");
        createMap.putString("codeStringValue", result.getText());
        createMap.putString("codeFormat", result.getBarcodeFormat().name());
        ((RCTEventEmitter) this.currentContext.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onReadCode", createMap);
    }

    /* access modifiers changed from: private */
    public final void onOrientationChange(int i) {
        int i2;
        if (i != 0) {
            i2 = 1;
            if (i != 1) {
                i2 = 2;
                if (i != 2) {
                    i2 = 3;
                    if (i != 3) {
                        Log.e("CameraKit", "CameraView: Unknown device orientation detected: " + i);
                        return;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        WritableMap createMap = Arguments.createMap();
        Intrinsics.checkNotNullExpressionValue(createMap, "createMap(...)");
        createMap.putInt("orientation", i2);
        ((RCTEventEmitter) this.currentContext.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onOrientationChange", createMap);
    }

    /* access modifiers changed from: private */
    public final void onPictureTaken(String str) {
        WritableMap createMap = Arguments.createMap();
        Intrinsics.checkNotNullExpressionValue(createMap, "createMap(...)");
        createMap.putString("uri", str);
        ((RCTEventEmitter) this.currentContext.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onPictureTaken", createMap);
    }

    public final void setFlashMode(String str) {
        Camera camera2;
        ImageCapture imageCapture2 = this.imageCapture;
        if (imageCapture2 != null && (camera2 = this.camera) != null) {
            if (Intrinsics.areEqual(str, "on")) {
                camera2.getCameraControl().enableTorch(false);
                imageCapture2.setFlashMode(1);
            } else if (Intrinsics.areEqual(str, "off")) {
                camera2.getCameraControl().enableTorch(false);
                imageCapture2.setFlashMode(2);
            } else {
                imageCapture2.setFlashMode(0);
                camera2.getCameraControl().enableTorch(false);
            }
        }
    }

    public final void setTorchMode(String str) {
        Camera camera2 = this.camera;
        if (camera2 != null) {
            if (Intrinsics.areEqual(str, "on")) {
                camera2.getCameraControl().enableTorch(true);
            } else if (Intrinsics.areEqual(str, "off")) {
                camera2.getCameraControl().enableTorch(false);
            } else {
                camera2.getCameraControl().enableTorch(false);
            }
        }
    }

    public final void setAutoFocus(String str) {
        Camera camera2;
        CameraControl cameraControl;
        Intrinsics.checkNotNullParameter(str, "mode");
        this.autoFocus = str;
        if (Intrinsics.areEqual(str, "on") && (camera2 = this.camera) != null && (cameraControl = camera2.getCameraControl()) != null) {
            cameraControl.cancelFocusAndMetering();
        }
    }

    public final void setZoomMode(String str) {
        if (str == null) {
            str = "off";
        }
        this.zoomMode = str;
    }

    public final void setZoom(Double d) {
        this.zoom = d;
        if (d != null) {
            double doubleValue = d.doubleValue();
            Camera camera2 = this.camera;
            if (camera2 != null) {
                setZoomFor(camera2, getValidZoom(camera2, doubleValue));
            }
        }
    }

    /* access modifiers changed from: private */
    public final void onZoom(Double d) {
        CameraInfo cameraInfo;
        LiveData zoomState;
        ZoomState zoomState2;
        Camera camera2 = this.camera;
        if (camera2 != null && (cameraInfo = camera2.getCameraInfo()) != null && (zoomState = cameraInfo.getZoomState()) != null && (zoomState2 = (ZoomState) zoomState.getValue()) != null) {
            double zoomRatio = (double) zoomState2.getZoomRatio();
            if (d != null) {
                zoomRatio = d.doubleValue();
            }
            if (d != null) {
                if (zoomRatio == this.lastOnZoom) {
                    return;
                }
            }
            this.lastOnZoom = zoomRatio;
            WritableMap createMap = Arguments.createMap();
            Intrinsics.checkNotNullExpressionValue(createMap, "createMap(...)");
            createMap.putDouble("zoom", zoomRatio);
            ((RCTEventEmitter) this.currentContext.getJSModule(RCTEventEmitter.class)).receiveEvent(getId(), "onZoom", createMap);
        }
    }

    public final void setMaxZoom(Double d) {
        this.maxZoom = d;
        setZoom(this.zoom);
    }

    public final void setScanBarcode(boolean z) {
        boolean z2 = z != this.scanBarcode;
        this.scanBarcode = z;
        if (z2) {
            bindCameraUseCases();
        }
    }

    public final void setCameraType(String str) {
        Intrinsics.checkNotNullParameter(str, "type");
        boolean z = true;
        boolean z2 = !Intrinsics.areEqual(str, "front");
        if (this.lensType == z2) {
            z = false;
        }
        this.lensType = z2 ? 1 : 0;
        if (z) {
            bindCameraUseCases();
        }
    }

    public final void setOutputPath(String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.outputPath = str;
    }

    public final void setShowFrame(boolean z) {
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.barcodeFrame = new BarcodeFrame(context);
            convertDeviceHeightToSupportedAspectRatio(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
            BarcodeFrame barcodeFrame2 = this.barcodeFrame;
            Intrinsics.checkNotNull(barcodeFrame2);
            barcodeFrame2.setFrameColor(this.frameColor);
            BarcodeFrame barcodeFrame3 = this.barcodeFrame;
            Intrinsics.checkNotNull(barcodeFrame3);
            barcodeFrame3.setLaserColor(this.laserColor);
            BarcodeFrame barcodeFrame4 = this.barcodeFrame;
            Intrinsics.checkNotNull(barcodeFrame4, "null cannot be cast to non-null type android.view.View");
            barcodeFrame4.layout(0, 0, this.effectLayer.getWidth(), this.effectLayer.getHeight());
            addView(this.barcodeFrame);
            return;
        }
        BarcodeFrame barcodeFrame5 = this.barcodeFrame;
        if (barcodeFrame5 != null) {
            removeView(barcodeFrame5);
            this.barcodeFrame = null;
        }
    }

    public final void setLaserColor(int i) {
        this.laserColor = i;
        BarcodeFrame barcodeFrame2 = this.barcodeFrame;
        if (barcodeFrame2 != null) {
            Intrinsics.checkNotNull(barcodeFrame2);
            barcodeFrame2.setLaserColor(this.laserColor);
        }
    }

    public final void setFrameColor(int i) {
        this.frameColor = i;
        BarcodeFrame barcodeFrame2 = this.barcodeFrame;
        if (barcodeFrame2 != null) {
            Intrinsics.checkNotNull(barcodeFrame2);
            barcodeFrame2.setFrameColor(i);
        }
    }

    private final int convertDeviceHeightToSupportedAspectRatio(int i, int i2) {
        return (((float) (i2 / i)) > 1.7777778f ? Float.valueOf(((float) i) * 1.7777778f) : Integer.valueOf(i2)).intValue();
    }

    private final boolean hasPermissions() {
        String[] strArr = {"android.permission.CAMERA"};
        if (ContextCompat.checkSelfPermission(getContext(), strArr[0]) == 0) {
            return true;
        }
        ActivityCompat.requestPermissions(getActivity(), strArr, 42);
        return false;
    }
}
