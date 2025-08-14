package com.reactnativenavigation.views.element;

import com.reactnativenavigation.R;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Comparisons.kt */
public final class TransitionAnimatorCreator$restoreViewsToOriginalState$lambda$12$$inlined$sortBy$2<T> implements Comparator {
    public final int compare(T t, T t2) {
        Object tag = ((Transition) t).getView().getTag(R.id.original_index_in_parent);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
        Object tag2 = ((Transition) t2).getView().getTag(R.id.original_index_in_parent);
        Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
        return ComparisonsKt__ComparisonsKt.compareValues((Integer) tag, (Integer) tag2);
    }
}
