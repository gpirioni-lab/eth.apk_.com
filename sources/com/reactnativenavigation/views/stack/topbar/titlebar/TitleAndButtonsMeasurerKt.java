package com.reactnativenavigation.views.stack.topbar.titlebar;

import android.content.res.Resources;
import android.view.View;
import com.reactnativenavigation.utils.UiUtils;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: TitleAndButtonsMeasurer.kt */
public final class TitleAndButtonsMeasurerKt {
    public static final float DEFAULT_LEFT_MARGIN_DP = 16.0f;
    private static final int DEFAULT_LEFT_MARGIN_PX = ((int) UiUtils.dpToPx(Resources.getSystem().getDisplayMetrics(), 16.0f));

    public static final int getDEFAULT_LEFT_MARGIN_PX() {
        return DEFAULT_LEFT_MARGIN_PX;
    }

    public static final int makeTitleAtMostWidthMeasureSpec(int i, int i2, int i3, boolean z) {
        if (z) {
            return View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(((i - i2) - i3) - (DEFAULT_LEFT_MARGIN_PX * 2), Integer.MIN_VALUE);
    }

    public static final Pair resolveVerticalTitleBoundsLimit(int i, int i2) {
        float f = ((float) i) / 2.0f;
        float f2 = ((float) i2) / 2.0f;
        return TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(f - f2)), Integer.valueOf(MathKt__MathJVMKt.roundToInt(f + f2)));
    }

    public static final Pair resolveHorizontalTitleBoundsLimit(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = z2 ? i4 : i3;
        if (!z2) {
            i3 = i4;
        }
        int i10 = i - i3;
        if (!z) {
            if (z2) {
                int i11 = DEFAULT_LEFT_MARGIN_PX;
                i7 = Math.max(i9 + i11, i10 - i11);
                i8 = Math.max(i9 + i11, (i7 - i2) - i11);
            } else {
                int i12 = DEFAULT_LEFT_MARGIN_PX;
                int min = Math.min(i9 + i12, i - i12);
                i7 = Math.min(i10 - i12, i2 + min + i12);
                i8 = min;
            }
            i5 = Math.max(0, i8);
            i6 = Math.min(i, i7);
        } else if (i2 >= (i - i9) - i3) {
            return TuplesKt.to(Integer.valueOf(i9), Integer.valueOf(i10));
        } else {
            i5 = Math.max((i / 2) - (i2 / 2), 0);
            i6 = Math.min(i2 + i5, i);
            int max = Math.max(Math.max(i9 - i5, 0), Math.max(i6 - i10, 0));
            if (max > 0) {
                i5 += max;
                i6 -= max;
            }
        }
        return TuplesKt.to(Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static final Pair resolveLeftButtonsBounds(int i, int i2, boolean z) {
        if (z) {
            return TuplesKt.to(Integer.valueOf(Math.max(0, i - i2)), Integer.valueOf(i));
        }
        return TuplesKt.to(0, Integer.valueOf(Math.min(i2, i)));
    }

    public static final Pair resolveRightButtonsBounds(int i, int i2, boolean z) {
        return resolveLeftButtonsBounds(i, i2, !z);
    }
}
