package com.facebook.fresco.ui.common;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: VisibilityState.kt */
public enum VisibilityState {
    UNKNOWN(-1),
    VISIBLE(1),
    INVISIBLE(2);
    
    public static final Companion Companion = null;
    /* access modifiers changed from: private */
    public static final VisibilityState[] VALUES = null;
    private final int value;

    private VisibilityState(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        Companion = new Companion((DefaultConstructorMarker) null);
        VALUES = values();
    }

    /* compiled from: VisibilityState.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VisibilityState fromInt(int i) {
            for (VisibilityState visibilityState : VisibilityState.VALUES) {
                if (visibilityState.getValue() == i) {
                    return visibilityState;
                }
            }
            return null;
        }
    }
}
