package io.legere.pdfiumandroid.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Config.kt */
public enum AlreadyClosedBehavior {
    EXCEPTION,
    IGNORE;

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    static {
        AlreadyClosedBehavior[] $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
