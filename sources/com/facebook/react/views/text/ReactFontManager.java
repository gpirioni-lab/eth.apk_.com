package com.facebook.react.views.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;

public class ReactFontManager {
    private static ReactFontManager sReactFontManagerInstance;
    private final com.facebook.react.common.assets.ReactFontManager mDelegate;

    private ReactFontManager(com.facebook.react.common.assets.ReactFontManager reactFontManager) {
        this.mDelegate = reactFontManager;
    }

    public static ReactFontManager getInstance() {
        if (sReactFontManagerInstance == null) {
            sReactFontManagerInstance = new ReactFontManager(com.facebook.react.common.assets.ReactFontManager.getInstance());
        }
        return sReactFontManagerInstance;
    }

    public Typeface getTypeface(String str, int i, AssetManager assetManager) {
        return this.mDelegate.getTypeface(str, i, assetManager);
    }

    public Typeface getTypeface(String str, int i, int i2, AssetManager assetManager) {
        return this.mDelegate.getTypeface(str, i, i2, assetManager);
    }
}
