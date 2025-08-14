package im.status.ethereum.module;

import com.facebook.react.uimanager.UIBlock;

/* compiled from: UIHelper.kt */
public final class UIHelper$resetKeyboardInputCursor$1 implements UIBlock {
    final /* synthetic */ int $reactTagToReset;
    final /* synthetic */ int $selection;
    final /* synthetic */ UIHelper this$0;

    UIHelper$resetKeyboardInputCursor$1(UIHelper uIHelper, int i, int i2) {
        this.this$0 = uIHelper;
        this.$reactTagToReset = i;
        this.$selection = i2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: android.view.View} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: android.widget.EditText} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void execute(com.facebook.react.uimanager.NativeViewHierarchyManager r5) {
        /*
            r4 = this;
            java.lang.String r0 = "nativeViewHierarchyManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            im.status.ethereum.module.UIHelper r0 = r4.this$0
            com.facebook.react.bridge.ReactApplicationContext r0 = r0.getReactApplicationContext()
            android.content.Context r0 = r0.getBaseContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            boolean r1 = r0 instanceof android.view.inputmethod.InputMethodManager
            r2 = 0
            if (r1 == 0) goto L_0x001d
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            goto L_0x001e
        L_0x001d:
            r0 = r2
        L_0x001e:
            if (r0 == 0) goto L_0x003c
            int r1 = r4.$reactTagToReset
            int r3 = r4.$selection
            android.view.View r5 = r5.resolveView(r1)
            r0.restartInput(r5)
            boolean r0 = r5 instanceof android.widget.EditText     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x0032
            r2 = r5
            android.widget.EditText r2 = (android.widget.EditText) r2     // Catch:{ Exception -> 0x003a }
        L_0x0032:
            if (r2 == 0) goto L_0x003c
            r2.setSelection(r3)     // Catch:{ Exception -> 0x003a }
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ Exception -> 0x003a }
            goto L_0x003c
        L_0x003a:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x003c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: im.status.ethereum.module.UIHelper$resetKeyboardInputCursor$1.execute(com.facebook.react.uimanager.NativeViewHierarchyManager):void");
    }
}
