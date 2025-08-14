package com.facebook.imageutils;

import androidx.core.util.Pools$SynchronizedPool;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapUtil.kt */
final class BitmapUtil$DECODE_BUFFERS$2 extends Lambda implements Function0 {
    public static final BitmapUtil$DECODE_BUFFERS$2 INSTANCE = new BitmapUtil$DECODE_BUFFERS$2();

    BitmapUtil$DECODE_BUFFERS$2() {
        super(0);
    }

    public final Pools$SynchronizedPool invoke() {
        return new Pools$SynchronizedPool(12);
    }
}
