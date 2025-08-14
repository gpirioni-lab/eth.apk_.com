package com.reactnativenavigation.views.element;

import com.reactnativenavigation.options.LayoutAnimation;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.reactnativenavigation.views.element.TransitionSetCreator", f = "TransitionSetCreator.kt", l = {19, 20}, m = "create")
/* compiled from: TransitionSetCreator.kt */
final class TransitionSetCreator$create$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TransitionSetCreator this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransitionSetCreator$create$1(TransitionSetCreator transitionSetCreator, Continuation continuation) {
        super(continuation);
        this.this$0 = transitionSetCreator;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.create((LayoutAnimation) null, (ViewController<?>) null, (ViewController<?>) null, this);
    }
}
