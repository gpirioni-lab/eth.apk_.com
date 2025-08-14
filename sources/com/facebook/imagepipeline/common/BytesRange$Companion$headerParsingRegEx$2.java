package com.facebook.imagepipeline.common;

import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BytesRange.kt */
final class BytesRange$Companion$headerParsingRegEx$2 extends Lambda implements Function0 {
    public static final BytesRange$Companion$headerParsingRegEx$2 INSTANCE = new BytesRange$Companion$headerParsingRegEx$2();

    BytesRange$Companion$headerParsingRegEx$2() {
        super(0);
    }

    public final Pattern invoke() {
        return Pattern.compile("[-/ ]");
    }
}
