package com.facebook.react.views.view;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactViewManagerWrapper.kt */
public final class ReactViewReturnTypeException extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReactViewReturnTypeException(String str, Throwable th) {
        super(str, th);
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(th, "e");
    }
}
