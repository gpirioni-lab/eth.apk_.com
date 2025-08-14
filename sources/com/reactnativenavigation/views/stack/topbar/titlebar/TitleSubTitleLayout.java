package com.reactnativenavigation.views.stack.topbar.titlebar;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.reactnativenavigation.options.Alignment;
import com.reactnativenavigation.options.FontOptions;
import com.reactnativenavigation.options.parsers.TypefaceLoader;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TitleSubTitleLayout.kt */
public final class TitleSubTitleLayout extends LinearLayout {
    private final SingleLineTextView subTitleTextView;
    private final SingleLineTextView titleTextView;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TitleSubTitleLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SingleLineTextView singleLineTextView = new SingleLineTextView(context, 18.0f);
        this.titleTextView = singleLineTextView;
        SingleLineTextView singleLineTextView2 = new SingleLineTextView(context, 14.0f);
        this.subTitleTextView = singleLineTextView2;
        setOrientation(1);
        setVerticalGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388627;
        Unit unit = Unit.INSTANCE;
        addView(singleLineTextView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388627;
        layoutParams2.weight = 1.0f;
        addView(singleLineTextView2, layoutParams2);
    }

    public final void setSubTitleAlignment(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        if (alignment == Alignment.Center) {
            ViewGroup.LayoutParams layoutParams = this.subTitleTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.subTitleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).gravity = 8388627;
    }

    public final void setTitleAlignment(Alignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        if (alignment == Alignment.Center) {
            ViewGroup.LayoutParams layoutParams = this.titleTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).gravity = 17;
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.titleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).gravity = 8388627;
    }

    public final void setTitleFontSize(float f) {
        this.titleTextView.setTextSize(1, f);
    }

    public final void setSubtitleFontSize(float f) {
        this.subTitleTextView.setTextSize(1, f);
    }

    public final void setSubtitleTextColor(int i) {
        this.subTitleTextView.setTextColor(i);
    }

    public final void setTitleTextColor(int i) {
        this.titleTextView.setTextColor(i);
    }

    public final void setTitleTypeface(TypefaceLoader typefaceLoader, FontOptions fontOptions) {
        Intrinsics.checkNotNullParameter(typefaceLoader, "typefaceLoader");
        Intrinsics.checkNotNullParameter(fontOptions, "font");
        SingleLineTextView singleLineTextView = this.titleTextView;
        singleLineTextView.setTypeface(fontOptions.getTypeface(typefaceLoader, singleLineTextView.getTypeface()));
    }

    public final void setSubtitleTypeface(TypefaceLoader typefaceLoader, FontOptions fontOptions) {
        Intrinsics.checkNotNullParameter(typefaceLoader, "typefaceLoader");
        Intrinsics.checkNotNullParameter(fontOptions, "font");
        SingleLineTextView singleLineTextView = this.subTitleTextView;
        singleLineTextView.setTypeface(fontOptions.getTypeface(typefaceLoader, singleLineTextView.getTypeface()));
    }

    public final void setTitle(CharSequence charSequence) {
        this.titleTextView.setText(charSequence);
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.subTitleTextView.setText(charSequence);
        if (charSequence == null || charSequence.length() == 0) {
            this.subTitleTextView.setVisibility(8);
        } else {
            this.subTitleTextView.setVisibility(0);
        }
    }

    public final void setTestId(String str) {
        Intrinsics.checkNotNullParameter(str, "testId");
        if (str.length() == 0) {
            this.titleTextView.setTag((Object) null);
            this.subTitleTextView.setTag((Object) null);
            return;
        }
        SingleLineTextView singleLineTextView = this.titleTextView;
        singleLineTextView.setTag(str + ".title");
        SingleLineTextView singleLineTextView2 = this.subTitleTextView;
        singleLineTextView2.setTag(str + ".subtitle");
    }

    public final String getTitle() {
        Object text = this.titleTextView.getText();
        if (text == null) {
            text = "";
        }
        return text.toString();
    }

    public final void clear() {
        this.titleTextView.setText((CharSequence) null);
        setSubtitle((CharSequence) null);
    }

    public final TextView getTitleTxtView() {
        return this.titleTextView;
    }

    public final TextView getSubTitleTxtView() {
        return this.subTitleTextView;
    }
}
