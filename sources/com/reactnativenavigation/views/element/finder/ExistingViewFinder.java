package com.reactnativenavigation.views.element.finder;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.view.OneShotPreDrawListener;
import com.facebook.drawee.generic.RootDrawable;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExistingViewFinder.kt */
public final class ExistingViewFinder implements ViewFinder {
    /* JADX WARNING: type inference failed for: r3v0, types: [com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object find(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r3, java.lang.String r4, kotlin.coroutines.Continuation r5) {
        /*
            r2 = this;
            kotlin.coroutines.SafeContinuation r0 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r0.<init>(r1)
            android.view.ViewGroup r3 = r3.getView()
            android.view.View r3 = com.facebook.react.uimanager.util.ReactFindViewUtil.findView(r3, r4)
            if (r3 != 0) goto L_0x001c
            r3 = 0
            java.lang.Object r3 = kotlin.Result.m517constructorimpl(r3)
            r0.resumeWith(r3)
            goto L_0x0037
        L_0x001c:
            boolean r4 = r3 instanceof android.widget.ImageView
            if (r4 == 0) goto L_0x0030
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            boolean r4 = r2.hasMeasuredDrawable(r3)
            if (r4 == 0) goto L_0x002c
            r2.resume(r3, r0)
            goto L_0x0037
        L_0x002c:
            r2.resumeOnImageLoad(r3, r0)
            goto L_0x0037
        L_0x0030:
            java.lang.Object r3 = kotlin.Result.m517constructorimpl(r3)
            r0.resumeWith(r3)
        L_0x0037:
            java.lang.Object r3 = r0.getOrThrow()
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L_0x0044
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L_0x0044:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.views.element.finder.ExistingViewFinder.find(com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void resume(ImageView imageView, Continuation continuation) {
        if (imageView.getDrawable() instanceof RootDrawable) {
            imageView.post(new ExistingViewFinder$$ExternalSyntheticLambda0(continuation, imageView));
        } else {
            continuation.resumeWith(Result.m517constructorimpl(imageView));
        }
    }

    /* access modifiers changed from: private */
    public static final void resume$lambda$1(Continuation continuation, ImageView imageView) {
        Intrinsics.checkNotNullParameter(continuation, "$cont");
        Intrinsics.checkNotNullParameter(imageView, "$view");
        continuation.resumeWith(Result.m517constructorimpl(imageView));
    }

    /* access modifiers changed from: private */
    public final boolean hasMeasuredDrawable(ImageView imageView) {
        if (imageView.getDrawable() instanceof RootDrawable) {
            return true;
        }
        return checkIfFastImageIsMeasured(imageView);
    }

    private final boolean checkIfFastImageIsMeasured(ImageView imageView) {
        Drawable drawable = imageView.getDrawable();
        return (drawable == null || drawable.getIntrinsicWidth() == -1 || drawable.getIntrinsicHeight() == -1 || !isImageScaledToFit(drawable, imageView)) ? false : true;
    }

    private final boolean isImageScaledToFit(Drawable drawable, ImageView imageView) {
        return Math.min(((float) imageView.getWidth()) / ((float) drawable.getIntrinsicWidth()), ((float) imageView.getHeight()) / ((float) drawable.getIntrinsicHeight())) >= 1.0f;
    }

    /* access modifiers changed from: private */
    public final void resumeOnImageLoad(ImageView imageView, Continuation continuation) {
        Intrinsics.checkNotNullExpressionValue(OneShotPreDrawListener.add(imageView, new ExistingViewFinder$resumeOnImageLoad$$inlined$doOnPreDraw$1(imageView, this, imageView, continuation)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
    }
}
