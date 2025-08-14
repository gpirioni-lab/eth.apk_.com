package com.rncamerakit;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: CKCamera.kt */
public final class CKCamera$installHierarchyFitter$1 implements ViewGroup.OnHierarchyChangeListener {
    final /* synthetic */ CKCamera this$0;

    public void onChildViewRemoved(View view, View view2) {
    }

    CKCamera$installHierarchyFitter$1(CKCamera cKCamera) {
        this.this$0 = cKCamera;
    }

    public void onChildViewAdded(View view, View view2) {
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec(this.this$0.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.this$0.getMeasuredHeight(), 1073741824));
        }
        if (view != null) {
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
