package com.afollestad.materialdialogs;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.internal.MDTintHelper;
import com.afollestad.materialdialogs.util.DialogUtils;
import java.util.ArrayList;

class DefaultRvAdapter extends RecyclerView.Adapter {
    /* access modifiers changed from: private */
    public InternalListCallback callback;
    /* access modifiers changed from: private */
    public final MaterialDialog dialog;
    private final GravityEnum itemGravity;
    private final int layout;

    interface InternalListCallback {
        boolean onItemSelected(MaterialDialog materialDialog, View view, int i, CharSequence charSequence, boolean z);
    }

    DefaultRvAdapter(MaterialDialog materialDialog, int i) {
        this.dialog = materialDialog;
        this.layout = i;
        this.itemGravity = materialDialog.builder.itemsGravity;
    }

    /* access modifiers changed from: package-private */
    public void setCallback(InternalListCallback internalListCallback) {
        this.callback = internalListCallback;
    }

    public DefaultVH onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.layout, viewGroup, false);
        DialogUtils.setBackgroundCompat(inflate, this.dialog.getListSelector());
        return new DefaultVH(inflate, this);
    }

    public void onBindViewHolder(DefaultVH defaultVH, int i) {
        View view = defaultVH.itemView;
        boolean isIn = DialogUtils.isIn(Integer.valueOf(i), this.dialog.builder.disabledIndices);
        int adjustAlpha = isIn ? DialogUtils.adjustAlpha(this.dialog.builder.itemColor, 0.4f) : this.dialog.builder.itemColor;
        defaultVH.itemView.setEnabled(!isIn);
        int i2 = AnonymousClass1.$SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType[this.dialog.listType.ordinal()];
        if (i2 == 1) {
            RadioButton radioButton = (RadioButton) defaultVH.control;
            MaterialDialog.Builder builder = this.dialog.builder;
            boolean z = builder.selectedIndex == i;
            ColorStateList colorStateList = builder.choiceWidgetColor;
            if (colorStateList != null) {
                MDTintHelper.setTint(radioButton, colorStateList);
            } else {
                MDTintHelper.setTint(radioButton, builder.widgetColor);
            }
            radioButton.setChecked(z);
            radioButton.setEnabled(!isIn);
        } else if (i2 == 2) {
            CheckBox checkBox = (CheckBox) defaultVH.control;
            boolean contains = this.dialog.selectedIndicesList.contains(Integer.valueOf(i));
            MaterialDialog.Builder builder2 = this.dialog.builder;
            ColorStateList colorStateList2 = builder2.choiceWidgetColor;
            if (colorStateList2 != null) {
                MDTintHelper.setTint(checkBox, colorStateList2);
            } else {
                MDTintHelper.setTint(checkBox, builder2.widgetColor);
            }
            checkBox.setChecked(contains);
            checkBox.setEnabled(!isIn);
        }
        defaultVH.title.setText((CharSequence) this.dialog.builder.items.get(i));
        defaultVH.title.setTextColor(adjustAlpha);
        MaterialDialog materialDialog = this.dialog;
        materialDialog.setTypeface(defaultVH.title, materialDialog.builder.regularFont);
        ViewGroup viewGroup = (ViewGroup) view;
        setupGravity(viewGroup);
        int[] iArr = this.dialog.builder.itemIds;
        if (iArr != null) {
            if (i < iArr.length) {
                view.setId(iArr[i]);
            } else {
                view.setId(-1);
            }
        }
        if (viewGroup.getChildCount() != 2) {
            return;
        }
        if (viewGroup.getChildAt(0) instanceof CompoundButton) {
            viewGroup.getChildAt(0).setBackground((Drawable) null);
        } else if (viewGroup.getChildAt(1) instanceof CompoundButton) {
            viewGroup.getChildAt(1).setBackground((Drawable) null);
        }
    }

    /* renamed from: com.afollestad.materialdialogs.DefaultRvAdapter$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.afollestad.materialdialogs.MaterialDialog$ListType[] r0 = com.afollestad.materialdialogs.MaterialDialog.ListType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType = r0
                com.afollestad.materialdialogs.MaterialDialog$ListType r1 = com.afollestad.materialdialogs.MaterialDialog.ListType.SINGLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.afollestad.materialdialogs.MaterialDialog$ListType r1 = com.afollestad.materialdialogs.MaterialDialog.ListType.MULTI     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.afollestad.materialdialogs.DefaultRvAdapter.AnonymousClass1.<clinit>():void");
        }
    }

    public int getItemCount() {
        ArrayList arrayList = this.dialog.builder.items;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    private void setupGravity(ViewGroup viewGroup) {
        ((LinearLayout) viewGroup).setGravity(this.itemGravity.getGravityInt() | 16);
        if (viewGroup.getChildCount() != 2) {
            return;
        }
        if (this.itemGravity == GravityEnum.END && !isRTL() && (viewGroup.getChildAt(0) instanceof CompoundButton)) {
            CompoundButton compoundButton = (CompoundButton) viewGroup.getChildAt(0);
            viewGroup.removeView(compoundButton);
            TextView textView = (TextView) viewGroup.getChildAt(0);
            viewGroup.removeView(textView);
            textView.setPadding(textView.getPaddingRight(), textView.getPaddingTop(), textView.getPaddingLeft(), textView.getPaddingBottom());
            viewGroup.addView(textView);
            viewGroup.addView(compoundButton);
        } else if (this.itemGravity == GravityEnum.START && isRTL() && (viewGroup.getChildAt(1) instanceof CompoundButton)) {
            CompoundButton compoundButton2 = (CompoundButton) viewGroup.getChildAt(1);
            viewGroup.removeView(compoundButton2);
            TextView textView2 = (TextView) viewGroup.getChildAt(0);
            viewGroup.removeView(textView2);
            textView2.setPadding(textView2.getPaddingRight(), textView2.getPaddingTop(), textView2.getPaddingRight(), textView2.getPaddingBottom());
            viewGroup.addView(compoundButton2);
            viewGroup.addView(textView2);
        }
    }

    private boolean isRTL() {
        return this.dialog.getBuilder().getContext().getResources().getConfiguration().getLayoutDirection() == 1;
    }

    static class DefaultVH extends RecyclerView.ViewHolder implements View.OnClickListener, View.OnLongClickListener {
        final DefaultRvAdapter adapter;
        final CompoundButton control;
        final TextView title;

        DefaultVH(View view, DefaultRvAdapter defaultRvAdapter) {
            super(view);
            this.control = (CompoundButton) view.findViewById(R$id.md_control);
            this.title = (TextView) view.findViewById(R$id.md_title);
            this.adapter = defaultRvAdapter;
            view.setOnClickListener(this);
            defaultRvAdapter.dialog.builder.getClass();
        }

        public void onClick(View view) {
            if (this.adapter.callback != null && getAdapterPosition() != -1) {
                this.adapter.callback.onItemSelected(this.adapter.dialog, view, getAdapterPosition(), (this.adapter.dialog.builder.items == null || getAdapterPosition() >= this.adapter.dialog.builder.items.size()) ? null : (CharSequence) this.adapter.dialog.builder.items.get(getAdapterPosition()), false);
            }
        }

        public boolean onLongClick(View view) {
            if (this.adapter.callback == null || getAdapterPosition() == -1) {
                return false;
            }
            return this.adapter.callback.onItemSelected(this.adapter.dialog, view, getAdapterPosition(), (this.adapter.dialog.builder.items == null || getAdapterPosition() >= this.adapter.dialog.builder.items.size()) ? null : (CharSequence) this.adapter.dialog.builder.items.get(getAdapterPosition()), true);
        }
    }
}
