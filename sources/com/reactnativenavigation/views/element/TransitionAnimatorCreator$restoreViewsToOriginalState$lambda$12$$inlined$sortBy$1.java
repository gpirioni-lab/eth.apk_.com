package com.reactnativenavigation.views.element;

import java.util.Comparator;

/* compiled from: Comparisons.kt */
public final class TransitionAnimatorCreator$restoreViewsToOriginalState$lambda$12$$inlined$sortBy$1<T> implements Comparator {
    final /* synthetic */ TransitionAnimatorCreator this$0;

    public TransitionAnimatorCreator$restoreViewsToOriginalState$lambda$12$$inlined$sortBy$1(TransitionAnimatorCreator transitionAnimatorCreator) {
        this.this$0 = transitionAnimatorCreator;
    }

    public final int compare(T t, T t2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(this.this$0.getZIndex(((Transition) t).getView())), Integer.valueOf(this.this$0.getZIndex(((Transition) t2).getView())));
    }
}
