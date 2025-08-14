package com.facebook.react.views.common;

import android.content.Context;
import android.content.ContextWrapper;

public abstract class ContextUtils {
    public static Object findContextOfType(Context context, Class cls) {
        Context baseContext;
        while (!cls.isInstance(context)) {
            if (!(context instanceof ContextWrapper) || context == (baseContext = ((ContextWrapper) context).getBaseContext())) {
                return null;
            }
            context = baseContext;
        }
        return context;
    }
}
