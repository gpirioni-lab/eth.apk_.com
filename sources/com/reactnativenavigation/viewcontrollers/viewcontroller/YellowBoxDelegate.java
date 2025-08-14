package com.reactnativenavigation.viewcontrollers.viewcontroller;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.reactnativenavigation.utils.ContextKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YellowBoxDelegate.kt */
public class YellowBoxDelegate {
    private final Context context;
    private boolean isDestroyed;
    private ViewGroup parent;
    private final ArrayList<View> tempViews;
    private final YellowBoxHelper yellowBoxHelper;
    private final ArrayList<View> yellowBoxViews;

    public YellowBoxDelegate(Context context2, YellowBoxHelper yellowBoxHelper2) {
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(yellowBoxHelper2, "yellowBoxHelper");
        this.context = context2;
        this.yellowBoxHelper = yellowBoxHelper2;
        this.yellowBoxViews = new ArrayList<>();
        this.tempViews = new ArrayList<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YellowBoxDelegate(Context context2, YellowBoxHelper yellowBoxHelper2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context2, (i & 2) != 0 ? new YellowBoxHelper() : yellowBoxHelper2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public YellowBoxDelegate(Context context2) {
        this(context2, new YellowBoxHelper());
        Intrinsics.checkNotNullParameter(context2, "context");
    }

    public final ViewGroup getParent() {
        return this.parent;
    }

    public final List<View> getYellowBoxes() {
        return this.yellowBoxViews;
    }

    public void onChildViewAdded(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "parent");
        if (ContextKt.isDebug(this.context)) {
            onYellowBoxAdded(view, view2);
        }
    }

    public final void onYellowBoxAdded(View view, View view2) {
        if (!this.isDestroyed) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view;
            this.parent = viewGroup;
            if (this.yellowBoxHelper.isYellowBox(view, view2) || (!this.isDestroyed && !CollectionsKt___CollectionsKt.contains(this.tempViews, view2))) {
                int childCount = viewGroup.getChildCount();
                for (int i = 1; i < childCount; i++) {
                    this.yellowBoxViews.add(ViewGroupKt.get(viewGroup, i));
                    viewGroup.removeView(ViewGroupKt.get(viewGroup, i));
                    View view3 = new View(this.context);
                    this.tempViews.add(view3);
                    viewGroup.addView(view3, i);
                }
            }
        }
    }

    public final void destroy() {
        this.isDestroyed = true;
        if (true ^ this.yellowBoxViews.isEmpty()) {
            for (View view : this.yellowBoxViews) {
                ViewGroup viewGroup = this.parent;
                if (viewGroup != null) {
                    viewGroup.addView(view);
                }
            }
        }
    }
}
