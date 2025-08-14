package com.afollestad.materialdialogs.internal;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.afollestad.materialdialogs.GravityEnum;

public class ThemeSingleton {
    private static ThemeSingleton singleton;
    public int backgroundColor = 0;
    public int btnSelectorNegative = 0;
    public int btnSelectorNeutral = 0;
    public int btnSelectorPositive = 0;
    public int btnSelectorStacked = 0;
    public GravityEnum btnStackedGravity;
    public GravityEnum buttonsGravity;
    public int contentColor = 0;
    public GravityEnum contentGravity;
    public boolean darkTheme = false;
    public int dividerColor = 0;
    public Drawable icon = null;
    public int itemColor = 0;
    public GravityEnum itemsGravity;
    public ColorStateList linkColor = null;
    public int listSelector = 0;
    public ColorStateList negativeColor = null;
    public ColorStateList neutralColor = null;
    public ColorStateList positiveColor = null;
    public int titleColor = 0;
    public GravityEnum titleGravity;
    public int widgetColor = 0;

    public ThemeSingleton() {
        GravityEnum gravityEnum = GravityEnum.START;
        this.titleGravity = gravityEnum;
        this.contentGravity = gravityEnum;
        this.btnStackedGravity = GravityEnum.END;
        this.itemsGravity = gravityEnum;
        this.buttonsGravity = gravityEnum;
    }

    public static ThemeSingleton get(boolean z) {
        if (singleton == null && z) {
            singleton = new ThemeSingleton();
        }
        return singleton;
    }

    public static ThemeSingleton get() {
        return get(true);
    }
}
