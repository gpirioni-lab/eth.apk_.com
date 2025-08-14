package com.afollestad.materialdialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DefaultRvAdapter;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.afollestad.materialdialogs.internal.MDTintHelper;
import com.afollestad.materialdialogs.internal.ThemeSingleton;
import com.afollestad.materialdialogs.util.DialogUtils;
import com.afollestad.materialdialogs.util.RippleHelper;
import com.afollestad.materialdialogs.util.TypefaceHelper;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MaterialDialog extends DialogBase implements View.OnClickListener, DefaultRvAdapter.InternalListCallback {
    protected final Builder builder;
    CheckBox checkBoxPrompt;
    protected TextView content;
    FrameLayout customViewFrame;
    private final Handler handler = new Handler();
    protected ImageView icon;
    EditText input;
    TextView inputMinMax;
    ListType listType;
    MDButton negativeButton;
    MDButton neutralButton;
    MDButton positiveButton;
    ProgressBar progressBar;
    TextView progressLabel;
    TextView progressMinMax;
    RecyclerView recyclerView;
    List selectedIndicesList;
    protected TextView title;
    View titleFrame;

    public interface InputCallback {
        void onInput(MaterialDialog materialDialog, CharSequence charSequence);
    }

    public interface ListCallback {
        void onSelection(MaterialDialog materialDialog, View view, int i, CharSequence charSequence);
    }

    public interface ListCallbackMultiChoice {
        boolean onSelection(MaterialDialog materialDialog, Integer[] numArr, CharSequence[] charSequenceArr);
    }

    public interface ListCallbackSingleChoice {
        boolean onSelection(MaterialDialog materialDialog, View view, int i, CharSequence charSequence);
    }

    public interface SingleButtonCallback {
        void onClick(MaterialDialog materialDialog, DialogAction dialogAction);
    }

    public /* bridge */ /* synthetic */ View findViewById(int i) {
        return super.findViewById(i);
    }

    public /* bridge */ /* synthetic */ void setContentView(int i) {
        super.setContentView(i);
    }

    public /* bridge */ /* synthetic */ void setContentView(View view) {
        super.setContentView(view);
    }

    public /* bridge */ /* synthetic */ void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }

    protected MaterialDialog(Builder builder2) {
        super(builder2.context, DialogInit.getTheme(builder2));
        this.builder = builder2;
        this.view = (MDRootLayout) LayoutInflater.from(builder2.context).inflate(DialogInit.getInflateLayout(builder2), (ViewGroup) null);
        DialogInit.init(this);
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    public final void setTypeface(TextView textView, Typeface typeface) {
        if (typeface != null) {
            textView.setPaintFlags(textView.getPaintFlags() | 128);
            textView.setTypeface(typeface);
        }
    }

    /* access modifiers changed from: package-private */
    public final void checkIfListInitScroll() {
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                public void onGlobalLayout() {
                    final int i;
                    MaterialDialog.this.recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    MaterialDialog materialDialog = MaterialDialog.this;
                    ListType listType = materialDialog.listType;
                    ListType listType2 = ListType.SINGLE;
                    if (listType == listType2 || listType == ListType.MULTI) {
                        if (listType == listType2) {
                            i = materialDialog.builder.selectedIndex;
                            if (i < 0) {
                                return;
                            }
                        } else {
                            List list = materialDialog.selectedIndicesList;
                            if (list != null && list.size() != 0) {
                                Collections.sort(MaterialDialog.this.selectedIndicesList);
                                i = ((Integer) MaterialDialog.this.selectedIndicesList.get(0)).intValue();
                            } else {
                                return;
                            }
                        }
                        MaterialDialog.this.recyclerView.post(new Runnable() {
                            public void run() {
                                MaterialDialog.this.recyclerView.requestFocus();
                                MaterialDialog.this.builder.layoutManager.scrollToPosition(i);
                            }
                        });
                    }
                }
            });
        }
    }

    /* access modifiers changed from: package-private */
    public final void invalidateList() {
        if (this.recyclerView != null) {
            ArrayList arrayList = this.builder.items;
            if ((arrayList != null && arrayList.size() != 0) || this.builder.adapter != null) {
                Builder builder2 = this.builder;
                if (builder2.layoutManager == null) {
                    builder2.layoutManager = new LinearLayoutManager(getContext());
                }
                if (this.recyclerView.getLayoutManager() == null) {
                    this.recyclerView.setLayoutManager(this.builder.layoutManager);
                }
                this.recyclerView.setAdapter(this.builder.adapter);
                if (this.listType != null) {
                    ((DefaultRvAdapter) this.builder.adapter).setCallback(this);
                }
            }
        }
    }

    public boolean onItemSelected(MaterialDialog materialDialog, View view, int i, CharSequence charSequence, boolean z) {
        Builder builder2;
        ListCallback listCallback;
        boolean z2 = false;
        if (!view.isEnabled()) {
            return false;
        }
        ListType listType2 = this.listType;
        if (listType2 == null || listType2 == ListType.REGULAR) {
            if (this.builder.autoDismiss) {
                dismiss();
            }
            if (!z && (listCallback = builder2.listCallback) != null) {
                listCallback.onSelection(this, view, i, (CharSequence) (builder2 = this.builder).items.get(i));
            }
            if (z) {
                this.builder.getClass();
            }
        } else if (listType2 == ListType.MULTI) {
            CheckBox checkBox = (CheckBox) view.findViewById(R$id.md_control);
            if (!checkBox.isEnabled()) {
                return false;
            }
            if (!this.selectedIndicesList.contains(Integer.valueOf(i))) {
                this.selectedIndicesList.add(Integer.valueOf(i));
                if (!this.builder.alwaysCallMultiChoiceCallback) {
                    checkBox.setChecked(true);
                } else if (sendMultiChoiceCallback()) {
                    checkBox.setChecked(true);
                } else {
                    this.selectedIndicesList.remove(Integer.valueOf(i));
                }
            } else {
                this.selectedIndicesList.remove(Integer.valueOf(i));
                if (!this.builder.alwaysCallMultiChoiceCallback) {
                    checkBox.setChecked(false);
                } else if (sendMultiChoiceCallback()) {
                    checkBox.setChecked(false);
                } else {
                    this.selectedIndicesList.add(Integer.valueOf(i));
                }
            }
        } else if (listType2 == ListType.SINGLE) {
            RadioButton radioButton = (RadioButton) view.findViewById(R$id.md_control);
            if (!radioButton.isEnabled()) {
                return false;
            }
            Builder builder3 = this.builder;
            int i2 = builder3.selectedIndex;
            if (builder3.autoDismiss && builder3.positiveText == null) {
                dismiss();
                this.builder.selectedIndex = i;
                sendSingleChoiceCallback(view);
            } else if (builder3.alwaysCallSingleChoiceCallback) {
                builder3.selectedIndex = i;
                z2 = sendSingleChoiceCallback(view);
                this.builder.selectedIndex = i2;
            } else {
                z2 = true;
            }
            if (z2) {
                this.builder.selectedIndex = i;
                radioButton.setChecked(true);
                this.builder.adapter.notifyItemChanged(i2);
                this.builder.adapter.notifyItemChanged(i);
            }
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public final Drawable getListSelector() {
        Builder builder2 = this.builder;
        if (builder2.listSelector != 0) {
            return ResourcesCompat.getDrawable(builder2.context.getResources(), this.builder.listSelector, (Resources.Theme) null);
        }
        Drawable resolveDrawable = DialogUtils.resolveDrawable(builder2.context, R$attr.md_list_selector);
        if (resolveDrawable != null) {
            return resolveDrawable;
        }
        return DialogUtils.resolveDrawable(getContext(), R$attr.md_list_selector);
    }

    public boolean isPromptCheckBoxChecked() {
        CheckBox checkBox = this.checkBoxPrompt;
        return checkBox != null && checkBox.isChecked();
    }

    /* access modifiers changed from: package-private */
    public Drawable getButtonSelector(DialogAction dialogAction, boolean z) {
        if (z) {
            Builder builder2 = this.builder;
            if (builder2.btnSelectorStacked != 0) {
                return ResourcesCompat.getDrawable(builder2.context.getResources(), this.builder.btnSelectorStacked, (Resources.Theme) null);
            }
            Drawable resolveDrawable = DialogUtils.resolveDrawable(builder2.context, R$attr.md_btn_stacked_selector);
            if (resolveDrawable != null) {
                return resolveDrawable;
            }
            return DialogUtils.resolveDrawable(getContext(), R$attr.md_btn_stacked_selector);
        }
        int i = AnonymousClass4.$SwitchMap$com$afollestad$materialdialogs$DialogAction[dialogAction.ordinal()];
        if (i == 1) {
            Builder builder3 = this.builder;
            if (builder3.btnSelectorNeutral != 0) {
                return ResourcesCompat.getDrawable(builder3.context.getResources(), this.builder.btnSelectorNeutral, (Resources.Theme) null);
            }
            Drawable resolveDrawable2 = DialogUtils.resolveDrawable(builder3.context, R$attr.md_btn_neutral_selector);
            if (resolveDrawable2 != null) {
                return resolveDrawable2;
            }
            Drawable resolveDrawable3 = DialogUtils.resolveDrawable(getContext(), R$attr.md_btn_neutral_selector);
            RippleHelper.applyColor(resolveDrawable3, this.builder.buttonRippleColor);
            return resolveDrawable3;
        } else if (i != 2) {
            Builder builder4 = this.builder;
            if (builder4.btnSelectorPositive != 0) {
                return ResourcesCompat.getDrawable(builder4.context.getResources(), this.builder.btnSelectorPositive, (Resources.Theme) null);
            }
            Drawable resolveDrawable4 = DialogUtils.resolveDrawable(builder4.context, R$attr.md_btn_positive_selector);
            if (resolveDrawable4 != null) {
                return resolveDrawable4;
            }
            Drawable resolveDrawable5 = DialogUtils.resolveDrawable(getContext(), R$attr.md_btn_positive_selector);
            RippleHelper.applyColor(resolveDrawable5, this.builder.buttonRippleColor);
            return resolveDrawable5;
        } else {
            Builder builder5 = this.builder;
            if (builder5.btnSelectorNegative != 0) {
                return ResourcesCompat.getDrawable(builder5.context.getResources(), this.builder.btnSelectorNegative, (Resources.Theme) null);
            }
            Drawable resolveDrawable6 = DialogUtils.resolveDrawable(builder5.context, R$attr.md_btn_negative_selector);
            if (resolveDrawable6 != null) {
                return resolveDrawable6;
            }
            Drawable resolveDrawable7 = DialogUtils.resolveDrawable(getContext(), R$attr.md_btn_negative_selector);
            RippleHelper.applyColor(resolveDrawable7, this.builder.buttonRippleColor);
            return resolveDrawable7;
        }
    }

    private boolean sendSingleChoiceCallback(View view) {
        CharSequence charSequence;
        Builder builder2 = this.builder;
        if (builder2.listCallbackSingleChoice == null) {
            return false;
        }
        int i = builder2.selectedIndex;
        if (i < 0 || i >= builder2.items.size()) {
            charSequence = null;
        } else {
            Builder builder3 = this.builder;
            charSequence = (CharSequence) builder3.items.get(builder3.selectedIndex);
        }
        Builder builder4 = this.builder;
        return builder4.listCallbackSingleChoice.onSelection(this, view, builder4.selectedIndex, charSequence);
    }

    private boolean sendMultiChoiceCallback() {
        if (this.builder.listCallbackMultiChoice == null) {
            return false;
        }
        Collections.sort(this.selectedIndicesList);
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.selectedIndicesList) {
            if (num.intValue() >= 0 && num.intValue() <= this.builder.items.size() - 1) {
                arrayList.add(this.builder.items.get(num.intValue()));
            }
        }
        ListCallbackMultiChoice listCallbackMultiChoice = this.builder.listCallbackMultiChoice;
        List list = this.selectedIndicesList;
        return listCallbackMultiChoice.onSelection(this, (Integer[]) list.toArray(new Integer[list.size()]), (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]));
    }

    public final void onClick(View view) {
        EditText editText;
        DialogAction dialogAction = (DialogAction) view.getTag();
        int i = AnonymousClass4.$SwitchMap$com$afollestad$materialdialogs$DialogAction[dialogAction.ordinal()];
        if (i == 1) {
            this.builder.getClass();
            SingleButtonCallback singleButtonCallback = this.builder.onNeutralCallback;
            if (singleButtonCallback != null) {
                singleButtonCallback.onClick(this, dialogAction);
            }
            if (this.builder.autoDismiss) {
                dismiss();
            }
        } else if (i == 2) {
            this.builder.getClass();
            SingleButtonCallback singleButtonCallback2 = this.builder.onNegativeCallback;
            if (singleButtonCallback2 != null) {
                singleButtonCallback2.onClick(this, dialogAction);
            }
            if (this.builder.autoDismiss) {
                cancel();
            }
        } else if (i == 3) {
            this.builder.getClass();
            SingleButtonCallback singleButtonCallback3 = this.builder.onPositiveCallback;
            if (singleButtonCallback3 != null) {
                singleButtonCallback3.onClick(this, dialogAction);
            }
            if (!this.builder.alwaysCallSingleChoiceCallback) {
                sendSingleChoiceCallback(view);
            }
            if (!this.builder.alwaysCallMultiChoiceCallback) {
                sendMultiChoiceCallback();
            }
            Builder builder2 = this.builder;
            InputCallback inputCallback = builder2.inputCallback;
            if (!(inputCallback == null || (editText = this.input) == null || builder2.alwaysCallInputCallback)) {
                inputCallback.onInput(this, editText.getText());
            }
            if (this.builder.autoDismiss) {
                dismiss();
            }
        }
        SingleButtonCallback singleButtonCallback4 = this.builder.onAnyCallback;
        if (singleButtonCallback4 != null) {
            singleButtonCallback4.onClick(this, dialogAction);
        }
    }

    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
            throw new DialogException("Bad window token, you cannot show a dialog before an Activity is created or after it's hidden.");
        }
    }

    public final MDButton getActionButton(DialogAction dialogAction) {
        int i = AnonymousClass4.$SwitchMap$com$afollestad$materialdialogs$DialogAction[dialogAction.ordinal()];
        if (i == 1) {
            return this.neutralButton;
        }
        if (i != 2) {
            return this.positiveButton;
        }
        return this.negativeButton;
    }

    public final View getView() {
        return this.view;
    }

    public final EditText getInputEditText() {
        return this.input;
    }

    public final void setTitle(CharSequence charSequence) {
        this.title.setText(charSequence);
    }

    public final void setTitle(int i) {
        setTitle((CharSequence) this.builder.context.getString(i));
    }

    public void clearSelectedIndices() {
        clearSelectedIndices(true);
    }

    public void clearSelectedIndices(boolean z) {
        ListType listType2 = this.listType;
        if (listType2 == null || listType2 != ListType.MULTI) {
            throw new IllegalStateException("You can only use clearSelectedIndices() with multi choice list dialogs.");
        }
        RecyclerView.Adapter adapter = this.builder.adapter;
        if (adapter == null || !(adapter instanceof DefaultRvAdapter)) {
            throw new IllegalStateException("You can only use clearSelectedIndices() with the default adapter implementation.");
        }
        List list = this.selectedIndicesList;
        if (list != null) {
            list.clear();
        }
        this.builder.adapter.notifyDataSetChanged();
        if (z && this.builder.listCallbackMultiChoice != null) {
            sendMultiChoiceCallback();
        }
    }

    public final void onShow(DialogInterface dialogInterface) {
        if (this.input != null) {
            DialogUtils.showKeyboard(this, this.builder);
            if (this.input.getText().length() > 0) {
                EditText editText = this.input;
                editText.setSelection(editText.getText().length());
            }
        }
        super.onShow(dialogInterface);
    }

    /* access modifiers changed from: package-private */
    public void setInternalInputCallback() {
        EditText editText = this.input;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() {
                public void afterTextChanged(Editable editable) {
                }

                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    int length = charSequence.toString().length();
                    MaterialDialog materialDialog = MaterialDialog.this;
                    boolean z = false;
                    if (!materialDialog.builder.inputAllowEmpty) {
                        if (length == 0) {
                            z = true;
                        }
                        materialDialog.getActionButton(DialogAction.POSITIVE).setEnabled(!z);
                    }
                    MaterialDialog.this.invalidateInputMinMaxIndicator(length, z);
                    MaterialDialog materialDialog2 = MaterialDialog.this;
                    Builder builder = materialDialog2.builder;
                    if (builder.alwaysCallInputCallback) {
                        builder.inputCallback.onInput(materialDialog2, charSequence);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: package-private */
    public void invalidateInputMinMaxIndicator(int i, boolean z) {
        Builder builder2;
        int i2;
        TextView textView = this.inputMinMax;
        if (textView != null) {
            boolean z2 = false;
            if (this.builder.inputMaxLength > 0) {
                textView.setText(String.format(Locale.getDefault(), "%d/%d", new Object[]{Integer.valueOf(i), Integer.valueOf(this.builder.inputMaxLength)}));
                this.inputMinMax.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if ((z && i == 0) || (((i2 = builder2.inputMaxLength) > 0 && i > i2) || i < (builder2 = this.builder).inputMinLength)) {
                z2 = true;
            }
            Builder builder3 = this.builder;
            int i3 = z2 ? builder3.inputRangeErrorColor : builder3.contentColor;
            Builder builder4 = this.builder;
            int i4 = z2 ? builder4.inputRangeErrorColor : builder4.widgetColor;
            if (this.builder.inputMaxLength > 0) {
                this.inputMinMax.setTextColor(i3);
            }
            MDTintHelper.setTint(this.input, i4);
            getActionButton(DialogAction.POSITIVE).setEnabled(!z2);
        }
    }

    public void dismiss() {
        if (this.input != null) {
            DialogUtils.hideKeyboard(this, this.builder);
        }
        super.dismiss();
    }

    /* renamed from: com.afollestad.materialdialogs.MaterialDialog$4  reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$afollestad$materialdialogs$DialogAction;
        static final /* synthetic */ int[] $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        static {
            /*
                com.afollestad.materialdialogs.MaterialDialog$ListType[] r0 = com.afollestad.materialdialogs.MaterialDialog.ListType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType = r0
                r1 = 1
                com.afollestad.materialdialogs.MaterialDialog$ListType r2 = com.afollestad.materialdialogs.MaterialDialog.ListType.REGULAR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.afollestad.materialdialogs.MaterialDialog$ListType r3 = com.afollestad.materialdialogs.MaterialDialog.ListType.SINGLE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = $SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.afollestad.materialdialogs.MaterialDialog$ListType r4 = com.afollestad.materialdialogs.MaterialDialog.ListType.MULTI     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.afollestad.materialdialogs.DialogAction[] r3 = com.afollestad.materialdialogs.DialogAction.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                $SwitchMap$com$afollestad$materialdialogs$DialogAction = r3
                com.afollestad.materialdialogs.DialogAction r4 = com.afollestad.materialdialogs.DialogAction.NEUTRAL     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = $SwitchMap$com$afollestad$materialdialogs$DialogAction     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.afollestad.materialdialogs.DialogAction r3 = com.afollestad.materialdialogs.DialogAction.NEGATIVE     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = $SwitchMap$com$afollestad$materialdialogs$DialogAction     // Catch:{ NoSuchFieldError -> 0x004d }
                com.afollestad.materialdialogs.DialogAction r1 = com.afollestad.materialdialogs.DialogAction.POSITIVE     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.afollestad.materialdialogs.MaterialDialog.AnonymousClass4.<clinit>():void");
        }
    }

    enum ListType {
        REGULAR,
        SINGLE,
        MULTI;

        public static int getLayoutForType(ListType listType) {
            int i = AnonymousClass4.$SwitchMap$com$afollestad$materialdialogs$MaterialDialog$ListType[listType.ordinal()];
            if (i == 1) {
                return R$layout.md_listitem;
            }
            if (i == 2) {
                return R$layout.md_listitem_singlechoice;
            }
            if (i == 3) {
                return R$layout.md_listitem_multichoice;
            }
            throw new IllegalArgumentException("Not a valid list type");
        }
    }

    private static class DialogException extends WindowManager.BadTokenException {
        DialogException(String str) {
            super(str);
        }
    }

    public static class Builder {
        protected RecyclerView.Adapter adapter;
        protected boolean alwaysCallInputCallback;
        protected boolean alwaysCallMultiChoiceCallback;
        protected boolean alwaysCallSingleChoiceCallback;
        protected boolean autoDismiss;
        protected int backgroundColor;
        protected int btnSelectorNegative;
        protected int btnSelectorNeutral;
        protected int btnSelectorPositive;
        protected int btnSelectorStacked;
        protected GravityEnum btnStackedGravity = GravityEnum.END;
        protected int buttonRippleColor;
        protected GravityEnum buttonsGravity;
        protected DialogInterface.OnCancelListener cancelListener;
        protected boolean cancelable;
        protected boolean canceledOnTouchOutside;
        protected CharSequence checkBoxPrompt;
        protected boolean checkBoxPromptInitiallyChecked;
        protected CompoundButton.OnCheckedChangeListener checkBoxPromptListener;
        protected ColorStateList choiceWidgetColor;
        protected CharSequence content;
        protected int contentColor;
        protected boolean contentColorSet;
        protected GravityEnum contentGravity;
        protected float contentLineSpacingMultiplier;
        protected final Context context;
        protected View customView;
        protected Integer[] disabledIndices;
        protected DialogInterface.OnDismissListener dismissListener;
        protected int dividerColor;
        protected boolean dividerColorSet;
        protected Drawable icon;
        protected boolean indeterminateIsHorizontalProgress;
        protected boolean indeterminateProgress;
        protected boolean inputAllowEmpty;
        protected InputCallback inputCallback;
        protected CharSequence inputHint;
        protected int inputMaxLength;
        protected int inputMinLength;
        protected CharSequence inputPrefill;
        protected int inputRangeErrorColor;
        protected int inputType;
        protected int itemColor;
        protected boolean itemColorSet;
        protected int[] itemIds;
        protected ArrayList items;
        protected GravityEnum itemsGravity;
        protected DialogInterface.OnKeyListener keyListener;
        protected RecyclerView.LayoutManager layoutManager;
        protected boolean limitIconToDefaultSize;
        protected ColorStateList linkColor;
        protected ListCallback listCallback;
        protected ListCallbackMultiChoice listCallbackMultiChoice;
        protected ListCallbackSingleChoice listCallbackSingleChoice;
        protected int listSelector;
        protected int maxIconSize;
        protected Typeface mediumFont;
        protected ColorStateList negativeColor;
        protected boolean negativeColorSet;
        protected boolean negativeFocus;
        protected CharSequence negativeText;
        protected ColorStateList neutralColor;
        protected boolean neutralColorSet;
        protected boolean neutralFocus;
        protected CharSequence neutralText;
        protected SingleButtonCallback onAnyCallback;
        protected SingleButtonCallback onNegativeCallback;
        protected SingleButtonCallback onNeutralCallback;
        protected SingleButtonCallback onPositiveCallback;
        protected ColorStateList positiveColor;
        protected boolean positiveColorSet;
        protected boolean positiveFocus;
        protected CharSequence positiveText;
        protected int progress;
        protected int progressMax;
        protected String progressNumberFormat;
        protected NumberFormat progressPercentFormat;
        protected Typeface regularFont;
        protected int selectedIndex;
        protected Integer[] selectedIndices;
        protected DialogInterface.OnShowListener showListener;
        protected boolean showMinMax;
        protected StackingBehavior stackingBehavior;
        protected Theme theme;
        protected CharSequence title;
        protected int titleColor;
        protected boolean titleColorSet;
        protected GravityEnum titleGravity;
        protected int widgetColor;
        protected boolean widgetColorSet;
        protected boolean wrapCustomViewInScroll;

        public Builder(Context context2) {
            GravityEnum gravityEnum = GravityEnum.START;
            this.titleGravity = gravityEnum;
            this.contentGravity = gravityEnum;
            this.itemsGravity = gravityEnum;
            this.buttonsGravity = gravityEnum;
            this.buttonRippleColor = 0;
            this.titleColor = -1;
            this.contentColor = -1;
            this.alwaysCallMultiChoiceCallback = false;
            this.alwaysCallSingleChoiceCallback = false;
            Theme theme2 = Theme.LIGHT;
            this.theme = theme2;
            this.cancelable = true;
            this.canceledOnTouchOutside = true;
            this.contentLineSpacingMultiplier = 1.2f;
            this.selectedIndex = -1;
            this.selectedIndices = null;
            this.disabledIndices = null;
            this.autoDismiss = true;
            this.maxIconSize = -1;
            this.progress = -2;
            this.progressMax = 0;
            this.inputType = -1;
            this.inputMinLength = -1;
            this.inputMaxLength = -1;
            this.inputRangeErrorColor = 0;
            this.titleColorSet = false;
            this.contentColorSet = false;
            this.itemColorSet = false;
            this.positiveColorSet = false;
            this.neutralColorSet = false;
            this.negativeColorSet = false;
            this.widgetColorSet = false;
            this.dividerColorSet = false;
            this.context = context2;
            int resolveColor = DialogUtils.resolveColor(context2, R$attr.colorAccent, DialogUtils.getColor(context2, R$color.md_material_blue_600));
            this.widgetColor = resolveColor;
            int resolveColor2 = DialogUtils.resolveColor(context2, 16843829, resolveColor);
            this.widgetColor = resolveColor2;
            this.positiveColor = DialogUtils.getActionTextStateList(context2, resolveColor2);
            this.negativeColor = DialogUtils.getActionTextStateList(context2, this.widgetColor);
            this.neutralColor = DialogUtils.getActionTextStateList(context2, this.widgetColor);
            this.linkColor = DialogUtils.getActionTextStateList(context2, DialogUtils.resolveColor(context2, R$attr.md_link_color, this.widgetColor));
            this.buttonRippleColor = DialogUtils.resolveColor(context2, R$attr.md_btn_ripple_color, DialogUtils.resolveColor(context2, R$attr.colorControlHighlight, DialogUtils.resolveColor(context2, 16843820)));
            this.progressPercentFormat = NumberFormat.getPercentInstance();
            this.progressNumberFormat = "%1d/%2d";
            this.theme = !DialogUtils.isColorDark(DialogUtils.resolveColor(context2, 16842806)) ? Theme.DARK : theme2;
            checkSingleton();
            this.titleGravity = DialogUtils.resolveGravityEnum(context2, R$attr.md_title_gravity, this.titleGravity);
            this.contentGravity = DialogUtils.resolveGravityEnum(context2, R$attr.md_content_gravity, this.contentGravity);
            this.btnStackedGravity = DialogUtils.resolveGravityEnum(context2, R$attr.md_btnstacked_gravity, this.btnStackedGravity);
            this.itemsGravity = DialogUtils.resolveGravityEnum(context2, R$attr.md_items_gravity, this.itemsGravity);
            this.buttonsGravity = DialogUtils.resolveGravityEnum(context2, R$attr.md_buttons_gravity, this.buttonsGravity);
            try {
                typeface(DialogUtils.resolveString(context2, R$attr.md_medium_font), DialogUtils.resolveString(context2, R$attr.md_regular_font));
            } catch (Throwable unused) {
            }
            if (this.mediumFont == null) {
                try {
                    this.mediumFont = Typeface.create("sans-serif-medium", 0);
                } catch (Throwable unused2) {
                    this.mediumFont = Typeface.DEFAULT_BOLD;
                }
            }
            if (this.regularFont == null) {
                try {
                    this.regularFont = Typeface.create("sans-serif", 0);
                } catch (Throwable unused3) {
                    Typeface typeface = Typeface.SANS_SERIF;
                    this.regularFont = typeface;
                    if (typeface == null) {
                        this.regularFont = Typeface.DEFAULT;
                    }
                }
            }
        }

        public final Context getContext() {
            return this.context;
        }

        public final int getItemColor() {
            return this.itemColor;
        }

        public final Typeface getRegularFont() {
            return this.regularFont;
        }

        private void checkSingleton() {
            if (ThemeSingleton.get(false) != null) {
                ThemeSingleton themeSingleton = ThemeSingleton.get();
                if (themeSingleton.darkTheme) {
                    this.theme = Theme.DARK;
                }
                int i = themeSingleton.titleColor;
                if (i != 0) {
                    this.titleColor = i;
                }
                int i2 = themeSingleton.contentColor;
                if (i2 != 0) {
                    this.contentColor = i2;
                }
                ColorStateList colorStateList = themeSingleton.positiveColor;
                if (colorStateList != null) {
                    this.positiveColor = colorStateList;
                }
                ColorStateList colorStateList2 = themeSingleton.neutralColor;
                if (colorStateList2 != null) {
                    this.neutralColor = colorStateList2;
                }
                ColorStateList colorStateList3 = themeSingleton.negativeColor;
                if (colorStateList3 != null) {
                    this.negativeColor = colorStateList3;
                }
                int i3 = themeSingleton.itemColor;
                if (i3 != 0) {
                    this.itemColor = i3;
                }
                Drawable drawable = themeSingleton.icon;
                if (drawable != null) {
                    this.icon = drawable;
                }
                int i4 = themeSingleton.backgroundColor;
                if (i4 != 0) {
                    this.backgroundColor = i4;
                }
                int i5 = themeSingleton.dividerColor;
                if (i5 != 0) {
                    this.dividerColor = i5;
                }
                int i6 = themeSingleton.btnSelectorStacked;
                if (i6 != 0) {
                    this.btnSelectorStacked = i6;
                }
                int i7 = themeSingleton.listSelector;
                if (i7 != 0) {
                    this.listSelector = i7;
                }
                int i8 = themeSingleton.btnSelectorPositive;
                if (i8 != 0) {
                    this.btnSelectorPositive = i8;
                }
                int i9 = themeSingleton.btnSelectorNeutral;
                if (i9 != 0) {
                    this.btnSelectorNeutral = i9;
                }
                int i10 = themeSingleton.btnSelectorNegative;
                if (i10 != 0) {
                    this.btnSelectorNegative = i10;
                }
                int i11 = themeSingleton.widgetColor;
                if (i11 != 0) {
                    this.widgetColor = i11;
                }
                ColorStateList colorStateList4 = themeSingleton.linkColor;
                if (colorStateList4 != null) {
                    this.linkColor = colorStateList4;
                }
                this.titleGravity = themeSingleton.titleGravity;
                this.contentGravity = themeSingleton.contentGravity;
                this.btnStackedGravity = themeSingleton.btnStackedGravity;
                this.itemsGravity = themeSingleton.itemsGravity;
                this.buttonsGravity = themeSingleton.buttonsGravity;
            }
        }

        public Builder title(CharSequence charSequence) {
            this.title = charSequence;
            return this;
        }

        public Builder titleGravity(GravityEnum gravityEnum) {
            this.titleGravity = gravityEnum;
            return this;
        }

        public Builder titleColor(int i) {
            this.titleColor = i;
            this.titleColorSet = true;
            return this;
        }

        public Builder typeface(String str, String str2) {
            if (str != null && !str.trim().isEmpty()) {
                Typeface typeface = TypefaceHelper.get(this.context, str);
                this.mediumFont = typeface;
                if (typeface == null) {
                    throw new IllegalArgumentException("No font asset found for \"" + str + "\"");
                }
            }
            if (str2 != null && !str2.trim().isEmpty()) {
                Typeface typeface2 = TypefaceHelper.get(this.context, str2);
                this.regularFont = typeface2;
                if (typeface2 == null) {
                    throw new IllegalArgumentException("No font asset found for \"" + str2 + "\"");
                }
            }
            return this;
        }

        public Builder content(CharSequence charSequence) {
            if (this.customView == null) {
                this.content = charSequence;
                return this;
            }
            throw new IllegalStateException("You cannot set content() when you're using a custom view.");
        }

        public Builder contentColor(int i) {
            this.contentColor = i;
            this.contentColorSet = true;
            return this;
        }

        public Builder contentGravity(GravityEnum gravityEnum) {
            this.contentGravity = gravityEnum;
            return this;
        }

        public Builder items(CharSequence... charSequenceArr) {
            if (this.customView == null) {
                ArrayList arrayList = new ArrayList();
                this.items = arrayList;
                Collections.addAll(arrayList, charSequenceArr);
                return this;
            }
            throw new IllegalStateException("You cannot set items() when you're using a custom view.");
        }

        public Builder itemsCallback(ListCallback listCallback2) {
            this.listCallback = listCallback2;
            this.listCallbackSingleChoice = null;
            this.listCallbackMultiChoice = null;
            return this;
        }

        public Builder itemsGravity(GravityEnum gravityEnum) {
            this.itemsGravity = gravityEnum;
            return this;
        }

        public Builder buttonsGravity(GravityEnum gravityEnum) {
            this.buttonsGravity = gravityEnum;
            return this;
        }

        public Builder itemsCallbackSingleChoice(int i, ListCallbackSingleChoice listCallbackSingleChoice2) {
            this.selectedIndex = i;
            this.listCallback = null;
            this.listCallbackSingleChoice = listCallbackSingleChoice2;
            this.listCallbackMultiChoice = null;
            return this;
        }

        public Builder alwaysCallSingleChoiceCallback() {
            this.alwaysCallSingleChoiceCallback = true;
            return this;
        }

        public Builder itemsCallbackMultiChoice(Integer[] numArr, ListCallbackMultiChoice listCallbackMultiChoice2) {
            this.selectedIndices = numArr;
            this.listCallback = null;
            this.listCallbackSingleChoice = null;
            this.listCallbackMultiChoice = listCallbackMultiChoice2;
            return this;
        }

        public Builder alwaysCallMultiChoiceCallback() {
            this.alwaysCallMultiChoiceCallback = true;
            return this;
        }

        public Builder positiveText(CharSequence charSequence) {
            this.positiveText = charSequence;
            return this;
        }

        public Builder positiveColor(int i) {
            return positiveColor(DialogUtils.getActionTextStateList(this.context, i));
        }

        public Builder positiveColor(ColorStateList colorStateList) {
            this.positiveColor = colorStateList;
            this.positiveColorSet = true;
            return this;
        }

        public Builder neutralText(CharSequence charSequence) {
            this.neutralText = charSequence;
            return this;
        }

        public Builder negativeColor(int i) {
            return negativeColor(DialogUtils.getActionTextStateList(this.context, i));
        }

        public Builder negativeColor(ColorStateList colorStateList) {
            this.negativeColor = colorStateList;
            this.negativeColorSet = true;
            return this;
        }

        public Builder negativeText(CharSequence charSequence) {
            this.negativeText = charSequence;
            return this;
        }

        public Builder neutralColor(int i) {
            return neutralColor(DialogUtils.getActionTextStateList(this.context, i));
        }

        public Builder neutralColor(ColorStateList colorStateList) {
            this.neutralColor = colorStateList;
            this.neutralColorSet = true;
            return this;
        }

        public Builder linkColor(int i) {
            return linkColor(DialogUtils.getActionTextStateList(this.context, i));
        }

        public Builder linkColor(ColorStateList colorStateList) {
            this.linkColor = colorStateList;
            return this;
        }

        public Builder btnStackedGravity(GravityEnum gravityEnum) {
            this.btnStackedGravity = gravityEnum;
            return this;
        }

        public Builder checkBoxPrompt(CharSequence charSequence, boolean z, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
            this.checkBoxPrompt = charSequence;
            this.checkBoxPromptInitiallyChecked = z;
            this.checkBoxPromptListener = onCheckedChangeListener;
            return this;
        }

        public Builder progress(boolean z, int i) {
            if (this.customView == null) {
                if (z) {
                    this.indeterminateProgress = true;
                    this.progress = -2;
                } else {
                    this.indeterminateIsHorizontalProgress = false;
                    this.indeterminateProgress = false;
                    this.progress = -1;
                    this.progressMax = i;
                }
                return this;
            }
            throw new IllegalStateException("You cannot set progress() when you're using a custom view.");
        }

        public Builder progressIndeterminateStyle(boolean z) {
            this.indeterminateIsHorizontalProgress = z;
            return this;
        }

        public Builder widgetColor(int i) {
            this.widgetColor = i;
            this.widgetColorSet = true;
            return this;
        }

        public Builder backgroundColor(int i) {
            this.backgroundColor = i;
            return this;
        }

        public Builder onPositive(SingleButtonCallback singleButtonCallback) {
            this.onPositiveCallback = singleButtonCallback;
            return this;
        }

        public Builder onNegative(SingleButtonCallback singleButtonCallback) {
            this.onNegativeCallback = singleButtonCallback;
            return this;
        }

        public Builder onNeutral(SingleButtonCallback singleButtonCallback) {
            this.onNeutralCallback = singleButtonCallback;
            return this;
        }

        public Builder onAny(SingleButtonCallback singleButtonCallback) {
            this.onAnyCallback = singleButtonCallback;
            return this;
        }

        public Builder cancelable(boolean z) {
            this.cancelable = z;
            this.canceledOnTouchOutside = z;
            return this;
        }

        public Builder autoDismiss(boolean z) {
            this.autoDismiss = z;
            return this;
        }

        public Builder adapter(RecyclerView.Adapter adapter2, RecyclerView.LayoutManager layoutManager2) {
            if (this.customView != null) {
                throw new IllegalStateException("You cannot set adapter() when you're using a custom view.");
            } else if (layoutManager2 == null || (layoutManager2 instanceof LinearLayoutManager) || (layoutManager2 instanceof GridLayoutManager)) {
                this.adapter = adapter2;
                this.layoutManager = layoutManager2;
                return this;
            } else {
                throw new IllegalStateException("You can currently only use LinearLayoutManager and GridLayoutManager with this library.");
            }
        }

        public Builder showListener(DialogInterface.OnShowListener onShowListener) {
            this.showListener = onShowListener;
            return this;
        }

        public Builder dismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.dismissListener = onDismissListener;
            return this;
        }

        public Builder cancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.cancelListener = onCancelListener;
            return this;
        }

        public Builder stackingBehavior(StackingBehavior stackingBehavior2) {
            this.stackingBehavior = stackingBehavior2;
            return this;
        }

        public Builder input(CharSequence charSequence, CharSequence charSequence2, boolean z, InputCallback inputCallback2) {
            if (this.customView == null) {
                this.inputCallback = inputCallback2;
                this.inputHint = charSequence;
                this.inputPrefill = charSequence2;
                this.inputAllowEmpty = z;
                return this;
            }
            throw new IllegalStateException("You cannot set content() when you're using a custom view.");
        }

        public Builder inputType(int i) {
            this.inputType = i;
            return this;
        }

        public Builder inputRange(int i, int i2) {
            return inputRange(i, i2, 0);
        }

        public Builder inputRange(int i, int i2, int i3) {
            if (i >= 0) {
                this.inputMinLength = i;
                this.inputMaxLength = i2;
                if (i3 == 0) {
                    this.inputRangeErrorColor = DialogUtils.getColor(this.context, R$color.md_edittext_error);
                } else {
                    this.inputRangeErrorColor = i3;
                }
                if (this.inputMinLength > 0) {
                    this.inputAllowEmpty = false;
                }
                return this;
            }
            throw new IllegalArgumentException("Min length for input dialogs cannot be less than 0.");
        }

        public Builder alwaysCallInputCallback() {
            this.alwaysCallInputCallback = true;
            return this;
        }

        public MaterialDialog build() {
            return new MaterialDialog(this);
        }
    }
}
