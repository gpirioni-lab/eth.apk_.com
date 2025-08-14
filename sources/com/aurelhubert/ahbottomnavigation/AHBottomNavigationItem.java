package com.aurelhubert.ahbottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import com.reactnativenavigation.views.stack.topbar.TopBar;

public class AHBottomNavigationItem {
    private int color = TopBar.DEFAULT_SUBTITLE_COLOR;
    private int colorRes = 0;
    private Drawable icon;
    private int iconRes = 0;
    private Drawable selectedIcon;
    private int selectedIconRes = 0;
    private String tag;
    private String title;
    private int titleRes = 0;

    public AHBottomNavigationItem(String str, Drawable drawable, Drawable drawable2, String str2) {
        this.title = str;
        this.icon = drawable;
        this.selectedIcon = drawable2;
        this.tag = str2;
    }

    public String getTitle(Context context) {
        int i = this.titleRes;
        if (i != 0) {
            return context.getString(i);
        }
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
        this.titleRes = 0;
    }

    public int getColor(Context context) {
        int i = this.colorRes;
        if (i != 0) {
            return ContextCompat.getColor(context, i);
        }
        return this.color;
    }

    public Drawable getDrawable(Context context) {
        Drawable drawable = this.icon;
        if (drawable == null) {
            drawable = getResourceDrawable(context, this.iconRes);
        }
        Drawable drawable2 = this.selectedIcon;
        if (drawable2 == null) {
            drawable2 = getResourceDrawable(context, this.selectedIconRes);
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (drawable2 != null) {
            stateListDrawable.addState(new int[]{16842913}, drawable2);
        }
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    public void setIcon(Drawable drawable) {
        this.icon = drawable;
        this.iconRes = 0;
    }

    public void setSelectedIcon(Drawable drawable) {
        this.selectedIcon = drawable;
    }

    public String getTag() {
        return this.tag;
    }

    private Drawable getResourceDrawable(Context context, int i) {
        if (i == 0) {
            return null;
        }
        try {
            return AppCompatResources.getDrawable(context, i);
        } catch (Resources.NotFoundException unused) {
            return ContextCompat.getDrawable(context, i);
        }
    }

    public boolean hasIcon() {
        return (this.icon == null && this.iconRes == 0 && this.selectedIcon == null && this.selectedIconRes == 0) ? false : true;
    }
}
