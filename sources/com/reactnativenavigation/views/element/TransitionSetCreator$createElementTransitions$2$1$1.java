package com.reactnativenavigation.views.element;

import com.reactnativenavigation.options.ElementTransitionOptions;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.reactnativenavigation.views.element.TransitionSetCreator$createElementTransitions$2$1$1", f = "TransitionSetCreator.kt", l = {50, 54}, m = "invokeSuspend")
/* compiled from: TransitionSetCreator.kt */
final class TransitionSetCreator$createElementTransitions$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ViewController<?> $fromScreen;
    final /* synthetic */ ElementTransitionOptions $it;
    final /* synthetic */ ViewController<?> $toScreen;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransitionSetCreator$createElementTransitions$2$1$1(ElementTransitionOptions elementTransitionOptions, ViewController<?> viewController, ViewController<?> viewController2, Continuation continuation) {
        super(2, continuation);
        this.$it = elementTransitionOptions;
        this.$fromScreen = viewController;
        this.$toScreen = viewController2;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        TransitionSetCreator$createElementTransitions$2$1$1 transitionSetCreator$createElementTransitions$2$1$1 = new TransitionSetCreator$createElementTransitions$2$1$1(this.$it, this.$fromScreen, this.$toScreen, continuation);
        transitionSetCreator$createElementTransitions$2$1$1.L$0 = obj;
        return transitionSetCreator$createElementTransitions$2$1$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TransitionSetCreator$createElementTransitions$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x002e
            if (r1 == r3) goto L_0x0022
            if (r1 != r2) goto L_0x001a
            java.lang.Object r0 = r7.L$1
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController r0 = (com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController) r0
            java.lang.Object r1 = r7.L$0
            com.reactnativenavigation.views.element.ElementTransition r1 = (com.reactnativenavigation.views.element.ElementTransition) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x007b
        L_0x001a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0022:
            java.lang.Object r1 = r7.L$1
            com.reactnativenavigation.views.element.ElementTransition r1 = (com.reactnativenavigation.views.element.ElementTransition) r1
            java.lang.Object r3 = r7.L$0
            kotlinx.coroutines.CoroutineScope r3 = (kotlinx.coroutines.CoroutineScope) r3
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0054
        L_0x002e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            com.reactnativenavigation.views.element.ElementTransition r1 = new com.reactnativenavigation.views.element.ElementTransition
            com.reactnativenavigation.options.ElementTransitionOptions r4 = r7.$it
            r1.<init>(r4)
            com.reactnativenavigation.views.element.finder.ExistingViewFinder r4 = new com.reactnativenavigation.views.element.finder.ExistingViewFinder
            r4.<init>()
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r5 = r7.$fromScreen
            java.lang.String r6 = r1.getId()
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r4.find(r5, r6, r7)
            if (r8 != r0) goto L_0x0054
            return r0
        L_0x0054:
            android.view.View r8 = (android.view.View) r8
            if (r8 == 0) goto L_0x0061
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r0 = r7.$fromScreen
            r1.setView(r8)
            r1.setViewController(r0)
            goto L_0x0085
        L_0x0061:
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r8 = r7.$toScreen
            com.reactnativenavigation.views.element.finder.ExistingViewFinder r3 = new com.reactnativenavigation.views.element.finder.ExistingViewFinder
            r3.<init>()
            java.lang.String r4 = r1.getId()
            r7.L$0 = r1
            r7.L$1 = r8
            r7.label = r2
            java.lang.Object r2 = r3.find(r8, r4, r7)
            if (r2 != r0) goto L_0x0079
            return r0
        L_0x0079:
            r0 = r8
            r8 = r2
        L_0x007b:
            android.view.View r8 = (android.view.View) r8
            if (r8 == 0) goto L_0x0085
            r1.setView(r8)
            r1.setViewController(r0)
        L_0x0085:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.views.element.TransitionSetCreator$createElementTransitions$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
