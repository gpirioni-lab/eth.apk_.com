package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGSvgViewAndroidManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGSvgViewAndroidManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
        super(baseViewManagerInterface);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v25, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v26, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v27, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v29, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v30, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v31, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v32, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v33, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setProperty(android.view.View r8, java.lang.String r9, java.lang.Object r10) {
        /*
            r7 = this;
            r9.hashCode()
            int r0 = r9.hashCode()
            r1 = 0
            r2 = -1
            switch(r0) {
                case -2064426617: goto L_0x0239;
                case -1989576717: goto L_0x022e;
                case -1697814026: goto L_0x0223;
                case -1567958285: goto L_0x0217;
                case -1470826662: goto L_0x020c;
                case -1308858324: goto L_0x0201;
                case -1228066334: goto L_0x01f6;
                case -1141400650: goto L_0x01eb;
                case -1122140597: goto L_0x01dd;
                case -867333731: goto L_0x01cf;
                case -679581037: goto L_0x01c1;
                case -631506969: goto L_0x01b3;
                case -631278772: goto L_0x01a5;
                case -483490364: goto L_0x0197;
                case -329721498: goto L_0x0189;
                case -293492298: goto L_0x017b;
                case -252105751: goto L_0x016d;
                case -242276144: goto L_0x015f;
                case -148030058: goto L_0x0151;
                case -109689771: goto L_0x0143;
                case 3351622: goto L_0x0135;
                case 3351623: goto L_0x0127;
                case 92903173: goto L_0x0119;
                case 94842723: goto L_0x010b;
                case 240482938: goto L_0x00fc;
                case 333432965: goto L_0x00ee;
                case 503397728: goto L_0x00e0;
                case 581268560: goto L_0x00d2;
                case 588239831: goto L_0x00c4;
                case 660795168: goto L_0x00b6;
                case 722830999: goto L_0x00a8;
                case 737768677: goto L_0x009a;
                case 926871597: goto L_0x008c;
                case 1220735892: goto L_0x007e;
                case 1327599912: goto L_0x0070;
                case 1349188574: goto L_0x0062;
                case 1629011506: goto L_0x0054;
                case 1667773924: goto L_0x0046;
                case 1747724810: goto L_0x0038;
                case 1908075304: goto L_0x002a;
                case 1910855543: goto L_0x001c;
                case 2119889261: goto L_0x000e;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0243
        L_0x000e:
            java.lang.String r0 = "borderStartColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0018
            goto L_0x0243
        L_0x0018:
            r2 = 41
            goto L_0x0243
        L_0x001c:
            java.lang.String r0 = "nextFocusRight"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0026
            goto L_0x0243
        L_0x0026:
            r2 = 40
            goto L_0x0243
        L_0x002a:
            java.lang.String r0 = "meetOrSlice"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0034
            goto L_0x0243
        L_0x0034:
            r2 = 39
            goto L_0x0243
        L_0x0038:
            java.lang.String r0 = "nativeBackgroundAndroid"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0042
            goto L_0x0243
        L_0x0042:
            r2 = 38
            goto L_0x0243
        L_0x0046:
            java.lang.String r0 = "needsOffscreenAlphaCompositing"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0050
            goto L_0x0243
        L_0x0050:
            r2 = 37
            goto L_0x0243
        L_0x0054:
            java.lang.String r0 = "focusable"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x005e
            goto L_0x0243
        L_0x005e:
            r2 = 36
            goto L_0x0243
        L_0x0062:
            java.lang.String r0 = "borderRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x006c
            goto L_0x0243
        L_0x006c:
            r2 = 35
            goto L_0x0243
        L_0x0070:
            java.lang.String r0 = "tintColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x007a
            goto L_0x0243
        L_0x007a:
            r2 = 34
            goto L_0x0243
        L_0x007e:
            java.lang.String r0 = "borderEndColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0088
            goto L_0x0243
        L_0x0088:
            r2 = 33
            goto L_0x0243
        L_0x008c:
            java.lang.String r0 = "hitSlop"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0096
            goto L_0x0243
        L_0x0096:
            r2 = 32
            goto L_0x0243
        L_0x009a:
            java.lang.String r0 = "borderStyle"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00a4
            goto L_0x0243
        L_0x00a4:
            r2 = 31
            goto L_0x0243
        L_0x00a8:
            java.lang.String r0 = "borderColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00b2
            goto L_0x0243
        L_0x00b2:
            r2 = 30
            goto L_0x0243
        L_0x00b6:
            java.lang.String r0 = "nextFocusUp"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00c0
            goto L_0x0243
        L_0x00c0:
            r2 = 29
            goto L_0x0243
        L_0x00c4:
            java.lang.String r0 = "borderBottomRightRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00ce
            goto L_0x0243
        L_0x00ce:
            r2 = 28
            goto L_0x0243
        L_0x00d2:
            java.lang.String r0 = "borderBottomLeftRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00dc
            goto L_0x0243
        L_0x00dc:
            r2 = 27
            goto L_0x0243
        L_0x00e0:
            java.lang.String r0 = "nextFocusForward"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00ea
            goto L_0x0243
        L_0x00ea:
            r2 = 26
            goto L_0x0243
        L_0x00ee:
            java.lang.String r0 = "borderTopRightRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x00f8
            goto L_0x0243
        L_0x00f8:
            r2 = 25
            goto L_0x0243
        L_0x00fc:
            java.lang.String r0 = "vbWidth"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0107
            goto L_0x0243
        L_0x0107:
            r2 = 24
            goto L_0x0243
        L_0x010b:
            java.lang.String r0 = "color"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0115
            goto L_0x0243
        L_0x0115:
            r2 = 23
            goto L_0x0243
        L_0x0119:
            java.lang.String r0 = "align"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0123
            goto L_0x0243
        L_0x0123:
            r2 = 22
            goto L_0x0243
        L_0x0127:
            java.lang.String r0 = "minY"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0131
            goto L_0x0243
        L_0x0131:
            r2 = 21
            goto L_0x0243
        L_0x0135:
            java.lang.String r0 = "minX"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x013f
            goto L_0x0243
        L_0x013f:
            r2 = 20
            goto L_0x0243
        L_0x0143:
            java.lang.String r0 = "nativeForegroundAndroid"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x014d
            goto L_0x0243
        L_0x014d:
            r2 = 19
            goto L_0x0243
        L_0x0151:
            java.lang.String r0 = "borderBottomEndRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x015b
            goto L_0x0243
        L_0x015b:
            r2 = 18
            goto L_0x0243
        L_0x015f:
            java.lang.String r0 = "borderLeftColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0169
            goto L_0x0243
        L_0x0169:
            r2 = 17
            goto L_0x0243
        L_0x016d:
            java.lang.String r0 = "removeClippedSubviews"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0177
            goto L_0x0243
        L_0x0177:
            r2 = 16
            goto L_0x0243
        L_0x017b:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0185
            goto L_0x0243
        L_0x0185:
            r2 = 15
            goto L_0x0243
        L_0x0189:
            java.lang.String r0 = "bbWidth"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0193
            goto L_0x0243
        L_0x0193:
            r2 = 14
            goto L_0x0243
        L_0x0197:
            java.lang.String r0 = "borderTopEndRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01a1
            goto L_0x0243
        L_0x01a1:
            r2 = 13
            goto L_0x0243
        L_0x01a5:
            java.lang.String r0 = "nextFocusLeft"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01af
            goto L_0x0243
        L_0x01af:
            r2 = 12
            goto L_0x0243
        L_0x01b3:
            java.lang.String r0 = "nextFocusDown"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01bd
            goto L_0x0243
        L_0x01bd:
            r2 = 11
            goto L_0x0243
        L_0x01c1:
            java.lang.String r0 = "hasTVPreferredFocus"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01cb
            goto L_0x0243
        L_0x01cb:
            r2 = 10
            goto L_0x0243
        L_0x01cf:
            java.lang.String r0 = "borderBottomStartRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01d9
            goto L_0x0243
        L_0x01d9:
            r2 = 9
            goto L_0x0243
        L_0x01dd:
            java.lang.String r0 = "borderTopStartRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01e7
            goto L_0x0243
        L_0x01e7:
            r2 = 8
            goto L_0x0243
        L_0x01eb:
            java.lang.String r0 = "accessible"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01f4
            goto L_0x0243
        L_0x01f4:
            r2 = 7
            goto L_0x0243
        L_0x01f6:
            java.lang.String r0 = "borderTopLeftRadius"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x01ff
            goto L_0x0243
        L_0x01ff:
            r2 = 6
            goto L_0x0243
        L_0x0201:
            java.lang.String r0 = "borderBottomColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x020a
            goto L_0x0243
        L_0x020a:
            r2 = 5
            goto L_0x0243
        L_0x020c:
            java.lang.String r0 = "borderTopColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0215
            goto L_0x0243
        L_0x0215:
            r2 = 4
            goto L_0x0243
        L_0x0217:
            java.lang.String r0 = "vbHeight"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0221
            goto L_0x0243
        L_0x0221:
            r2 = 3
            goto L_0x0243
        L_0x0223:
            java.lang.String r0 = "backfaceVisibility"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x022c
            goto L_0x0243
        L_0x022c:
            r2 = 2
            goto L_0x0243
        L_0x022e:
            java.lang.String r0 = "borderRightColor"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0237
            goto L_0x0243
        L_0x0237:
            r2 = 1
            goto L_0x0243
        L_0x0239:
            java.lang.String r0 = "bbHeight"
            boolean r0 = r9.equals(r0)
            if (r0 != 0) goto L_0x0242
            goto L_0x0243
        L_0x0242:
            r2 = r1
        L_0x0243:
            r0 = 0
            r3 = 2143289344(0x7fc00000, float:NaN)
            r4 = 0
            r6 = 0
            switch(r2) {
                case 0: goto L_0x0519;
                case 1: goto L_0x0509;
                case 2: goto L_0x04fb;
                case 3: goto L_0x04ea;
                case 4: goto L_0x04da;
                case 5: goto L_0x04ca;
                case 6: goto L_0x04b8;
                case 7: goto L_0x04a6;
                case 8: goto L_0x0494;
                case 9: goto L_0x0482;
                case 10: goto L_0x0470;
                case 11: goto L_0x045e;
                case 12: goto L_0x044c;
                case 13: goto L_0x043a;
                case 14: goto L_0x0413;
                case 15: goto L_0x0404;
                case 16: goto L_0x03f2;
                case 17: goto L_0x03e1;
                case 18: goto L_0x03cf;
                case 19: goto L_0x03c4;
                case 20: goto L_0x03b2;
                case 21: goto L_0x03a0;
                case 22: goto L_0x0391;
                case 23: goto L_0x0380;
                case 24: goto L_0x036e;
                case 25: goto L_0x035c;
                case 26: goto L_0x034a;
                case 27: goto L_0x0338;
                case 28: goto L_0x0326;
                case 29: goto L_0x0314;
                case 30: goto L_0x0303;
                case 31: goto L_0x02f4;
                case 32: goto L_0x02e9;
                case 33: goto L_0x02d8;
                case 34: goto L_0x02c7;
                case 35: goto L_0x02b5;
                case 36: goto L_0x02a3;
                case 37: goto L_0x0291;
                case 38: goto L_0x0286;
                case 39: goto L_0x0274;
                case 40: goto L_0x0262;
                case 41: goto L_0x0251;
                default: goto L_0x024c;
            }
        L_0x024c:
            super.setProperty(r8, r9, r10)
            goto L_0x053c
        L_0x0251:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderStartColor(r8, r10)
            goto L_0x053c
        L_0x0262:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0269
            goto L_0x026f
        L_0x0269:
            java.lang.Double r10 = (java.lang.Double) r10
            int r1 = r10.intValue()
        L_0x026f:
            r9.setNextFocusRight(r8, r1)
            goto L_0x053c
        L_0x0274:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x027b
            goto L_0x0281
        L_0x027b:
            java.lang.Double r10 = (java.lang.Double) r10
            int r1 = r10.intValue()
        L_0x0281:
            r9.setMeetOrSlice(r8, r1)
            goto L_0x053c
        L_0x0286:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            com.facebook.react.bridge.ReadableMap r10 = (com.facebook.react.bridge.ReadableMap) r10
            r9.setNativeBackgroundAndroid(r8, r10)
            goto L_0x053c
        L_0x0291:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0298
            goto L_0x029e
        L_0x0298:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
        L_0x029e:
            r9.setNeedsOffscreenAlphaCompositing(r8, r1)
            goto L_0x053c
        L_0x02a3:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x02aa
            goto L_0x02b0
        L_0x02aa:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
        L_0x02b0:
            r9.setFocusable(r8, r1)
            goto L_0x053c
        L_0x02b5:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x02bc
            goto L_0x02c2
        L_0x02bc:
            java.lang.Double r10 = (java.lang.Double) r10
            double r4 = r10.doubleValue()
        L_0x02c2:
            r9.setBorderRadius(r8, r4)
            goto L_0x053c
        L_0x02c7:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setTintColor(r8, r10)
            goto L_0x053c
        L_0x02d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderEndColor(r8, r10)
            goto L_0x053c
        L_0x02e9:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            com.facebook.react.bridge.ReadableMap r10 = (com.facebook.react.bridge.ReadableMap) r10
            r9.setHitSlop(r8, r10)
            goto L_0x053c
        L_0x02f4:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x02fb
            goto L_0x02fe
        L_0x02fb:
            r6 = r10
            java.lang.String r6 = (java.lang.String) r6
        L_0x02fe:
            r9.setBorderStyle(r8, r6)
            goto L_0x053c
        L_0x0303:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderColor(r8, r10)
            goto L_0x053c
        L_0x0314:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x031b
            goto L_0x0321
        L_0x031b:
            java.lang.Double r10 = (java.lang.Double) r10
            int r1 = r10.intValue()
        L_0x0321:
            r9.setNextFocusUp(r8, r1)
            goto L_0x053c
        L_0x0326:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x032d
            goto L_0x0333
        L_0x032d:
            java.lang.Double r10 = (java.lang.Double) r10
            double r4 = r10.doubleValue()
        L_0x0333:
            r9.setBorderBottomRightRadius(r8, r4)
            goto L_0x053c
        L_0x0338:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x033f
            goto L_0x0345
        L_0x033f:
            java.lang.Double r10 = (java.lang.Double) r10
            double r4 = r10.doubleValue()
        L_0x0345:
            r9.setBorderBottomLeftRadius(r8, r4)
            goto L_0x053c
        L_0x034a:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0351
            goto L_0x0357
        L_0x0351:
            java.lang.Double r10 = (java.lang.Double) r10
            int r1 = r10.intValue()
        L_0x0357:
            r9.setNextFocusForward(r8, r1)
            goto L_0x053c
        L_0x035c:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0363
            goto L_0x0369
        L_0x0363:
            java.lang.Double r10 = (java.lang.Double) r10
            double r4 = r10.doubleValue()
        L_0x0369:
            r9.setBorderTopRightRadius(r8, r4)
            goto L_0x053c
        L_0x036e:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0375
            goto L_0x037b
        L_0x0375:
            java.lang.Double r10 = (java.lang.Double) r10
            float r3 = r10.floatValue()
        L_0x037b:
            r9.setVbWidth(r8, r3)
            goto L_0x053c
        L_0x0380:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setColor(r8, r10)
            goto L_0x053c
        L_0x0391:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0398
            goto L_0x039b
        L_0x0398:
            r6 = r10
            java.lang.String r6 = (java.lang.String) r6
        L_0x039b:
            r9.setAlign(r8, r6)
            goto L_0x053c
        L_0x03a0:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x03a7
            goto L_0x03ad
        L_0x03a7:
            java.lang.Double r10 = (java.lang.Double) r10
            float r3 = r10.floatValue()
        L_0x03ad:
            r9.setMinY(r8, r3)
            goto L_0x053c
        L_0x03b2:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x03b9
            goto L_0x03bf
        L_0x03b9:
            java.lang.Double r10 = (java.lang.Double) r10
            float r3 = r10.floatValue()
        L_0x03bf:
            r9.setMinX(r8, r3)
            goto L_0x053c
        L_0x03c4:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            com.facebook.react.bridge.ReadableMap r10 = (com.facebook.react.bridge.ReadableMap) r10
            r9.setNativeForegroundAndroid(r8, r10)
            goto L_0x053c
        L_0x03cf:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x03d6
            goto L_0x03dc
        L_0x03d6:
            java.lang.Double r10 = (java.lang.Double) r10
            float r0 = r10.floatValue()
        L_0x03dc:
            r9.setBorderBottomEndRadius(r8, r0)
            goto L_0x053c
        L_0x03e1:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderLeftColor(r8, r10)
            goto L_0x053c
        L_0x03f2:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x03f9
            goto L_0x03ff
        L_0x03f9:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
        L_0x03ff:
            r9.setRemoveClippedSubviews(r8, r1)
            goto L_0x053c
        L_0x0404:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x040b
            goto L_0x040e
        L_0x040b:
            r6 = r10
            java.lang.String r6 = (java.lang.String) r6
        L_0x040e:
            r9.setPointerEvents(r8, r6)
            goto L_0x053c
        L_0x0413:
            boolean r9 = r10 instanceof java.lang.String
            if (r9 == 0) goto L_0x0422
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            java.lang.String r10 = (java.lang.String) r10
            r9.setBbWidth((android.view.View) r8, (java.lang.String) r10)
            goto L_0x053c
        L_0x0422:
            boolean r9 = r10 instanceof java.lang.Double
            if (r9 == 0) goto L_0x0431
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            java.lang.Double r10 = (java.lang.Double) r10
            r9.setBbWidth((android.view.View) r8, (java.lang.Double) r10)
            goto L_0x053c
        L_0x0431:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            r9.setBbWidth((android.view.View) r8, (java.lang.Double) r6)
            goto L_0x053c
        L_0x043a:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0441
            goto L_0x0447
        L_0x0441:
            java.lang.Double r10 = (java.lang.Double) r10
            float r0 = r10.floatValue()
        L_0x0447:
            r9.setBorderTopEndRadius(r8, r0)
            goto L_0x053c
        L_0x044c:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0453
            goto L_0x0459
        L_0x0453:
            java.lang.Double r10 = (java.lang.Double) r10
            int r1 = r10.intValue()
        L_0x0459:
            r9.setNextFocusLeft(r8, r1)
            goto L_0x053c
        L_0x045e:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0465
            goto L_0x046b
        L_0x0465:
            java.lang.Double r10 = (java.lang.Double) r10
            int r1 = r10.intValue()
        L_0x046b:
            r9.setNextFocusDown(r8, r1)
            goto L_0x053c
        L_0x0470:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0477
            goto L_0x047d
        L_0x0477:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
        L_0x047d:
            r9.setHasTVPreferredFocus(r8, r1)
            goto L_0x053c
        L_0x0482:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0489
            goto L_0x048f
        L_0x0489:
            java.lang.Double r10 = (java.lang.Double) r10
            float r0 = r10.floatValue()
        L_0x048f:
            r9.setBorderBottomStartRadius(r8, r0)
            goto L_0x053c
        L_0x0494:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x049b
            goto L_0x04a1
        L_0x049b:
            java.lang.Double r10 = (java.lang.Double) r10
            float r0 = r10.floatValue()
        L_0x04a1:
            r9.setBorderTopStartRadius(r8, r0)
            goto L_0x053c
        L_0x04a6:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x04ad
            goto L_0x04b3
        L_0x04ad:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r1 = r10.booleanValue()
        L_0x04b3:
            r9.setAccessible(r8, r1)
            goto L_0x053c
        L_0x04b8:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x04bf
            goto L_0x04c5
        L_0x04bf:
            java.lang.Double r10 = (java.lang.Double) r10
            double r4 = r10.doubleValue()
        L_0x04c5:
            r9.setBorderTopLeftRadius(r8, r4)
            goto L_0x053c
        L_0x04ca:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderBottomColor(r8, r10)
            goto L_0x053c
        L_0x04da:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderTopColor(r8, r10)
            goto L_0x053c
        L_0x04ea:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x04f1
            goto L_0x04f7
        L_0x04f1:
            java.lang.Double r10 = (java.lang.Double) r10
            float r3 = r10.floatValue()
        L_0x04f7:
            r9.setVbHeight(r8, r3)
            goto L_0x053c
        L_0x04fb:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            if (r10 != 0) goto L_0x0502
            goto L_0x0505
        L_0x0502:
            r6 = r10
            java.lang.String r6 = (java.lang.String) r6
        L_0x0505:
            r9.setBackfaceVisibility(r8, r6)
            goto L_0x053c
        L_0x0509:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            android.content.Context r0 = r8.getContext()
            java.lang.Integer r10 = com.facebook.react.bridge.ColorPropConverter.getColor(r10, r0)
            r9.setBorderRightColor(r8, r10)
            goto L_0x053c
        L_0x0519:
            boolean r9 = r10 instanceof java.lang.String
            if (r9 == 0) goto L_0x0527
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            java.lang.String r10 = (java.lang.String) r10
            r9.setBbHeight((android.view.View) r8, (java.lang.String) r10)
            goto L_0x053c
        L_0x0527:
            boolean r9 = r10 instanceof java.lang.Double
            if (r9 == 0) goto L_0x0535
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            java.lang.Double r10 = (java.lang.Double) r10
            r9.setBbHeight((android.view.View) r8, (java.lang.Double) r10)
            goto L_0x053c
        L_0x0535:
            com.facebook.react.uimanager.BaseViewManagerInterface r9 = r7.mViewManager
            com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface r9 = (com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerInterface) r9
            r9.setBbHeight((android.view.View) r8, (java.lang.Double) r6)
        L_0x053c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGSvgViewAndroidManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
