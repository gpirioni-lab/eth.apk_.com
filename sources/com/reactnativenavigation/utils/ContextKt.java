package com.reactnativenavigation.utils;

import android.content.Context;
import android.content.res.Configuration;
import com.facebook.react.ReactApplication;
import com.reactnativenavigation.NavigationApplication;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Context.kt */
public final class ContextKt {
    public static final boolean isDebug(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        return ((ReactApplication) applicationContext).getReactNativeHost().getUseDeveloperSupport();
    }

    public static final boolean isDarkMode() {
        NavigationApplication navigationApplication = NavigationApplication.instance;
        Intrinsics.checkNotNullExpressionValue(navigationApplication, "instance");
        return isDarkMode((Context) navigationApplication);
    }

    public static final boolean isDarkMode(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean isDarkMode(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "<this>");
        return (configuration.uiMode & 48) == 32;
    }
}
