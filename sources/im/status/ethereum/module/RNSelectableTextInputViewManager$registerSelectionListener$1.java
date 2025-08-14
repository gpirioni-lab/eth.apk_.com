package im.status.ethereum.module;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import com.facebook.react.views.textinput.ReactEditText;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RNSelectableTextInputViewManager.kt */
public final class RNSelectableTextInputViewManager$registerSelectionListener$1 implements ActionMode.Callback {
    final /* synthetic */ ReactEditText $view;
    final /* synthetic */ RNSelectableTextInputViewManager this$0;

    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        Intrinsics.checkNotNullParameter(menu, "menu");
        return true;
    }

    public void onDestroyActionMode(ActionMode actionMode) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
    }

    RNSelectableTextInputViewManager$registerSelectionListener$1(RNSelectableTextInputViewManager rNSelectableTextInputViewManager, ReactEditText reactEditText) {
        this.this$0 = rNSelectableTextInputViewManager;
        this.$view = reactEditText;
    }

    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        Intrinsics.checkNotNullParameter(menu, "menu");
        menu.clear();
        String[] access$get_menuItems$p = this.this$0._menuItems;
        int length = access$get_menuItems$p.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            menu.add(0, i2, 0, access$get_menuItems$p[i]);
            i++;
            i2++;
        }
        return true;
    }

    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(actionMode, "mode");
        Intrinsics.checkNotNullParameter(menuItem, "item");
        int selectionStart = this.$view.getSelectionStart();
        int selectionEnd = this.$view.getSelectionEnd();
        String substring = String.valueOf(this.$view.getText()).substring(selectionStart, selectionEnd);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        this.this$0.onSelectNativeEvent(this.$view, menuItem.getItemId(), substring, selectionStart, selectionEnd);
        actionMode.finish();
        return true;
    }
}
