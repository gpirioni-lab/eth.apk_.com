package io.legere.pdfiumandroid;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: PdfPasswordException.kt */
public final class PdfPasswordException extends IOException {
    public PdfPasswordException() {
        this((String) null, 1, (DefaultConstructorMarker) null);
    }

    public PdfPasswordException(String str) {
        super(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PdfPasswordException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
