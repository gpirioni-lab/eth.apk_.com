package com.swmansion.gesturehandler.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureHandlerOrchestrator.kt */
final class GestureHandlerOrchestrator$cleanupFinishedHandlers$2 extends Lambda implements Function1 {
    public static final GestureHandlerOrchestrator$cleanupFinishedHandlers$2 INSTANCE = new GestureHandlerOrchestrator$cleanupFinishedHandlers$2();

    GestureHandlerOrchestrator$cleanupFinishedHandlers$2() {
        super(1);
    }

    public final Boolean invoke(GestureHandler gestureHandler) {
        Intrinsics.checkNotNullParameter(gestureHandler, "it");
        return Boolean.valueOf(GestureHandlerOrchestrator.Companion.isFinished(gestureHandler.getState()) && !gestureHandler.isAwaiting());
    }
}
