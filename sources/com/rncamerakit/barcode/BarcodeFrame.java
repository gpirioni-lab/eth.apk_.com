package com.rncamerakit.barcode;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.rncamerakit.R$dimen;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeFrame.kt */
public final class BarcodeFrame extends View {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private int borderMargin;
    private Paint borderPaint = new Paint();
    private int frameHeight;
    private Rect frameRect = new Rect();
    private int frameWidth;
    private Paint laserPaint = new Paint();
    private int laserY;
    private long previousFrameTime = System.currentTimeMillis();

    /* compiled from: BarcodeFrame.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BarcodeFrame(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public final Rect getFrameRect() {
        return this.frameRect;
    }

    public final void setFrameRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.frameRect = rect;
    }

    private final void init(Context context) {
        Paint paint = new Paint();
        this.borderPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.borderPaint.setStrokeWidth(5.0f);
        this.laserPaint.setStyle(Paint.Style.STROKE);
        this.laserPaint.setStrokeWidth(5.0f);
        this.borderMargin = context.getResources().getDimensionPixelSize(R$dimen.border_length);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.frameWidth = Math.max(100, Math.min(1200, getMeasuredWidth() - 80));
        this.frameHeight = Math.max(100, Math.min(600, getMeasuredHeight() - 80));
        this.frameRect.left = (getMeasuredWidth() / 2) - (this.frameWidth / 2);
        this.frameRect.right = (getMeasuredWidth() / 2) + (this.frameWidth / 2);
        this.frameRect.top = (getMeasuredHeight() / 2) - (this.frameHeight / 2);
        this.frameRect.bottom = (getMeasuredHeight() / 2) + (this.frameHeight / 2);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        drawBorder(canvas);
        drawLaser(canvas, System.currentTimeMillis() - this.previousFrameTime);
        this.previousFrameTime = System.currentTimeMillis();
        invalidate(this.frameRect);
    }

    private final void drawBorder(Canvas canvas) {
        Rect rect = this.frameRect;
        int i = rect.left;
        int i2 = rect.top;
        canvas.drawLine((float) i, (float) i2, (float) i, (float) (i2 + this.borderMargin), this.borderPaint);
        Rect rect2 = this.frameRect;
        int i3 = rect2.left;
        int i4 = rect2.top;
        Canvas canvas2 = canvas;
        canvas2.drawLine((float) i3, (float) i4, (float) (i3 + this.borderMargin), (float) i4, this.borderPaint);
        Rect rect3 = this.frameRect;
        int i5 = rect3.left;
        int i6 = rect3.bottom;
        canvas2.drawLine((float) i5, (float) i6, (float) i5, (float) (i6 - this.borderMargin), this.borderPaint);
        Rect rect4 = this.frameRect;
        int i7 = rect4.left;
        int i8 = rect4.bottom;
        canvas.drawLine((float) i7, (float) i8, (float) (i7 + this.borderMargin), (float) i8, this.borderPaint);
        Rect rect5 = this.frameRect;
        int i9 = rect5.right;
        int i10 = rect5.top;
        Canvas canvas3 = canvas;
        canvas3.drawLine((float) i9, (float) i10, (float) (i9 - this.borderMargin), (float) i10, this.borderPaint);
        Rect rect6 = this.frameRect;
        int i11 = rect6.right;
        int i12 = rect6.top;
        canvas3.drawLine((float) i11, (float) i12, (float) i11, (float) (i12 + this.borderMargin), this.borderPaint);
        Rect rect7 = this.frameRect;
        int i13 = rect7.right;
        int i14 = rect7.bottom;
        canvas3.drawLine((float) i13, (float) i14, (float) i13, (float) (i14 - this.borderMargin), this.borderPaint);
        Rect rect8 = this.frameRect;
        int i15 = rect8.right;
        int i16 = rect8.bottom;
        canvas.drawLine((float) i15, (float) i16, (float) (i15 - this.borderMargin), (float) i16, this.borderPaint);
    }

    private final void drawLaser(Canvas canvas, long j) {
        int i = this.laserY;
        Rect rect = this.frameRect;
        if (i > rect.bottom || i < rect.top) {
            this.laserY = rect.top;
        }
        float f = (float) (rect.left + 5);
        int i2 = this.laserY;
        canvas.drawLine(f, (float) i2, (float) (rect.right - 5), (float) i2, this.laserPaint);
        this.laserY += (int) (j / ((long) 4));
    }

    public final void setFrameColor(int i) {
        this.borderPaint.setColor(i);
    }

    public final void setLaserColor(int i) {
        this.laserPaint.setColor(i);
    }
}
