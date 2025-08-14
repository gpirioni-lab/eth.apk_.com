package com.facebook.imagepipeline.nativecode;

import android.content.Context;
import com.facebook.common.internal.DoNotStrip;
import com.facebook.soloader.SoLoader;

@DoNotStrip
public class NativeCodeInitializer {
    @DoNotStrip
    public static void init(Context context) {
        SoLoader.init(context, 0);
    }
}
