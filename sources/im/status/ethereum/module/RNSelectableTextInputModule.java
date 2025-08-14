package im.status.ethereum.module;

import android.view.ActionMode;
import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.uimanager.NativeViewHierarchyManager;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.textinput.ReactEditText;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNSelectableTextInputModule.kt */
public final class RNSelectableTextInputModule extends ReactContextBaseJavaModule {
    private ActionMode lastActionMode;

    public String getName() {
        return "RNSelectableTextInputManager";
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RNSelectableTextInputModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
    }

    @ReactMethod
    public final void setupMenuItems(Integer num, Integer num2) {
        UIManagerModule uIManagerModule = (UIManagerModule) getReactApplicationContext().getNativeModule(UIManagerModule.class);
        if (num != null) {
            int intValue = num.intValue();
            if (num2 != null) {
                int intValue2 = num2.intValue();
                if (uIManagerModule != null) {
                    uIManagerModule.addUIBlock(new RNSelectableTextInputModule$$ExternalSyntheticLambda1(intValue, intValue2));
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void setupMenuItems$lambda$2$lambda$1$lambda$0(int i, int i2, NativeViewHierarchyManager nativeViewHierarchyManager) {
        Intrinsics.checkNotNullParameter(nativeViewHierarchyManager, "nvhm");
        ViewManager resolveViewManager = nativeViewHierarchyManager.resolveViewManager(i);
        Intrinsics.checkNotNull(resolveViewManager, "null cannot be cast to non-null type im.status.ethereum.module.RNSelectableTextInputViewManager");
        View resolveView = nativeViewHierarchyManager.resolveView(i2);
        Intrinsics.checkNotNull(resolveView, "null cannot be cast to non-null type com.facebook.react.views.textinput.ReactEditText");
        ((RNSelectableTextInputViewManager) resolveViewManager).registerSelectionListener((ReactEditText) resolveView);
    }

    @ReactMethod
    public final void startActionMode(Integer num) {
        UIManagerModule uIManagerModule = (UIManagerModule) getReactApplicationContext().getNativeModule(UIManagerModule.class);
        if (num != null) {
            int intValue = num.intValue();
            if (uIManagerModule != null) {
                uIManagerModule.addUIBlock(new RNSelectableTextInputModule$$ExternalSyntheticLambda3(intValue, this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void startActionMode$lambda$4$lambda$3(int i, RNSelectableTextInputModule rNSelectableTextInputModule, NativeViewHierarchyManager nativeViewHierarchyManager) {
        Intrinsics.checkNotNullParameter(rNSelectableTextInputModule, "this$0");
        Intrinsics.checkNotNullParameter(nativeViewHierarchyManager, "nvhm");
        View resolveView = nativeViewHierarchyManager.resolveView(i);
        Intrinsics.checkNotNull(resolveView, "null cannot be cast to non-null type com.facebook.react.views.textinput.ReactEditText");
        ReactEditText reactEditText = (ReactEditText) resolveView;
        rNSelectableTextInputModule.lastActionMode = reactEditText.startActionMode(reactEditText.getCustomSelectionActionModeCallback(), 1);
    }

    @ReactMethod
    public final void hideLastActionMode() {
        UIManagerModule uIManagerModule = (UIManagerModule) getReactApplicationContext().getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.addUIBlock(new RNSelectableTextInputModule$$ExternalSyntheticLambda0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void hideLastActionMode$lambda$5(RNSelectableTextInputModule rNSelectableTextInputModule, NativeViewHierarchyManager nativeViewHierarchyManager) {
        Intrinsics.checkNotNullParameter(rNSelectableTextInputModule, "this$0");
        ActionMode actionMode = rNSelectableTextInputModule.lastActionMode;
        if (actionMode != null) {
            actionMode.finish();
        }
        rNSelectableTextInputModule.lastActionMode = null;
    }

    @ReactMethod
    public final void setSelection(Integer num, Integer num2, Integer num3) {
        UIManagerModule uIManagerModule = (UIManagerModule) getReactApplicationContext().getNativeModule(UIManagerModule.class);
        if (num != null) {
            int intValue = num.intValue();
            if (num2 != null) {
                int intValue2 = num2.intValue();
                if (num3 != null) {
                    int intValue3 = num3.intValue();
                    if (uIManagerModule != null) {
                        uIManagerModule.addUIBlock(new RNSelectableTextInputModule$$ExternalSyntheticLambda2(intValue, intValue2, intValue3));
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void setSelection$lambda$9$lambda$8$lambda$7$lambda$6(int i, int i2, int i3, NativeViewHierarchyManager nativeViewHierarchyManager) {
        Intrinsics.checkNotNullParameter(nativeViewHierarchyManager, "nvhm");
        View resolveView = nativeViewHierarchyManager.resolveView(i);
        Intrinsics.checkNotNull(resolveView, "null cannot be cast to non-null type com.facebook.react.views.textinput.ReactEditText");
        ((ReactEditText) resolveView).setSelection(i2, i3);
    }
}
