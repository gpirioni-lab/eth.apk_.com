package com.rncamerakit;

import android.util.Log;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QRCodeAnalyzer.kt */
public final class QRCodeAnalyzer implements ImageAnalysis.Analyzer {
    private final Function1 onQRCodesDetected;
    private final MultiFormatReader reader;
    private final List yuvFormats;

    public QRCodeAnalyzer(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "onQRCodesDetected");
        this.onQRCodesDetected = function1;
        List mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(35);
        this.yuvFormats = mutableListOf;
        mutableListOf.addAll(CollectionsKt__CollectionsKt.listOf(39, 40));
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        multiFormatReader.setHints(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(DecodeHintType.POSSIBLE_FORMATS, CollectionsKt__CollectionsKt.arrayListOf(BarcodeFormat.QR_CODE))));
        this.reader = multiFormatReader;
    }

    public void analyze(ImageProxy imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "image");
        if (!this.yuvFormats.contains(Integer.valueOf(imageProxy.getFormat()))) {
            int format = imageProxy.getFormat();
            Log.e("QRCodeAnalyzer", "Expected YUV, now = " + format);
            return;
        }
        ByteBuffer buffer = imageProxy.getPlanes()[0].getBuffer();
        Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
        try {
            Result decode = this.reader.decode(new BinaryBitmap(new HybridBinarizer(new PlanarYUVLuminanceSource(QRCodeAnalyzerKt.toByteArray(buffer), imageProxy.getWidth(), imageProxy.getHeight(), 0, 0, imageProxy.getWidth(), imageProxy.getHeight(), false))));
            Function1 function1 = this.onQRCodesDetected;
            Intrinsics.checkNotNull(decode);
            function1.invoke(decode);
        } catch (NotFoundException e) {
            e.printStackTrace();
        }
        imageProxy.close();
    }
}
