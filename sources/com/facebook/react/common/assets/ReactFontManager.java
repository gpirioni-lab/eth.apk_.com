package com.facebook.react.common.assets;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.Map;

public class ReactFontManager {
    private static final String[] EXTENSIONS = {"", "_bold", "_italic", "_bold_italic"};
    private static final String[] FILE_EXTENSIONS = {".ttf", ".otf"};
    private static ReactFontManager sReactFontManagerInstance;
    private final Map mCustomTypefaceCache = new HashMap();
    private final Map mFontCache = new HashMap();

    private ReactFontManager() {
    }

    public static ReactFontManager getInstance() {
        if (sReactFontManagerInstance == null) {
            sReactFontManagerInstance = new ReactFontManager();
        }
        return sReactFontManagerInstance;
    }

    public Typeface getTypeface(String str, int i, AssetManager assetManager) {
        return getTypeface(str, new TypefaceStyle(i), assetManager);
    }

    public Typeface getTypeface(String str, int i, int i2, AssetManager assetManager) {
        return getTypeface(str, new TypefaceStyle(i, i2), assetManager);
    }

    public Typeface getTypeface(String str, TypefaceStyle typefaceStyle, AssetManager assetManager) {
        if (this.mCustomTypefaceCache.containsKey(str)) {
            return typefaceStyle.apply((Typeface) this.mCustomTypefaceCache.get(str));
        }
        AssetFontFamily assetFontFamily = (AssetFontFamily) this.mFontCache.get(str);
        if (assetFontFamily == null) {
            assetFontFamily = new AssetFontFamily();
            this.mFontCache.put(str, assetFontFamily);
        }
        int nearestStyle = typefaceStyle.getNearestStyle();
        Typeface typefaceForStyle = assetFontFamily.getTypefaceForStyle(nearestStyle);
        if (typefaceForStyle != null) {
            return typefaceForStyle;
        }
        Typeface createAssetTypeface = createAssetTypeface(str, nearestStyle, assetManager);
        assetFontFamily.setTypefaceForStyle(nearestStyle, createAssetTypeface);
        return createAssetTypeface;
    }

    private static Typeface createAssetTypeface(String str, int i, AssetManager assetManager) {
        String str2 = EXTENSIONS[i];
        String[] strArr = FILE_EXTENSIONS;
        int length = strArr.length;
        int i2 = 0;
        while (i2 < length) {
            String str3 = strArr[i2];
            try {
                return Typeface.createFromAsset(assetManager, "fonts/" + str + str2 + str3);
            } catch (RuntimeException unused) {
                i2++;
            }
        }
        return Typeface.create(str, i);
    }

    public static class TypefaceStyle {
        private final boolean mItalic;
        private final int mWeight;

        public TypefaceStyle(int i) {
            boolean z = false;
            i = i == -1 ? 0 : i;
            this.mItalic = (i & 2) != 0 ? true : z;
            this.mWeight = (i & 1) != 0 ? 700 : 400;
        }

        public TypefaceStyle(int i, int i2) {
            boolean z = false;
            i = i == -1 ? 0 : i;
            this.mItalic = (i & 2) != 0 ? true : z;
            this.mWeight = i2 == -1 ? (i & 1) != 0 ? 700 : 400 : i2;
        }

        public int getNearestStyle() {
            return this.mWeight < 700 ? this.mItalic ? 2 : 0 : this.mItalic ? 3 : 1;
        }

        public Typeface apply(Typeface typeface) {
            if (Build.VERSION.SDK_INT < 28) {
                return Typeface.create(typeface, getNearestStyle());
            }
            return Typeface.create(typeface, this.mWeight, this.mItalic);
        }
    }

    private static class AssetFontFamily {
        private SparseArray mTypefaceSparseArray;

        private AssetFontFamily() {
            this.mTypefaceSparseArray = new SparseArray(4);
        }

        public Typeface getTypefaceForStyle(int i) {
            return (Typeface) this.mTypefaceSparseArray.get(i);
        }

        public void setTypefaceForStyle(int i, Typeface typeface) {
            this.mTypefaceSparseArray.put(i, typeface);
        }
    }
}
