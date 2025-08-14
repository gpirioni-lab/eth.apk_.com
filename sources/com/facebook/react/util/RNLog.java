package com.facebook.react.util;

import com.facebook.common.logging.FLog;

public abstract class RNLog {
    public static void e(String str) {
        FLog.e("ReactNative", str);
    }
}
