package com.reactnativenavigation.views.element;

import com.reactnativenavigation.options.ElementTransitions;
import com.reactnativenavigation.options.SharedElements;
import com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TransitionSetCreator.kt */
public final class TransitionSetCreator {
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00a8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object create(com.reactnativenavigation.options.LayoutAnimation r8, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r9, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController<?> r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.reactnativenavigation.views.element.TransitionSetCreator$create$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.reactnativenavigation.views.element.TransitionSetCreator$create$1 r0 = (com.reactnativenavigation.views.element.TransitionSetCreator$create$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.reactnativenavigation.views.element.TransitionSetCreator$create$1 r0 = new com.reactnativenavigation.views.element.TransitionSetCreator$create$1
            r0.<init>(r7, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x005d
            if (r2 == r4) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r8 = r0.L$1
            com.reactnativenavigation.views.element.TransitionSet r8 = (com.reactnativenavigation.views.element.TransitionSet) r8
            java.lang.Object r9 = r0.L$0
            com.reactnativenavigation.views.element.TransitionSet r9 = (com.reactnativenavigation.views.element.TransitionSet) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x00ab
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003d:
            java.lang.Object r8 = r0.L$6
            com.reactnativenavigation.views.element.TransitionSet r8 = (com.reactnativenavigation.views.element.TransitionSet) r8
            java.lang.Object r9 = r0.L$5
            com.reactnativenavigation.views.element.TransitionSet r9 = (com.reactnativenavigation.views.element.TransitionSet) r9
            java.lang.Object r10 = r0.L$4
            com.reactnativenavigation.views.element.TransitionSet r10 = (com.reactnativenavigation.views.element.TransitionSet) r10
            java.lang.Object r2 = r0.L$3
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController r2 = (com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController) r2
            java.lang.Object r4 = r0.L$2
            com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController r4 = (com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController) r4
            java.lang.Object r5 = r0.L$1
            com.reactnativenavigation.options.LayoutAnimation r5 = (com.reactnativenavigation.options.LayoutAnimation) r5
            java.lang.Object r6 = r0.L$0
            com.reactnativenavigation.views.element.TransitionSetCreator r6 = (com.reactnativenavigation.views.element.TransitionSetCreator) r6
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x0088
        L_0x005d:
            kotlin.ResultKt.throwOnFailure(r11)
            com.reactnativenavigation.views.element.TransitionSet r11 = new com.reactnativenavigation.views.element.TransitionSet
            r11.<init>()
            com.reactnativenavigation.options.SharedElements r2 = r8.getSharedElements()
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.L$4 = r11
            r0.L$5 = r11
            r0.L$6 = r11
            r0.label = r4
            java.lang.Object r2 = r7.createSharedElementTransitions(r9, r10, r2, r0)
            if (r2 != r1) goto L_0x0080
            return r1
        L_0x0080:
            r6 = r7
            r5 = r8
            r4 = r9
            r8 = r11
            r9 = r8
            r11 = r2
            r2 = r10
            r10 = r9
        L_0x0088:
            java.util.List r11 = (java.util.List) r11
            r8.addAll(r11)
            com.reactnativenavigation.options.ElementTransitions r8 = r5.getElementTransitions()
            r0.L$0 = r10
            r0.L$1 = r9
            r11 = 0
            r0.L$2 = r11
            r0.L$3 = r11
            r0.L$4 = r11
            r0.L$5 = r11
            r0.L$6 = r11
            r0.label = r3
            java.lang.Object r11 = r6.createElementTransitions(r4, r2, r8, r0)
            if (r11 != r1) goto L_0x00a9
            return r1
        L_0x00a9:
            r8 = r9
            r9 = r10
        L_0x00ab:
            java.util.List r11 = (java.util.List) r11
            r8.addAll(r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativenavigation.views.element.TransitionSetCreator.create(com.reactnativenavigation.options.LayoutAnimation, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, com.reactnativenavigation.viewcontrollers.viewcontroller.ViewController, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final Object createSharedElementTransitions(ViewController<?> viewController, ViewController<?> viewController2, SharedElements sharedElements, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new TransitionSetCreator$createSharedElementTransitions$2(sharedElements, viewController2, viewController, (Continuation) null), continuation);
    }

    /* access modifiers changed from: private */
    public final Object createElementTransitions(ViewController<?> viewController, ViewController<?> viewController2, ElementTransitions elementTransitions, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new TransitionSetCreator$createElementTransitions$2(elementTransitions, viewController, viewController2, (Continuation) null), continuation);
    }
}
