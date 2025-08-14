package com.aakashns.reactnativedialogs.modules;

import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.simplelist.MaterialSimpleListAdapter;
import com.afollestad.materialdialogs.simplelist.MaterialSimpleListItem;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.module.annotations.ReactModule;
import org.bouncycastle.i18n.MessageBundle;

@ReactModule(name = "DialogAndroid")
public class DialogAndroid extends ReactContextBaseJavaModule {
    public static final String NAME = "DialogAndroid";
    MaterialDialog.Builder mBuilder;
    /* access modifiers changed from: private */
    public boolean mCallbackConsumed = false;
    MaterialDialog mDialog;
    MaterialDialog simple;

    public String getName() {
        return NAME;
    }

    public DialogAndroid(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0205, code lost:
        if (r0.equals("end") == false) goto L_0x020e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0207, code lost:
        r15.itemsGravity(com.afollestad.materialdialogs.GravityEnum.END);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x020e, code lost:
        r15.itemsGravity(com.afollestad.materialdialogs.GravityEnum.CENTER);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0215, code lost:
        r15 = r24;
        r2 = r25;
        r0 = r2.getString("titleGravity");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0223, code lost:
        if (r0.equals("start") == false) goto L_0x022c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0225, code lost:
        r15.titleGravity(com.afollestad.materialdialogs.GravityEnum.START);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0230, code lost:
        if (r0.equals("end") == false) goto L_0x0239;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0232, code lost:
        r15.titleGravity(com.afollestad.materialdialogs.GravityEnum.END);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0239, code lost:
        r15.titleGravity(com.afollestad.materialdialogs.GravityEnum.CENTER);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0240, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x024a, code lost:
        if (r2.hasKey("contentIsHtml") == false) goto L_0x0261;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0252, code lost:
        if (r2.getBoolean("contentIsHtml") == false) goto L_0x0261;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x0254, code lost:
        r15.content(android.text.Html.fromHtml(r2.getString("content")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0261, code lost:
        r15.content(r2.getString("content"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x026a, code lost:
        r15 = r24;
        r2 = r25;
        r15.contentColor(r2.getInt("contentColor"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0279, code lost:
        r15 = r24;
        r2 = r25;
        r0 = r2.getString("buttonsGravity");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x0287, code lost:
        if (r0.equals("start") == false) goto L_0x0290;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x0289, code lost:
        r15.buttonsGravity(com.afollestad.materialdialogs.GravityEnum.START);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x0294, code lost:
        if (r0.equals("end") == false) goto L_0x029d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0296, code lost:
        r15.buttonsGravity(com.afollestad.materialdialogs.GravityEnum.END);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x029d, code lost:
        r15.buttonsGravity(com.afollestad.materialdialogs.GravityEnum.CENTER);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x02a4, code lost:
        r15 = r24;
        r2 = r25;
        r15.negativeText(r2.getString("negativeText"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x02b3, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x02bd, code lost:
        if (r2.getBoolean("alwaysCallSingleChoiceCallback") == false) goto L_0x0314;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x02bf, code lost:
        r24.alwaysCallSingleChoiceCallback();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x02c3, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x02cd, code lost:
        if (r2.hasKey("checkboxDefaultValue") == false) goto L_0x02d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x02d5, code lost:
        if (r2.getBoolean("checkboxDefaultValue") == false) goto L_0x02d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x02d7, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x02d9, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x02da, code lost:
        r15.checkBoxPrompt(r2.getString("checkboxLabel"), r0, (android.widget.CompoundButton.OnCheckedChangeListener) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x02e3, code lost:
        r15 = r24;
        r2 = r25;
        r15.autoDismiss(r2.getBoolean("autoDismiss"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x02ef, code lost:
        r15 = r24;
        r2 = r25;
        r15.positiveText(r2.getString("positiveText"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x02fb, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0303, code lost:
        if (r2.getBoolean("alwaysCallInputCallback") == false) goto L_0x0314;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x0305, code lost:
        r24.alwaysCallInputCallback();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0309, code lost:
        r15 = r24;
        r2 = r25;
        r15.title(r2.getString(org.bouncycastle.i18n.MessageBundle.TITLE_ENTRY));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0314, code lost:
        r3 = r2;
        r1 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0318, code lost:
        r15 = r24;
        r2 = r25;
        r0 = r2.getArray("items");
        r1 = new java.lang.String[r0.size()];
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x032b, code lost:
        if (r3 >= r0.size()) goto L_0x0336;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x032d, code lost:
        r1[r3] = r0.getString(r3);
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0336, code lost:
        r15.items(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x033a, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0342, code lost:
        if (r2.getBoolean("rtl") == false) goto L_0x0314;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0344, code lost:
        r0 = com.afollestad.materialdialogs.GravityEnum.END;
        r15.titleGravity(r0);
        r15.itemsGravity(r0);
        r15.contentGravity(r0);
        r0 = com.afollestad.materialdialogs.GravityEnum.START;
        r15.buttonsGravity(r0);
        r15.btnStackedGravity(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0358, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0360, code lost:
        if (r2.getBoolean("forceStacking") == false) goto L_0x0365;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0362, code lost:
        r0 = com.afollestad.materialdialogs.StackingBehavior.ALWAYS;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0365, code lost:
        r0 = com.afollestad.materialdialogs.StackingBehavior.ADAPTIVE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x0367, code lost:
        r15.stackingBehavior(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x036b, code lost:
        r15 = r24;
        r2 = r25;
        r15.neutralColor(r2.getInt("neutralColor"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0377, code lost:
        r15 = r24;
        r2 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x037f, code lost:
        if (r2.getBoolean("alwaysCallMultiChoiceCallback") == false) goto L_0x0314;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0381, code lost:
        r24.alwaysCallMultiChoiceCallback();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0385, code lost:
        r1 = r24;
        r2 = r25;
        r1.negativeColor(r2.getInt("negativeColor"));
        r3 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0393, code lost:
        r1 = r24;
        r3 = r25;
        r1.widgetColor(r3.getInt("widgetColor"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x03a0, code lost:
        r1 = r24;
        r3 = r25;
        r0 = r3.getMap(r18);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x03b0, code lost:
        if (r0.hasKey("indeterminate") == false) goto L_0x03bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x03b8, code lost:
        if (r0.getBoolean("indeterminate") == false) goto L_0x03bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x03ba, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x03bc, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x03bd, code lost:
        if (r2 == false) goto L_0x0418;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x03bf, code lost:
        r1.progress(true, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x03ca, code lost:
        if (r0.hasKey("style") == false) goto L_0x03dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x03d8, code lost:
        if (r0.getString("style").equals("horizontal") == false) goto L_0x03dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x03da, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x03dc, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x03dd, code lost:
        if (r0 == false) goto L_0x0418;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x03df, code lost:
        r1.progressIndeterminateStyle(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x03e3, code lost:
        r1 = r24;
        r3 = r25;
        r1.positiveColor(r3.getInt(r17));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x03f1, code lost:
        r1 = r24;
        r3 = r25;
        r1.linkColor(r3.getInt(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x03fd, code lost:
        r1 = r24;
        r3 = r25;
        r1.progressIndeterminateStyle(r3.getBoolean(r19));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x040b, code lost:
        r1 = r24;
        r3 = r25;
        r1.titleColor(r3.getInt(r20));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0418, code lost:
        r0 = r1;
        r1 = r3;
        r2 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x004f, code lost:
        r0 = r18;
        r4 = r20;
        r18 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0178, code lost:
        r0 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0188, code lost:
        r18 = r4;
        r4 = r20;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01ae, code lost:
        r20 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b4, code lost:
        switch(r22) {
            case 0: goto L_0x040b;
            case 1: goto L_0x03fd;
            case 2: goto L_0x03f1;
            case 3: goto L_0x03e3;
            case 4: goto L_0x03a0;
            case 5: goto L_0x0393;
            case 6: goto L_0x0385;
            case 7: goto L_0x0377;
            case 8: goto L_0x036b;
            case 9: goto L_0x0358;
            case 10: goto L_0x033a;
            case 11: goto L_0x0318;
            case 12: goto L_0x0309;
            case 13: goto L_0x02fb;
            case 14: goto L_0x02ef;
            case 15: goto L_0x02e3;
            case 16: goto L_0x02c3;
            case 17: goto L_0x02b3;
            case 18: goto L_0x02a4;
            case 19: goto L_0x0279;
            case 20: goto L_0x026a;
            case 21: goto L_0x0240;
            case 22: goto L_0x0215;
            case 23: goto L_0x01ea;
            case 24: goto L_0x01db;
            case 25: goto L_0x01cc;
            case 26: goto L_0x01bd;
            default: goto L_0x01b7;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01b7, code lost:
        r1 = r24;
        r3 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01bd, code lost:
        r2 = r25;
        r15 = r24;
        r15.cancelable(r2.getBoolean("cancelable"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01cc, code lost:
        r15 = r24;
        r2 = r25;
        r15.neutralText(r2.getString("neutralText"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01db, code lost:
        r15 = r24;
        r2 = r25;
        r15.backgroundColor(r2.getInt("backgroundColor"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01ea, code lost:
        r15 = r24;
        r2 = r25;
        r0 = r2.getString("itemsGravity");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01f8, code lost:
        if (r0.equals("start") == false) goto L_0x0201;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01fa, code lost:
        r15.itemsGravity(com.afollestad.materialdialogs.GravityEnum.START);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.afollestad.materialdialogs.MaterialDialog.Builder applyOptions(com.afollestad.materialdialogs.MaterialDialog.Builder r24, com.facebook.react.bridge.ReadableMap r25) {
        /*
            r23 = this;
            r0 = r24
            r1 = r25
            com.facebook.react.bridge.ReadableMapKeySetIterator r2 = r25.keySetIterator()
        L_0x0008:
            boolean r3 = r2.hasNextKey()
            if (r3 == 0) goto L_0x041e
            java.lang.String r3 = r2.nextKey()
            r3.hashCode()
            int r4 = r3.hashCode()
            java.lang.String r5 = "checkboxLabel"
            java.lang.String r6 = "autoDismiss"
            java.lang.String r7 = "positiveText"
            java.lang.String r8 = "alwaysCallInputCallback"
            java.lang.String r9 = "title"
            java.lang.String r10 = "items"
            java.lang.String r11 = "rtl"
            java.lang.String r12 = "forceStacking"
            java.lang.String r13 = "neutralColor"
            java.lang.String r14 = "alwaysCallMultiChoiceCallback"
            java.lang.String r15 = "negativeColor"
            r16 = r2
            java.lang.String r2 = "widgetColor"
            java.lang.String r0 = "progress"
            java.lang.String r1 = "positiveColor"
            r17 = r1
            java.lang.String r1 = "linkColor"
            r18 = r1
            java.lang.String r1 = "progressIndeterminateStyle"
            r19 = r1
            java.lang.String r1 = "titleColor"
            r20 = r1
            java.lang.String r1 = "content"
            r21 = r0
            r22 = -1
            switch(r4) {
                case -1799367701: goto L_0x019f;
                case -1787286845: goto L_0x018d;
                case -1650295927: goto L_0x017b;
                case -1594885910: goto L_0x0169;
                case -1001078227: goto L_0x015d;
                case -949047425: goto L_0x0151;
                case -638219218: goto L_0x0145;
                case -633576366: goto L_0x0139;
                case -355162660: goto L_0x012d;
                case -184992667: goto L_0x0121;
                case 113258: goto L_0x0115;
                case 100526016: goto L_0x0109;
                case 110371416: goto L_0x00fd;
                case 175676962: goto L_0x00f1;
                case 226143942: goto L_0x00e5;
                case 280590811: goto L_0x00d9;
                case 289101041: goto L_0x00cd;
                case 321384475: goto L_0x00c1;
                case 395551490: goto L_0x00b5;
                case 742459277: goto L_0x00a9;
                case 805826154: goto L_0x009d;
                case 951530617: goto L_0x0093;
                case 1010439382: goto L_0x0087;
                case 1068690030: goto L_0x007b;
                case 1287124693: goto L_0x006f;
                case 1790155668: goto L_0x0063;
                case 1889007316: goto L_0x0057;
                default: goto L_0x004f;
            }
        L_0x004f:
            r0 = r18
            r4 = r20
            r18 = r21
            goto L_0x01ae
        L_0x0057:
            java.lang.String r4 = "cancelable"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0060
            goto L_0x004f
        L_0x0060:
            r22 = 26
            goto L_0x004f
        L_0x0063:
            java.lang.String r4 = "neutralText"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x006c
            goto L_0x004f
        L_0x006c:
            r22 = 25
            goto L_0x004f
        L_0x006f:
            java.lang.String r4 = "backgroundColor"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0078
            goto L_0x004f
        L_0x0078:
            r22 = 24
            goto L_0x004f
        L_0x007b:
            java.lang.String r4 = "itemsGravity"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0084
            goto L_0x004f
        L_0x0084:
            r22 = 23
            goto L_0x004f
        L_0x0087:
            java.lang.String r4 = "titleGravity"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0090
            goto L_0x004f
        L_0x0090:
            r22 = 22
            goto L_0x004f
        L_0x0093:
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L_0x009a
            goto L_0x004f
        L_0x009a:
            r22 = 21
            goto L_0x004f
        L_0x009d:
            java.lang.String r4 = "contentColor"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00a6
            goto L_0x004f
        L_0x00a6:
            r22 = 20
            goto L_0x004f
        L_0x00a9:
            java.lang.String r4 = "buttonsGravity"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00b2
            goto L_0x004f
        L_0x00b2:
            r22 = 19
            goto L_0x004f
        L_0x00b5:
            java.lang.String r4 = "negativeText"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00be
            goto L_0x004f
        L_0x00be:
            r22 = 18
            goto L_0x004f
        L_0x00c1:
            java.lang.String r4 = "alwaysCallSingleChoiceCallback"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00ca
            goto L_0x004f
        L_0x00ca:
            r22 = 17
            goto L_0x004f
        L_0x00cd:
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L_0x00d5
            goto L_0x004f
        L_0x00d5:
            r22 = 16
            goto L_0x004f
        L_0x00d9:
            boolean r3 = r3.equals(r6)
            if (r3 != 0) goto L_0x00e1
            goto L_0x004f
        L_0x00e1:
            r22 = 15
            goto L_0x004f
        L_0x00e5:
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L_0x00ed
            goto L_0x004f
        L_0x00ed:
            r22 = 14
            goto L_0x004f
        L_0x00f1:
            boolean r3 = r3.equals(r8)
            if (r3 != 0) goto L_0x00f9
            goto L_0x004f
        L_0x00f9:
            r22 = 13
            goto L_0x004f
        L_0x00fd:
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L_0x0105
            goto L_0x004f
        L_0x0105:
            r22 = 12
            goto L_0x004f
        L_0x0109:
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L_0x0111
            goto L_0x004f
        L_0x0111:
            r22 = 11
            goto L_0x004f
        L_0x0115:
            boolean r3 = r3.equals(r11)
            if (r3 != 0) goto L_0x011d
            goto L_0x004f
        L_0x011d:
            r22 = 10
            goto L_0x004f
        L_0x0121:
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L_0x0129
            goto L_0x004f
        L_0x0129:
            r22 = 9
            goto L_0x004f
        L_0x012d:
            boolean r3 = r3.equals(r13)
            if (r3 != 0) goto L_0x0135
            goto L_0x004f
        L_0x0135:
            r22 = 8
            goto L_0x004f
        L_0x0139:
            boolean r3 = r3.equals(r14)
            if (r3 != 0) goto L_0x0141
            goto L_0x004f
        L_0x0141:
            r22 = 7
            goto L_0x004f
        L_0x0145:
            boolean r3 = r3.equals(r15)
            if (r3 != 0) goto L_0x014d
            goto L_0x004f
        L_0x014d:
            r22 = 6
            goto L_0x004f
        L_0x0151:
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L_0x0159
            goto L_0x004f
        L_0x0159:
            r22 = 5
            goto L_0x004f
        L_0x015d:
            r4 = r21
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0166
            goto L_0x0178
        L_0x0166:
            r22 = 4
            goto L_0x0178
        L_0x0169:
            r0 = r17
            r4 = r21
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0174
            goto L_0x0176
        L_0x0174:
            r22 = 3
        L_0x0176:
            r17 = r0
        L_0x0178:
            r0 = r18
            goto L_0x0188
        L_0x017b:
            r0 = r18
            r4 = r21
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L_0x0186
            goto L_0x0188
        L_0x0186:
            r22 = 2
        L_0x0188:
            r18 = r4
            r4 = r20
            goto L_0x01ae
        L_0x018d:
            r0 = r18
            r4 = r19
            r18 = r21
            boolean r3 = r3.equals(r4)
            r4 = r20
            if (r3 != 0) goto L_0x019c
            goto L_0x01ae
        L_0x019c:
            r22 = 1
            goto L_0x01ae
        L_0x019f:
            r0 = r18
            r4 = r20
            r18 = r21
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x01ac
            goto L_0x01ae
        L_0x01ac:
            r22 = 0
        L_0x01ae:
            java.lang.String r3 = "end"
            r20 = r4
            java.lang.String r4 = "start"
            switch(r22) {
                case 0: goto L_0x040b;
                case 1: goto L_0x03fd;
                case 2: goto L_0x03f1;
                case 3: goto L_0x03e3;
                case 4: goto L_0x03a0;
                case 5: goto L_0x0393;
                case 6: goto L_0x0385;
                case 7: goto L_0x0377;
                case 8: goto L_0x036b;
                case 9: goto L_0x0358;
                case 10: goto L_0x033a;
                case 11: goto L_0x0318;
                case 12: goto L_0x0309;
                case 13: goto L_0x02fb;
                case 14: goto L_0x02ef;
                case 15: goto L_0x02e3;
                case 16: goto L_0x02c3;
                case 17: goto L_0x02b3;
                case 18: goto L_0x02a4;
                case 19: goto L_0x0279;
                case 20: goto L_0x026a;
                case 21: goto L_0x0240;
                case 22: goto L_0x0215;
                case 23: goto L_0x01ea;
                case 24: goto L_0x01db;
                case 25: goto L_0x01cc;
                case 26: goto L_0x01bd;
                default: goto L_0x01b7;
            }
        L_0x01b7:
            r1 = r24
            r3 = r25
            goto L_0x0418
        L_0x01bd:
            java.lang.String r0 = "cancelable"
            r2 = r25
            boolean r0 = r2.getBoolean(r0)
            r15 = r24
            r15.cancelable(r0)
            goto L_0x0314
        L_0x01cc:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "neutralText"
            java.lang.String r0 = r2.getString(r0)
            r15.neutralText(r0)
            goto L_0x0314
        L_0x01db:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "backgroundColor"
            int r0 = r2.getInt(r0)
            r15.backgroundColor(r0)
            goto L_0x0314
        L_0x01ea:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "itemsGravity"
            java.lang.String r0 = r2.getString(r0)
            boolean r1 = r0.equals(r4)
            if (r1 == 0) goto L_0x0201
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.START
            r15.itemsGravity(r0)
            goto L_0x0314
        L_0x0201:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x020e
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.END
            r15.itemsGravity(r0)
            goto L_0x0314
        L_0x020e:
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.CENTER
            r15.itemsGravity(r0)
            goto L_0x0314
        L_0x0215:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "titleGravity"
            java.lang.String r0 = r2.getString(r0)
            boolean r1 = r0.equals(r4)
            if (r1 == 0) goto L_0x022c
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.START
            r15.titleGravity(r0)
            goto L_0x0314
        L_0x022c:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x0239
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.END
            r15.titleGravity(r0)
            goto L_0x0314
        L_0x0239:
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.CENTER
            r15.titleGravity(r0)
            goto L_0x0314
        L_0x0240:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "contentIsHtml"
            boolean r0 = r2.hasKey(r0)
            if (r0 == 0) goto L_0x0261
            java.lang.String r0 = "contentIsHtml"
            boolean r0 = r2.getBoolean(r0)
            if (r0 == 0) goto L_0x0261
            java.lang.String r0 = r2.getString(r1)
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            r15.content(r0)
            goto L_0x0314
        L_0x0261:
            java.lang.String r0 = r2.getString(r1)
            r15.content(r0)
            goto L_0x0314
        L_0x026a:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "contentColor"
            int r0 = r2.getInt(r0)
            r15.contentColor(r0)
            goto L_0x0314
        L_0x0279:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "buttonsGravity"
            java.lang.String r0 = r2.getString(r0)
            boolean r1 = r0.equals(r4)
            if (r1 == 0) goto L_0x0290
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.START
            r15.buttonsGravity(r0)
            goto L_0x0314
        L_0x0290:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x029d
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.END
            r15.buttonsGravity(r0)
            goto L_0x0314
        L_0x029d:
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.CENTER
            r15.buttonsGravity(r0)
            goto L_0x0314
        L_0x02a4:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "negativeText"
            java.lang.String r0 = r2.getString(r0)
            r15.negativeText(r0)
            goto L_0x0314
        L_0x02b3:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "alwaysCallSingleChoiceCallback"
            boolean r0 = r2.getBoolean(r0)
            if (r0 == 0) goto L_0x0314
            r24.alwaysCallSingleChoiceCallback()
            goto L_0x0314
        L_0x02c3:
            r15 = r24
            r2 = r25
            java.lang.String r0 = "checkboxDefaultValue"
            boolean r0 = r2.hasKey(r0)
            if (r0 == 0) goto L_0x02d9
            java.lang.String r0 = "checkboxDefaultValue"
            boolean r0 = r2.getBoolean(r0)
            if (r0 == 0) goto L_0x02d9
            r0 = 1
            goto L_0x02da
        L_0x02d9:
            r0 = 0
        L_0x02da:
            java.lang.String r1 = r2.getString(r5)
            r3 = 0
            r15.checkBoxPrompt(r1, r0, r3)
            goto L_0x0314
        L_0x02e3:
            r15 = r24
            r2 = r25
            boolean r0 = r2.getBoolean(r6)
            r15.autoDismiss(r0)
            goto L_0x0314
        L_0x02ef:
            r15 = r24
            r2 = r25
            java.lang.String r0 = r2.getString(r7)
            r15.positiveText(r0)
            goto L_0x0314
        L_0x02fb:
            r15 = r24
            r2 = r25
            boolean r0 = r2.getBoolean(r8)
            if (r0 == 0) goto L_0x0314
            r24.alwaysCallInputCallback()
            goto L_0x0314
        L_0x0309:
            r15 = r24
            r2 = r25
            java.lang.String r0 = r2.getString(r9)
            r15.title(r0)
        L_0x0314:
            r3 = r2
            r1 = r15
            goto L_0x0418
        L_0x0318:
            r15 = r24
            r2 = r25
            com.facebook.react.bridge.ReadableArray r0 = r2.getArray(r10)
            int r1 = r0.size()
            java.lang.String[] r1 = new java.lang.String[r1]
            r3 = 0
        L_0x0327:
            int r4 = r0.size()
            if (r3 >= r4) goto L_0x0336
            java.lang.String r4 = r0.getString(r3)
            r1[r3] = r4
            int r3 = r3 + 1
            goto L_0x0327
        L_0x0336:
            r15.items(r1)
            goto L_0x0314
        L_0x033a:
            r15 = r24
            r2 = r25
            boolean r0 = r2.getBoolean(r11)
            if (r0 == 0) goto L_0x0314
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.END
            r15.titleGravity(r0)
            r15.itemsGravity(r0)
            r15.contentGravity(r0)
            com.afollestad.materialdialogs.GravityEnum r0 = com.afollestad.materialdialogs.GravityEnum.START
            r15.buttonsGravity(r0)
            r15.btnStackedGravity(r0)
            goto L_0x0314
        L_0x0358:
            r15 = r24
            r2 = r25
            boolean r0 = r2.getBoolean(r12)
            if (r0 == 0) goto L_0x0365
            com.afollestad.materialdialogs.StackingBehavior r0 = com.afollestad.materialdialogs.StackingBehavior.ALWAYS
            goto L_0x0367
        L_0x0365:
            com.afollestad.materialdialogs.StackingBehavior r0 = com.afollestad.materialdialogs.StackingBehavior.ADAPTIVE
        L_0x0367:
            r15.stackingBehavior(r0)
            goto L_0x0314
        L_0x036b:
            r15 = r24
            r2 = r25
            int r0 = r2.getInt(r13)
            r15.neutralColor((int) r0)
            goto L_0x0314
        L_0x0377:
            r15 = r24
            r2 = r25
            boolean r0 = r2.getBoolean(r14)
            if (r0 == 0) goto L_0x0314
            r24.alwaysCallMultiChoiceCallback()
            goto L_0x0314
        L_0x0385:
            r1 = r24
            r2 = r25
            int r0 = r2.getInt(r15)
            r1.negativeColor((int) r0)
            r3 = r2
            goto L_0x0418
        L_0x0393:
            r1 = r24
            r3 = r25
            int r0 = r3.getInt(r2)
            r1.widgetColor(r0)
            goto L_0x0418
        L_0x03a0:
            r1 = r24
            r3 = r25
            r0 = r18
            com.facebook.react.bridge.ReadableMap r0 = r3.getMap(r0)
            java.lang.String r2 = "indeterminate"
            boolean r2 = r0.hasKey(r2)
            if (r2 == 0) goto L_0x03bc
            java.lang.String r2 = "indeterminate"
            boolean r2 = r0.getBoolean(r2)
            if (r2 == 0) goto L_0x03bc
            r2 = 1
            goto L_0x03bd
        L_0x03bc:
            r2 = 0
        L_0x03bd:
            if (r2 == 0) goto L_0x0418
            r2 = 1
            r4 = 0
            r1.progress(r2, r4)
            java.lang.String r5 = "style"
            boolean r5 = r0.hasKey(r5)
            if (r5 == 0) goto L_0x03dc
            java.lang.String r5 = "style"
            java.lang.String r0 = r0.getString(r5)
            java.lang.String r5 = "horizontal"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x03dc
            r0 = r2
            goto L_0x03dd
        L_0x03dc:
            r0 = r4
        L_0x03dd:
            if (r0 == 0) goto L_0x0418
            r1.progressIndeterminateStyle(r0)
            goto L_0x0418
        L_0x03e3:
            r1 = r24
            r3 = r25
            r0 = r17
            int r0 = r3.getInt(r0)
            r1.positiveColor((int) r0)
            goto L_0x0418
        L_0x03f1:
            r1 = r24
            r3 = r25
            int r0 = r3.getInt(r0)
            r1.linkColor((int) r0)
            goto L_0x0418
        L_0x03fd:
            r1 = r24
            r3 = r25
            r0 = r19
            boolean r0 = r3.getBoolean(r0)
            r1.progressIndeterminateStyle(r0)
            goto L_0x0418
        L_0x040b:
            r1 = r24
            r3 = r25
            r0 = r20
            int r0 = r3.getInt(r0)
            r1.titleColor(r0)
        L_0x0418:
            r0 = r1
            r1 = r3
            r2 = r16
            goto L_0x0008
        L_0x041e:
            r1 = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aakashns.reactnativedialogs.modules.DialogAndroid.applyOptions(com.afollestad.materialdialogs.MaterialDialog$Builder, com.facebook.react.bridge.ReadableMap):com.afollestad.materialdialogs.MaterialDialog$Builder");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    @com.facebook.react.bridge.ReactMethod
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void show(com.facebook.react.bridge.ReadableMap r12, final com.facebook.react.bridge.Callback r13) {
        /*
            r11 = this;
            android.app.Activity r0 = r11.getCurrentActivity()
            java.lang.String r1 = "error"
            if (r0 != 0) goto L_0x0016
            java.lang.String r0 = "React Native Activity is null"
            java.lang.String r12 = r12.toString()
            java.lang.Object[] r12 = new java.lang.Object[]{r1, r0, r12}
            r13.invoke(r12)
            return
        L_0x0016:
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = new com.afollestad.materialdialogs.MaterialDialog$Builder
            android.app.Activity r2 = r11.getCurrentActivity()
            r0.<init>(r2)
            r11.mBuilder = r0
            r11.applyOptions(r0, r12)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = "onPositive"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x0036
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$1 r1 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$1
            r1.<init>(r13)
            r0.onPositive(r1)
        L_0x0036:
            java.lang.String r0 = "onNegative"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x0048
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$2 r1 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$2
            r1.<init>(r13)
            r0.onNegative(r1)
        L_0x0048:
            java.lang.String r0 = "onNeutral"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x005a
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$3 r1 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$3
            r1.<init>(r13)
            r0.onNeutral(r1)
        L_0x005a:
            java.lang.String r0 = "onAny"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x006c
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$4 r1 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$4
            r1.<init>(r13)
            r0.onAny(r1)
        L_0x006c:
            java.lang.String r0 = "itemsCallback"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x007e
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$5 r1 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$5
            r1.<init>(r13)
            r0.itemsCallback(r1)
        L_0x007e:
            java.lang.String r0 = "itemsCallbackSingleChoice"
            boolean r0 = r12.hasKey(r0)
            r1 = -1
            if (r0 == 0) goto L_0x009f
            java.lang.String r0 = "selectedIndex"
            boolean r2 = r12.hasKey(r0)
            if (r2 == 0) goto L_0x0094
            int r0 = r12.getInt(r0)
            goto L_0x0095
        L_0x0094:
            r0 = r1
        L_0x0095:
            com.afollestad.materialdialogs.MaterialDialog$Builder r2 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$6 r3 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$6
            r3.<init>(r13)
            r2.itemsCallbackSingleChoice(r0, r3)
        L_0x009f:
            java.lang.String r0 = "itemsCallbackMultiChoice"
            boolean r0 = r12.hasKey(r0)
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L_0x00f2
            java.lang.String r0 = "selectedIndices"
            boolean r4 = r12.hasKey(r0)
            if (r4 == 0) goto L_0x00cf
            com.facebook.react.bridge.ReadableArray r0 = r12.getArray(r0)
            int r4 = r0.size()
            java.lang.Integer[] r4 = new java.lang.Integer[r4]
            r5 = r3
        L_0x00bc:
            int r6 = r0.size()
            if (r5 >= r6) goto L_0x00d0
            int r6 = r0.getInt(r5)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r4[r5] = r6
            int r5 = r5 + 1
            goto L_0x00bc
        L_0x00cf:
            r4 = r2
        L_0x00d0:
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$7 r5 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$7
            r5.<init>(r13)
            r0.itemsCallbackMultiChoice(r4, r5)
            java.lang.String r0 = "multiChoiceClearButton"
            boolean r4 = r12.hasKey(r0)
            if (r4 == 0) goto L_0x00f2
            boolean r0 = r12.getBoolean(r0)
            if (r0 == 0) goto L_0x00f2
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$8 r4 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$8
            r4.<init>()
            r0.onNeutral(r4)
        L_0x00f2:
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$9 r4 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$9
            r4.<init>()
            r0.showListener(r4)
            java.lang.String r0 = "cancelListener"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x010e
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$10 r4 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$10
            r4.<init>(r13)
            r0.cancelListener(r4)
        L_0x010e:
            java.lang.String r0 = "dismissListener"
            boolean r0 = r12.hasKey(r0)
            if (r0 == 0) goto L_0x0120
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$11 r4 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$11
            r4.<init>(r13)
            r0.dismissListener(r4)
        L_0x0120:
            java.lang.String r0 = "input"
            boolean r4 = r12.hasKey(r0)
            if (r4 == 0) goto L_0x023a
            com.facebook.react.bridge.ReadableMap r0 = r12.getMap(r0)
            java.lang.String r4 = "hint"
            boolean r5 = r0.hasKey(r4)
            if (r5 == 0) goto L_0x0139
            java.lang.String r4 = r0.getString(r4)
            goto L_0x013a
        L_0x0139:
            r4 = r2
        L_0x013a:
            java.lang.String r5 = "prefill"
            boolean r6 = r0.hasKey(r5)
            if (r6 == 0) goto L_0x0146
            java.lang.String r2 = r0.getString(r5)
        L_0x0146:
            java.lang.String r5 = "allowEmptyInput"
            boolean r6 = r0.hasKey(r5)
            r7 = 1
            if (r6 == 0) goto L_0x0158
            boolean r5 = r0.getBoolean(r5)
            if (r5 == 0) goto L_0x0156
            goto L_0x0158
        L_0x0156:
            r5 = r3
            goto L_0x0159
        L_0x0158:
            r5 = r7
        L_0x0159:
            java.lang.String r6 = "keyboardType"
            boolean r8 = r0.hasKey(r6)
            if (r8 == 0) goto L_0x0211
            java.lang.String r6 = r0.getString(r6)
            r6.hashCode()
            int r8 = r6.hashCode()
            r9 = 3
            r10 = 2
            switch(r8) {
                case -2010681661: goto L_0x01c2;
                case -2000413939: goto L_0x01b7;
                case -1829355173: goto L_0x01ac;
                case -1380505577: goto L_0x01a1;
                case -1030161484: goto L_0x0196;
                case -393333745: goto L_0x018b;
                case 116079: goto L_0x017f;
                case 1216985755: goto L_0x0174;
                default: goto L_0x0171;
            }
        L_0x0171:
            r6 = r1
            goto L_0x01cc
        L_0x0174:
            java.lang.String r8 = "password"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x017d
            goto L_0x0171
        L_0x017d:
            r6 = 7
            goto L_0x01cc
        L_0x017f:
            java.lang.String r8 = "url"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x0189
            goto L_0x0171
        L_0x0189:
            r6 = 6
            goto L_0x01cc
        L_0x018b:
            java.lang.String r8 = "number-pad"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x0194
            goto L_0x0171
        L_0x0194:
            r6 = 5
            goto L_0x01cc
        L_0x0196:
            java.lang.String r8 = "phone-pad"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x019f
            goto L_0x0171
        L_0x019f:
            r6 = 4
            goto L_0x01cc
        L_0x01a1:
            java.lang.String r8 = "decimal-pad"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x01aa
            goto L_0x0171
        L_0x01aa:
            r6 = r9
            goto L_0x01cc
        L_0x01ac:
            java.lang.String r8 = "numeric-password"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x01b5
            goto L_0x0171
        L_0x01b5:
            r6 = r10
            goto L_0x01cc
        L_0x01b7:
            java.lang.String r8 = "numeric"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x01c0
            goto L_0x0171
        L_0x01c0:
            r6 = r7
            goto L_0x01cc
        L_0x01c2:
            java.lang.String r8 = "email-address"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L_0x01cb
            goto L_0x0171
        L_0x01cb:
            r6 = r3
        L_0x01cc:
            switch(r6) {
                case 0: goto L_0x020a;
                case 1: goto L_0x0202;
                case 2: goto L_0x01fa;
                case 3: goto L_0x01f2;
                case 4: goto L_0x01ec;
                case 5: goto L_0x01e6;
                case 6: goto L_0x01dd;
                case 7: goto L_0x01d5;
                default: goto L_0x01cf;
            }
        L_0x01cf:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r6.inputType(r7)
            goto L_0x0211
        L_0x01d5:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r7 = 129(0x81, float:1.81E-43)
            r6.inputType(r7)
            goto L_0x0211
        L_0x01dd:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r7 = 524305(0x80011, float:7.34708E-40)
            r6.inputType(r7)
            goto L_0x0211
        L_0x01e6:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r6.inputType(r10)
            goto L_0x0211
        L_0x01ec:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r6.inputType(r9)
            goto L_0x0211
        L_0x01f2:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r7 = 8194(0x2002, float:1.1482E-41)
            r6.inputType(r7)
            goto L_0x0211
        L_0x01fa:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r7 = 18
            r6.inputType(r7)
            goto L_0x0211
        L_0x0202:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r7 = 12290(0x3002, float:1.7222E-41)
            r6.inputType(r7)
            goto L_0x0211
        L_0x020a:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r7 = 33
            r6.inputType(r7)
        L_0x0211:
            java.lang.String r6 = "minLength"
            boolean r7 = r0.hasKey(r6)
            if (r7 == 0) goto L_0x021d
            int r3 = r0.getInt(r6)
        L_0x021d:
            java.lang.String r6 = "maxLength"
            boolean r7 = r0.hasKey(r6)
            if (r7 == 0) goto L_0x022a
            int r0 = r0.getInt(r6)
            goto L_0x022b
        L_0x022a:
            r0 = r1
        L_0x022b:
            com.afollestad.materialdialogs.MaterialDialog$Builder r6 = r11.mBuilder
            r6.inputRange(r3, r0)
            com.afollestad.materialdialogs.MaterialDialog$Builder r0 = r11.mBuilder
            com.aakashns.reactnativedialogs.modules.DialogAndroid$12 r3 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$12
            r3.<init>(r13)
            r0.input(r4, r2, r5, r3)
        L_0x023a:
            java.lang.String r13 = "maxNumberOfItems"
            boolean r0 = r12.hasKey(r13)
            if (r0 == 0) goto L_0x0246
            int r1 = r12.getInt(r13)
        L_0x0246:
            com.aakashns.reactnativedialogs.modules.DialogAndroid$13 r12 = new com.aakashns.reactnativedialogs.modules.DialogAndroid$13
            r12.<init>(r1)
            com.facebook.react.bridge.UiThreadUtil.runOnUiThread(r12)
            return
        L_0x024f:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r12 = r12.toString()
            java.lang.Object[] r12 = new java.lang.Object[]{r1, r0, r12}
            r13.invoke(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aakashns.reactnativedialogs.modules.DialogAndroid.show(com.facebook.react.bridge.ReadableMap, com.facebook.react.bridge.Callback):void");
    }

    @ReactMethod
    public void list(ReadableMap readableMap, final Callback callback) {
        MaterialSimpleListAdapter materialSimpleListAdapter = new MaterialSimpleListAdapter(new MaterialSimpleListAdapter.Callback() {
            public void onMaterialListItemSelected(MaterialDialog materialDialog, int i, MaterialSimpleListItem materialSimpleListItem) {
                if (!DialogAndroid.this.mCallbackConsumed) {
                    DialogAndroid.this.mCallbackConsumed = true;
                    callback.invoke(Integer.valueOf(i), materialSimpleListItem.getContent());
                }
                MaterialDialog materialDialog2 = DialogAndroid.this.simple;
                if (materialDialog2 != null) {
                    materialDialog2.dismiss();
                }
            }
        });
        ReadableArray array = readableMap.getArray("items");
        for (int i = 0; i < array.size(); i++) {
            materialSimpleListAdapter.add(new MaterialSimpleListItem.Builder(getCurrentActivity()).content(array.getString(i)).build());
        }
        final MaterialDialog.Builder autoDismiss = new MaterialDialog.Builder(getCurrentActivity()).title(readableMap.hasKey(MessageBundle.TITLE_ENTRY) ? readableMap.getString(MessageBundle.TITLE_ENTRY) : "").adapter(materialSimpleListAdapter, (RecyclerView.LayoutManager) null).autoDismiss(true);
        UiThreadUtil.runOnUiThread(new Runnable() {
            public void run() {
                MaterialDialog materialDialog = DialogAndroid.this.simple;
                if (materialDialog != null) {
                    materialDialog.dismiss();
                }
                DialogAndroid.this.simple = autoDismiss.build();
                DialogAndroid.this.simple.show();
            }
        });
    }

    @ReactMethod
    public void dismiss() {
        MaterialDialog materialDialog = this.mDialog;
        if (materialDialog != null) {
            materialDialog.dismiss();
        }
    }
}
