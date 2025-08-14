package com.facebook.react.views.view;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.IViewGroupManager;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactViewManagerWrapper.kt */
public interface ReactViewManagerWrapper {
    View createView(int i, ThemedReactContext themedReactContext, Object obj, StateWrapper stateWrapper, JSResponderHandler jSResponderHandler);

    String getName();

    IViewGroupManager getViewGroupManager();

    void onDropViewInstance(View view);

    void receiveCommand(View view, int i, ReadableArray readableArray);

    void receiveCommand(View view, String str, ReadableArray readableArray);

    void setPadding(View view, int i, int i2, int i3, int i4);

    void updateExtraData(View view, Object obj);

    void updateProperties(View view, Object obj);

    Object updateState(View view, Object obj, StateWrapper stateWrapper);

    /* compiled from: ReactViewManagerWrapper.kt */
    public static final class DefaultViewManager implements ReactViewManagerWrapper {
        private final ViewManager viewManager;

        public DefaultViewManager(ViewManager viewManager2) {
            Intrinsics.checkNotNullParameter(viewManager2, "viewManager");
            this.viewManager = viewManager2;
        }

        public View createView(int i, ThemedReactContext themedReactContext, Object obj, StateWrapper stateWrapper, JSResponderHandler jSResponderHandler) {
            Intrinsics.checkNotNullParameter(themedReactContext, "reactContext");
            Intrinsics.checkNotNullParameter(jSResponderHandler, "jsResponderHandler");
            try {
                View createView = this.viewManager.createView(i, themedReactContext, obj instanceof ReactStylesDiffMap ? (ReactStylesDiffMap) obj : null, stateWrapper, jSResponderHandler);
                Intrinsics.checkNotNullExpressionValue(createView, "viewManager.createView(\n…pper, jsResponderHandler)");
                return createView;
            } catch (NullPointerException e) {
                String name = this.viewManager.getName();
                Class<?> cls = this.viewManager.getClass();
                throw new ReactViewReturnTypeException("DefaultViewManagerWrapper::createView(" + name + ", " + cls + ") can't return null", e);
            }
        }

        public void updateProperties(View view, Object obj) {
            Intrinsics.checkNotNullParameter(view, "viewToUpdate");
            this.viewManager.updateProperties(view, obj instanceof ReactStylesDiffMap ? (ReactStylesDiffMap) obj : null);
        }

        public void receiveCommand(View view, String str, ReadableArray readableArray) {
            Intrinsics.checkNotNullParameter(view, "root");
            Intrinsics.checkNotNullParameter(str, "commandId");
            this.viewManager.receiveCommand(view, str, readableArray);
        }

        public void receiveCommand(View view, int i, ReadableArray readableArray) {
            Intrinsics.checkNotNullParameter(view, "root");
            this.viewManager.receiveCommand(view, i, readableArray);
        }

        public void setPadding(View view, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.viewManager.setPadding(view, i, i2, i3, i4);
        }

        public Object updateState(View view, Object obj, StateWrapper stateWrapper) {
            Intrinsics.checkNotNullParameter(view, "view");
            return this.viewManager.updateState(view, obj instanceof ReactStylesDiffMap ? (ReactStylesDiffMap) obj : null, stateWrapper);
        }

        public void updateExtraData(View view, Object obj) {
            Intrinsics.checkNotNullParameter(view, "root");
            this.viewManager.updateExtraData(view, obj);
        }

        public void onDropViewInstance(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.viewManager.onDropViewInstance(view);
        }

        public String getName() {
            String name = this.viewManager.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewManager.name");
            return name;
        }

        public IViewGroupManager getViewGroupManager() {
            ViewManager viewManager2 = this.viewManager;
            Intrinsics.checkNotNull(viewManager2, "null cannot be cast to non-null type com.facebook.react.uimanager.IViewGroupManager<*>");
            return (IViewGroupManager) viewManager2;
        }
    }
}
