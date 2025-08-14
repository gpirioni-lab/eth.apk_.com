package com.reactnativenavigation.views.element;

import com.reactnativenavigation.R;
import com.reactnativenavigation.utils.ViewUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransitionAnimatorCreator.kt */
final class TransitionAnimatorCreator$recordIndices$1 extends Lambda implements Function1 {
    public static final TransitionAnimatorCreator$recordIndices$1 INSTANCE = new TransitionAnimatorCreator$recordIndices$1();

    TransitionAnimatorCreator$recordIndices$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Transition) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Transition transition) {
        Intrinsics.checkNotNullParameter(transition, "it");
        transition.getView().setTag(R.id.original_index_in_parent, Integer.valueOf(ViewUtils.getIndexInParent(transition.getView())));
    }
}
