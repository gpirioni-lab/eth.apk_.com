package com.reactnativenavigation.views.bottomtabs;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShadowLayout.kt */
public class ShadowLayout extends FrameLayout {
    private Bitmap bitmap;
    private final Rect bounds = new Rect();
    private boolean invalidateShadow = true;
    private boolean isShadowed;
    private final Canvas mainCanvas = new Canvas();
    private final Paint paint;
    private int shadowAlpha;
    private float shadowAngle;
    private int shadowColor;
    private float shadowDistance;
    private float shadowDx;
    private float shadowDy;
    private float shadowRadius;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShadowLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint2 = new Paint(1);
        paint2.setDither(true);
        paint2.setFilterBitmap(true);
        this.paint = paint2;
        super.setWillNotDraw(false);
        super.setLayerType(2, paint2);
    }

    public final float getShadowDx() {
        return this.shadowDx;
    }

    public final float getShadowDy() {
        return this.shadowDy;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap2 = this.bitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.bitmap = null;
    }

    public final boolean isShadowed() {
        return this.isShadowed;
    }

    public final void setShadowed(boolean z) {
        this.isShadowed = z;
        updatePadding();
        postInvalidate();
    }

    public final float getShadowDistance() {
        return this.shadowDistance;
    }

    public final void setShadowDistance(float f) {
        this.shadowDistance = f;
        resetShadow();
    }

    public final float getShadowAngle() {
        return this.shadowAngle;
    }

    public final void setShadowAngle(float f) {
        this.shadowAngle = RangesKt___RangesKt.coerceAtLeast(0.0f, RangesKt___RangesKt.coerceAtMost(f, 360.0f));
        resetShadow();
    }

    public float getShadowRadius() {
        return this.shadowRadius;
    }

    public void setShadowRadius(float f) {
        this.shadowRadius = RangesKt___RangesKt.coerceAtLeast(0.1f, f);
        this.paint.setMaskFilter(new BlurMaskFilter(this.shadowRadius, BlurMaskFilter.Blur.NORMAL));
        resetShadow();
    }

    public final int getShadowColor() {
        return this.shadowColor;
    }

    public final void setShadowColor(int i) {
        this.shadowColor = i;
        this.shadowAlpha = Color.alpha(i);
        resetShadow();
    }

    private final void resetShadow() {
        this.shadowDx = (float) (((double) this.shadowDistance) * Math.cos(((double) (this.shadowAngle / 180.0f)) * 3.141592653589793d));
        this.shadowDy = (float) (((double) this.shadowDistance) * Math.sin(((double) (this.shadowAngle / 180.0f)) * 3.141592653589793d));
        updatePadding();
        requestLayout();
    }

    private final void updatePadding() {
        setPadding(0, this.isShadowed ? (int) (this.shadowDistance + getShadowRadius()) : 0, 0, 0);
    }

    private final int adjustShadowAlpha(boolean z) {
        return Color.argb(z ? 255 : this.shadowAlpha, Color.red(this.shadowColor), Color.green(this.shadowColor), Color.blue(this.shadowColor));
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.bounds.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    public void requestLayout() {
        this.invalidateShadow = true;
        super.requestLayout();
    }

    /* access modifiers changed from: protected */
    public void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.isShadowed) {
            boolean z = true;
            if (this.invalidateShadow) {
                if (this.bounds.width() == 0 || this.bounds.height() == 0) {
                    this.bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(this.bounds.width(), this.bounds.height(), Bitmap.Config.ARGB_8888);
                    this.bitmap = createBitmap;
                    if (createBitmap != null) {
                        this.mainCanvas.setBitmap(createBitmap);
                        this.invalidateShadow = false;
                        super.dispatchDraw(this.mainCanvas);
                        Bitmap extractAlpha = createBitmap.extractAlpha();
                        Intrinsics.checkNotNullExpressionValue(extractAlpha, "extractAlpha(...)");
                        this.mainCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        this.paint.setColor(adjustShadowAlpha(false));
                        this.mainCanvas.drawBitmap(extractAlpha, this.shadowDx, this.shadowDy, this.paint);
                        extractAlpha.recycle();
                    }
                }
            }
            this.paint.setColor(adjustShadowAlpha(true));
            Bitmap bitmap2 = this.bitmap;
            if (bitmap2 != null) {
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    z = false;
                }
                if (z) {
                    Bitmap bitmap3 = this.bitmap;
                    Intrinsics.checkNotNull(bitmap3);
                    canvas.drawBitmap(bitmap3, 0.0f, 0.0f, this.paint);
                }
            }
        }
        super.dispatchDraw(canvas);
    }
}
