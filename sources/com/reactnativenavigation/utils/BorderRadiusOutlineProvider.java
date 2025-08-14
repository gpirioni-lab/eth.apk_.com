package com.reactnativenavigation.utils;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BorderRadiusOutlineProvider.kt */
public final class BorderRadiusOutlineProvider extends ViewOutlineProvider {
    private final ImageView image;
    private float radius;

    public BorderRadiusOutlineProvider(ImageView imageView, float f) {
        Intrinsics.checkNotNullParameter(imageView, "image");
        this.image = imageView;
        this.radius = f;
    }

    public final float getRadius() {
        return this.radius;
    }

    public void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        Rect clipBounds = this.image.getClipBounds();
        int width = clipBounds != null ? clipBounds.width() : this.image.getWidth();
        Rect clipBounds2 = this.image.getClipBounds();
        outline.setRoundRect(0, 0, width, clipBounds2 != null ? clipBounds2.height() : this.image.getHeight(), this.radius);
    }

    public final void updateRadius(float f) {
        this.radius = f;
        this.image.invalidateOutline();
    }
}
