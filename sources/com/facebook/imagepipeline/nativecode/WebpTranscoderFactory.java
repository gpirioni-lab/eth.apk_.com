package com.facebook.imagepipeline.nativecode;

import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0;

public abstract class WebpTranscoderFactory {
    public static boolean sWebpTranscoderPresent = false;

    public static WebpTranscoder getWebpTranscoder() {
        return null;
    }

    static {
        try {
            MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(Class.forName("com.facebook.imagepipeline.nativecode.WebpTranscoderImpl").newInstance());
            sWebpTranscoderPresent = true;
        } catch (Throwable unused) {
            sWebpTranscoderPresent = false;
        }
    }
}
