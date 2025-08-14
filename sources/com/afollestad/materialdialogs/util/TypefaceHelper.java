package com.afollestad.materialdialogs.util;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.SimpleArrayMap;

public abstract class TypefaceHelper {
    private static final SimpleArrayMap cache = new SimpleArrayMap();

    public static Typeface get(Context context, String str) {
        SimpleArrayMap simpleArrayMap = cache;
        synchronized (simpleArrayMap) {
            if (!simpleArrayMap.containsKey(str)) {
                try {
                    Typeface createFromAsset = Typeface.createFromAsset(context.getAssets(), String.format("fonts/%s", new Object[]{str}));
                    simpleArrayMap.put(str, createFromAsset);
                    return createFromAsset;
                } catch (RuntimeException unused) {
                    return null;
                }
            } else {
                Typeface typeface = (Typeface) simpleArrayMap.get(str);
                return typeface;
            }
        }
    }
}
