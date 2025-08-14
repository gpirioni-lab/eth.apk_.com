package com.swmansion.gesturehandler.core;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: ViewConfigurationHelper.kt */
public interface ViewConfigurationHelper {
    View getChildInDrawingOrderAtIndex(ViewGroup viewGroup, int i);

    PointerEventsConfig getPointerEventsConfigForView(View view);

    boolean isViewClippingChildren(ViewGroup viewGroup);
}
