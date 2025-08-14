package com.swmansion.gesturehandler.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureHandlerOrchestrator.kt */
final class GestureHandlerOrchestrator$cleanupAwaitingHandlers$1 extends Lambda implements Function1 {
    public static final GestureHandlerOrchestrator$cleanupAwaitingHandlers$1 INSTANCE = new GestureHandlerOrchestrator$cleanupAwaitingHandlers$1();

    GestureHandlerOrchestrator$cleanupAwaitingHandlers$1() {
        super(1);
    }

    public final Boolean invoke(GestureHandler gestureHandler) {
        Intrinsics.checkNotNullParameter(gestureHandler, "it");
        return Boolean.valueOf(!gestureHandler.isAwaiting());
    }
}
