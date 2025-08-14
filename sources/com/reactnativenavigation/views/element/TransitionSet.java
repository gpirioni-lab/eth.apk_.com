package com.reactnativenavigation.views.element;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransitionSet.kt */
public final class TransitionSet {
    private List<ElementTransition> validElementTransitions = new ArrayList();
    private List<SharedElementTransition> validSharedElementTransitions = new ArrayList();

    public final List<SharedElementTransition> getValidSharedElementTransitions() {
        return this.validSharedElementTransitions;
    }

    public final void setValidSharedElementTransitions(List<SharedElementTransition> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.validSharedElementTransitions = list;
    }

    public final List<ElementTransition> getValidElementTransitions() {
        return this.validElementTransitions;
    }

    public final void setValidElementTransitions(List<ElementTransition> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.validElementTransitions = list;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    public final List<Transition> getTransitions() {
        return CollectionsKt___CollectionsKt.plus((Collection) this.validElementTransitions, (Iterable) this.validSharedElementTransitions);
    }

    public final void add(SharedElementTransition sharedElementTransition) {
        Intrinsics.checkNotNullParameter(sharedElementTransition, "transition");
        this.validSharedElementTransitions.add(sharedElementTransition);
    }

    public final void add(ElementTransition elementTransition) {
        Intrinsics.checkNotNullParameter(elementTransition, "transition");
        this.validElementTransitions.add(elementTransition);
    }

    public final void forEach(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "action");
        Iterator<T> it = this.validSharedElementTransitions.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
        Iterator<T> it2 = this.validElementTransitions.iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
    }

    public final int size() {
        return this.validElementTransitions.size() + this.validSharedElementTransitions.size();
    }

    public final void addAll(List<? extends Transition> list) {
        Intrinsics.checkNotNullParameter(list, "transitions");
        for (Transition transition : list) {
            if (transition instanceof SharedElementTransition) {
                this.validSharedElementTransitions.add(transition);
            } else if (transition instanceof ElementTransition) {
                this.validElementTransitions.add(transition);
            }
        }
    }
}
