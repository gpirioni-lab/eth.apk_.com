package com.reactnativenavigation.utils;

import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IdFactory.kt */
public final class IdFactory {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static int count;
    /* access modifiers changed from: private */
    public static final HashMap<String, Integer> stringIdToIntId = new HashMap<>();

    /* compiled from: IdFactory.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int get(String str) {
            Intrinsics.checkNotNullParameter(str, "id");
            if (IdFactory.stringIdToIntId.containsKey(str)) {
                Object obj = IdFactory.stringIdToIntId.get(str);
                Intrinsics.checkNotNull(obj);
                Intrinsics.checkNotNull(obj);
                return ((Number) obj).intValue();
            }
            IdFactory.count = IdFactory.count + 1;
            int access$getCount$cp = IdFactory.count;
            IdFactory.stringIdToIntId.put(str, Integer.valueOf(IdFactory.count));
            return access$getCount$cp;
        }
    }
}
