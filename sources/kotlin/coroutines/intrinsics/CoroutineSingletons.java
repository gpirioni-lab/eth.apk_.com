package kotlin.coroutines.intrinsics;

import kotlin.enums.EnumEntriesKt;

/* compiled from: Intrinsics.kt */
public enum CoroutineSingletons {
    COROUTINE_SUSPENDED,
    UNDECIDED,
    RESUMED;

    static {
        CoroutineSingletons[] $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
