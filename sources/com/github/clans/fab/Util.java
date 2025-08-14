package com.github.clans.fab;

import android.content.Context;

abstract class Util {
    static boolean hasJellyBean() {
        return true;
    }

    static boolean hasLollipop() {
        return true;
    }

    static int dpToPx(Context context, float f) {
        return Math.round(f * context.getResources().getDisplayMetrics().density);
    }
}
