package com.facebook.imagepipeline.common;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Priority.kt */
public enum Priority {
    LOW,
    MEDIUM,
    HIGH;
    
    public static final Companion Companion = null;

    public static final Priority getHigherPriority(Priority priority, Priority priority2) {
        return Companion.getHigherPriority(priority, priority2);
    }

    static {
        Companion = new Companion((DefaultConstructorMarker) null);
    }

    /* compiled from: Priority.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Priority getHigherPriority(Priority priority, Priority priority2) {
            Intrinsics.checkNotNullParameter(priority, "priority1");
            Intrinsics.checkNotNullParameter(priority2, "priority2");
            return priority.ordinal() > priority2.ordinal() ? priority : priority2;
        }
    }
}
