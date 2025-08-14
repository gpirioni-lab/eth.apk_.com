package com.reactnativenavigation.utils;

import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: ViewController.kt */
public final class ViewControllerKt$awaitRender$2$1 implements Runnable {
    final /* synthetic */ Continuation $cont;
    final /* synthetic */ ViewController<?> $this_awaitRender;

    ViewControllerKt$awaitRender$2$1(ViewController<?> viewController, Continuation continuation) {
        this.$this_awaitRender = viewController;
        this.$cont = continuation;
    }

    public void run() {
        this.$this_awaitRender.removeOnAppearedListener(this);
        Continuation continuation = this.$cont;
        Result.Companion companion = Result.Companion;
        continuation.resumeWith(Result.m517constructorimpl(Unit.INSTANCE));
    }
}
