package com.rncamerakit;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CKCamera.kt */
public final class RectOverlay extends View {
    private final Paint paint;
    private final List rectBounds = new ArrayList();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RectOverlay(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(ContextCompat.getColor(context, 17170452));
        paint2.setStrokeWidth(5.0f);
        this.paint = paint2;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        for (RectF drawRect : this.rectBounds) {
            canvas.drawRect(drawRect, this.paint);
        }
    }

    public final void drawRectBounds(List list) {
        Intrinsics.checkNotNullParameter(list, "rectBounds");
        this.rectBounds.clear();
        this.rectBounds.addAll(list);
        invalidate();
        postDelayed(new RectOverlay$$ExternalSyntheticLambda0(this), 1000);
    }

    /* access modifiers changed from: private */
    public static final void drawRectBounds$lambda$2(RectOverlay rectOverlay) {
        Intrinsics.checkNotNullParameter(rectOverlay, "this$0");
        rectOverlay.rectBounds.clear();
        rectOverlay.invalidate();
    }
}
