package com.reactnativenavigation.views.element.finder;

import android.view.View;
import android.widget.ImageView;
import kotlin.coroutines.Continuation;

/* compiled from: View.kt */
public final class ExistingViewFinder$resumeOnImageLoad$$inlined$doOnPreDraw$1 implements Runnable {
    final /* synthetic */ Continuation $cont$inlined;
    final /* synthetic */ View $this_doOnPreDraw;
    final /* synthetic */ ImageView $view$inlined;
    final /* synthetic */ ExistingViewFinder this$0;

    public ExistingViewFinder$resumeOnImageLoad$$inlined$doOnPreDraw$1(View view, ExistingViewFinder existingViewFinder, ImageView imageView, Continuation continuation) {
        this.$this_doOnPreDraw = view;
        this.this$0 = existingViewFinder;
        this.$view$inlined = imageView;
        this.$cont$inlined = continuation;
    }

    public final void run() {
        if (this.this$0.hasMeasuredDrawable(this.$view$inlined)) {
            ImageView imageView = this.$view$inlined;
            imageView.post(new ExistingViewFinder$resumeOnImageLoad$1$1(this.$cont$inlined, imageView));
            return;
        }
        this.this$0.resumeOnImageLoad(this.$view$inlined, this.$cont$inlined);
    }
}
