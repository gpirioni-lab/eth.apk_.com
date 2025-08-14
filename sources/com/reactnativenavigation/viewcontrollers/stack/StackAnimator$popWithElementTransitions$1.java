package com.reactnativenavigation.viewcontrollers.stack;

import android.animation.AnimatorSet;
import com.reactnativenavigation.options.Options;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.reactnativenavigation.viewcontrollers.stack.StackAnimator", f = "StackAnimator.kt", l = {129}, m = "popWithElementTransitions")
/* compiled from: StackAnimator.kt */
final class StackAnimator$popWithElementTransitions$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StackAnimator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StackAnimator$popWithElementTransitions$1(StackAnimator stackAnimator, Continuation continuation) {
        super(continuation);
        this.this$0 = stackAnimator;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.popWithElementTransitions((ViewController<?>) null, (ViewController<?>) null, (Options) null, (AnimatorSet) null, this);
    }
}
