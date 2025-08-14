package com.facebook.react.views.view;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.touch.JSResponderHandler;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReactMapBufferViewManager.kt */
public final class ReactMapBufferViewManager implements ReactViewManagerWrapper {
    public static final ReactMapBufferViewManager INSTANCE = new ReactMapBufferViewManager();
    private static final ReactViewManager viewManager = new ReactViewManager();

    private ReactMapBufferViewManager() {
    }

    public Object updateState(View view, Object obj, StateWrapper stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    public View createView(int i, ThemedReactContext themedReactContext, Object obj, StateWrapper stateWrapper, JSResponderHandler jSResponderHandler) {
        Intrinsics.checkNotNullParameter(themedReactContext, "reactContext");
        Intrinsics.checkNotNullParameter(jSResponderHandler, "jsResponderHandler");
        View createView = viewManager.createView(i, themedReactContext, obj instanceof ReactStylesDiffMap ? (ReactStylesDiffMap) obj : null, stateWrapper, jSResponderHandler);
        ReactViewGroup reactViewGroup = (ReactViewGroup) createView;
        if (obj instanceof ReadableMapBuffer) {
            ReactMapBufferViewManager reactMapBufferViewManager = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(reactViewGroup, "view");
            reactMapBufferViewManager.updateProperties(reactViewGroup, obj);
        }
        Intrinsics.checkNotNullExpressionValue(createView, "viewManager\n          .c…            }\n          }");
        return createView;
    }

    public void updateProperties(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "viewToUpdate");
        if (!(obj instanceof ReadableMapBuffer)) {
            viewManager.updateProperties((ReactViewGroup) view, obj instanceof ReactStylesDiffMap ? (ReactStylesDiffMap) obj : null);
        } else {
            ReactMapBufferPropSetter.INSTANCE.setProps((ReactViewGroup) view, viewManager, (MapBuffer) obj);
        }
    }

    public void receiveCommand(View view, String str, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(view, "root");
        Intrinsics.checkNotNullParameter(str, "commandId");
        viewManager.receiveCommand((ReactViewGroup) view, str, readableArray);
    }

    public void receiveCommand(View view, int i, ReadableArray readableArray) {
        Intrinsics.checkNotNullParameter(view, "root");
        viewManager.receiveCommand((ReactViewGroup) view, i, readableArray);
    }

    public void setPadding(View view, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(view, "view");
        viewManager.setPadding((ReactViewGroup) view, i, i2, i3, i4);
    }

    public void updateExtraData(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "root");
        viewManager.updateExtraData((ReactViewGroup) view, obj);
    }

    public void onDropViewInstance(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        viewManager.onDropViewInstance((ReactViewGroup) view);
    }

    public String getName() {
        String name = viewManager.getName();
        Intrinsics.checkNotNullExpressionValue(name, "viewManager.name");
        return name;
    }

    public ViewGroupManager getViewGroupManager() {
        return viewManager;
    }
}
