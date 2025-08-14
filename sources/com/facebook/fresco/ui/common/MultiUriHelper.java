package com.facebook.fresco.ui.common;

import android.net.Uri;
import com.facebook.common.internal.Fn;

public abstract class MultiUriHelper {
    public static Uri getMainUri(Object obj, Object obj2, Object[] objArr, Fn fn) {
        Object obj3;
        Uri uri;
        Uri uri2;
        if (obj != null && (uri2 = (Uri) fn.apply(obj)) != null) {
            return uri2;
        }
        if (objArr != null && objArr.length > 0 && (obj3 = objArr[0]) != null && (uri = (Uri) fn.apply(obj3)) != null) {
            return uri;
        }
        if (obj2 != null) {
            return (Uri) fn.apply(obj2);
        }
        return null;
    }
}
