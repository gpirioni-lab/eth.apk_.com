package com.facebook.drawee.view;

import android.content.Context;
import com.facebook.drawee.generic.GenericDraweeHierarchy;

public abstract class GenericDraweeView extends DraweeView {

    public interface InflateHierarchyListener {
    }

    public static void setInflateHierarchyListener(InflateHierarchyListener inflateHierarchyListener) {
    }

    public GenericDraweeView(Context context, GenericDraweeHierarchy genericDraweeHierarchy) {
        super(context);
        setHierarchy(genericDraweeHierarchy);
    }
}
