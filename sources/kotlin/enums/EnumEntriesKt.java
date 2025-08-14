package kotlin.enums;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnumEntries.kt */
public abstract class EnumEntriesKt {
    public static final EnumEntries enumEntries(Enum[] enumArr) {
        Intrinsics.checkNotNullParameter(enumArr, "entries");
        return new EnumEntriesList(enumArr);
    }
}
