package com.reactnativenavigation.views.element.animators;

import android.animation.Animator;
import android.view.View;
import com.reactnativenavigation.options.SharedElementTransitionOptions;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PropertyAnimatorCreator.kt */
public abstract class PropertyAnimatorCreator<T extends View> {
    private final View from;
    private final View to;

    private static /* synthetic */ void getChildClass$annotations() {
    }

    public abstract Animator create(SharedElementTransitionOptions sharedElementTransitionOptions);

    /* access modifiers changed from: protected */
    public abstract boolean shouldAnimateProperty(T t, T t2);

    public PropertyAnimatorCreator(View view, View view2) {
        Intrinsics.checkNotNullParameter(view, "from");
        Intrinsics.checkNotNullParameter(view2, "to");
        this.from = view;
        this.to = view2;
    }

    /* access modifiers changed from: protected */
    public final View getFrom() {
        return this.from;
    }

    /* access modifiers changed from: protected */
    public final View getTo() {
        return this.to;
    }

    public final boolean shouldAnimateProperty() {
        Class childClass = getChildClass();
        if (childClass.isInstance(this.from) && childClass.isInstance(this.to) && !excludedViews().contains(this.from.getClass()) && !excludedViews().contains(this.to.getClass())) {
            View view = this.from;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type T of com.reactnativenavigation.views.element.animators.PropertyAnimatorCreator");
            View view2 = this.to;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type T of com.reactnativenavigation.views.element.animators.PropertyAnimatorCreator");
            if (shouldAnimateProperty(view, view2)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public List<Class<?>> excludedViews() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    private final Class<T> getChildClass() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<T of com.reactnativenavigation.views.element.animators.PropertyAnimatorCreator>");
        return (Class) type;
    }
}
