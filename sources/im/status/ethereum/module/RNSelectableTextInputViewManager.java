package im.status.ethereum.module;

import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.textinput.ReactEditText;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNSelectableTextInputViewManager.kt */
public final class RNSelectableTextInputViewManager extends ReactViewManager {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final String REACT_CLASS = "RNSelectableTextInput";
    /* access modifiers changed from: private */
    public String[] _menuItems = new String[0];

    /* compiled from: RNSelectableTextInputViewManager.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getName() {
        return REACT_CLASS;
    }

    public ReactViewGroup createViewInstance(ThemedReactContext themedReactContext) {
        Intrinsics.checkNotNullParameter(themedReactContext, "context");
        return new ReactViewGroup(themedReactContext);
    }

    @ReactProp(name = "menuItems")
    public final void setMenuItems(ReactViewGroup reactViewGroup, ReadableArray readableArray) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(reactViewGroup, "reactViewGroup");
        if (readableArray != null) {
            int size = readableArray.size();
            strArr = new String[size];
            for (int i = 0; i < size; i++) {
                String string = readableArray.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                strArr[i] = string;
            }
        } else {
            strArr = new String[0];
        }
        this._menuItems = strArr;
    }

    public final void registerSelectionListener(ReactEditText reactEditText) {
        Intrinsics.checkNotNullParameter(reactEditText, "view");
        reactEditText.setCustomSelectionActionModeCallback(new RNSelectableTextInputViewManager$registerSelectionListener$1(this, reactEditText));
    }

    /* access modifiers changed from: private */
    public final void onSelectNativeEvent(ReactEditText reactEditText, int i, String str, int i2, int i3) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("eventType", i);
        createMap.putString("content", str);
        createMap.putInt("selectionStart", i2);
        createMap.putInt("selectionEnd", i3);
        Intrinsics.checkNotNullExpressionValue(createMap, "apply(...)");
        Context context = reactEditText.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ((RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class)).receiveEvent(reactEditText.getId(), "topSelection", createMap);
    }

    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return MapBuilder.builder().put("topSelection", MapBuilder.of("registrationName", "onSelection")).build();
    }
}
