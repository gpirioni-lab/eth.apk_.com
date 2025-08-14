package com.afollestad.materialdialogs.simplelist;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;

public class MaterialSimpleListItem {
    private final Builder builder;

    private MaterialSimpleListItem(Builder builder2) {
        this.builder = builder2;
    }

    public Drawable getIcon() {
        return this.builder.icon;
    }

    public CharSequence getContent() {
        return this.builder.content;
    }

    public int getIconPadding() {
        return this.builder.iconPadding;
    }

    public int getBackgroundColor() {
        return this.builder.backgroundColor;
    }

    public String toString() {
        return getContent() != null ? getContent().toString() : "(no content)";
    }

    public static class Builder {
        int backgroundColor = Color.parseColor("#BCBCBC");
        protected CharSequence content;
        private final Context context;
        protected Drawable icon;
        int iconPadding;

        public Builder(Context context2) {
            this.context = context2;
        }

        public Builder content(CharSequence charSequence) {
            this.content = charSequence;
            return this;
        }

        public MaterialSimpleListItem build() {
            return new MaterialSimpleListItem(this);
        }
    }
}
