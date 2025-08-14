package com.swmansion.gesturehandler.core;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureHandlerOrchestrator.kt */
final class GestureHandlerOrchestrator$activateNativeHandlersForView$1$1 extends Lambda implements Function0 {
    final /* synthetic */ GestureHandler $it;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GestureHandlerOrchestrator$activateNativeHandlersForView$1$1(GestureHandler gestureHandler) {
        super(0);
        this.$it = gestureHandler;
    }

    public final void invoke() {
        this.$it.begin();
        this.$it.activate();
        this.$it.end();
    }
}
