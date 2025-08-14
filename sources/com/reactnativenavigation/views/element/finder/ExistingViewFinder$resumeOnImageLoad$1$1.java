package com.reactnativenavigation.views.element.finder;

import android.widget.ImageView;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* compiled from: ExistingViewFinder.kt */
final class ExistingViewFinder$resumeOnImageLoad$1$1 implements Runnable {
    final /* synthetic */ Continuation $cont;
    final /* synthetic */ ImageView $view;

    ExistingViewFinder$resumeOnImageLoad$1$1(Continuation continuation, ImageView imageView) {
        this.$cont = continuation;
        this.$view = imageView;
    }

    public final void run() {
        Continuation continuation = this.$cont;
        Result.Companion companion = Result.Companion;
        continuation.resumeWith(Result.m517constructorimpl(this.$view));
    }
}
