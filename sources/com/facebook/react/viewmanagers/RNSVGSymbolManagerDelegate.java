package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGSymbolManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGSymbolManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
        super(baseViewManagerInterface);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setProperty(android.view.View r7, java.lang.String r8, java.lang.Object r9) {
        /*
            r6 = this;
            r8.hashCode()
            int r0 = r8.hashCode()
            r1 = 1
            r2 = 0
            r3 = -1
            switch(r0) {
                case -1567958285: goto L_0x01ca;
                case -1267206133: goto L_0x01bf;
                case -1081239615: goto L_0x01b4;
                case -993894751: goto L_0x01a9;
                case -933864895: goto L_0x019e;
                case -933857362: goto L_0x0193;
                case -891980232: goto L_0x0188;
                case -734428249: goto L_0x017d;
                case -729118945: goto L_0x016f;
                case -416535885: goto L_0x0161;
                case -293492298: goto L_0x0153;
                case -53677816: goto L_0x0145;
                case -44578051: goto L_0x0137;
                case 3143043: goto L_0x0129;
                case 3148879: goto L_0x011b;
                case 3344108: goto L_0x010d;
                case 3351622: goto L_0x00ff;
                case 3351623: goto L_0x00f1;
                case 3373707: goto L_0x00e3;
                case 78845486: goto L_0x00d5;
                case 92903173: goto L_0x00c7;
                case 104482996: goto L_0x00b8;
                case 217109576: goto L_0x00aa;
                case 240482938: goto L_0x009b;
                case 365601008: goto L_0x008d;
                case 401643183: goto L_0x007f;
                case 917656469: goto L_0x0071;
                case 917735020: goto L_0x0063;
                case 1027575302: goto L_0x0055;
                case 1671764162: goto L_0x0047;
                case 1790285174: goto L_0x0039;
                case 1847674614: goto L_0x002b;
                case 1908075304: goto L_0x001d;
                case 1924065902: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x01d5
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x01d5
        L_0x0019:
            r3 = 33
            goto L_0x01d5
        L_0x001d:
            java.lang.String r0 = "meetOrSlice"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x01d5
        L_0x0027:
            r3 = 32
            goto L_0x01d5
        L_0x002b:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x01d5
        L_0x0035:
            r3 = 31
            goto L_0x01d5
        L_0x0039:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x01d5
        L_0x0043:
            r3 = 30
            goto L_0x01d5
        L_0x0047:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x01d5
        L_0x0051:
            r3 = 29
            goto L_0x01d5
        L_0x0055:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x01d5
        L_0x005f:
            r3 = 28
            goto L_0x01d5
        L_0x0063:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x01d5
        L_0x006d:
            r3 = 27
            goto L_0x01d5
        L_0x0071:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x01d5
        L_0x007b:
            r3 = 26
            goto L_0x01d5
        L_0x007f:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x01d5
        L_0x0089:
            r3 = 25
            goto L_0x01d5
        L_0x008d:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x01d5
        L_0x0097:
            r3 = 24
            goto L_0x01d5
        L_0x009b:
            java.lang.String r0 = "vbWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x01d5
        L_0x00a6:
            r3 = 23
            goto L_0x01d5
        L_0x00aa:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x01d5
        L_0x00b4:
            r3 = 22
            goto L_0x01d5
        L_0x00b8:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c3
            goto L_0x01d5
        L_0x00c3:
            r3 = 21
            goto L_0x01d5
        L_0x00c7:
            java.lang.String r0 = "align"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d1
            goto L_0x01d5
        L_0x00d1:
            r3 = 20
            goto L_0x01d5
        L_0x00d5:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00df
            goto L_0x01d5
        L_0x00df:
            r3 = 19
            goto L_0x01d5
        L_0x00e3:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ed
            goto L_0x01d5
        L_0x00ed:
            r3 = 18
            goto L_0x01d5
        L_0x00f1:
            java.lang.String r0 = "minY"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fb
            goto L_0x01d5
        L_0x00fb:
            r3 = 17
            goto L_0x01d5
        L_0x00ff:
            java.lang.String r0 = "minX"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0109
            goto L_0x01d5
        L_0x0109:
            r3 = 16
            goto L_0x01d5
        L_0x010d:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0117
            goto L_0x01d5
        L_0x0117:
            r3 = 15
            goto L_0x01d5
        L_0x011b:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0125
            goto L_0x01d5
        L_0x0125:
            r3 = 14
            goto L_0x01d5
        L_0x0129:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0133
            goto L_0x01d5
        L_0x0133:
            r3 = 13
            goto L_0x01d5
        L_0x0137:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0141
            goto L_0x01d5
        L_0x0141:
            r3 = 12
            goto L_0x01d5
        L_0x0145:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014f
            goto L_0x01d5
        L_0x014f:
            r3 = 11
            goto L_0x01d5
        L_0x0153:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015d
            goto L_0x01d5
        L_0x015d:
            r3 = 10
            goto L_0x01d5
        L_0x0161:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016b
            goto L_0x01d5
        L_0x016b:
            r3 = 9
            goto L_0x01d5
        L_0x016f:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0179
            goto L_0x01d5
        L_0x0179:
            r3 = 8
            goto L_0x01d5
        L_0x017d:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0186
            goto L_0x01d5
        L_0x0186:
            r3 = 7
            goto L_0x01d5
        L_0x0188:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0191
            goto L_0x01d5
        L_0x0191:
            r3 = 6
            goto L_0x01d5
        L_0x0193:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x019c
            goto L_0x01d5
        L_0x019c:
            r3 = 5
            goto L_0x01d5
        L_0x019e:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a7
            goto L_0x01d5
        L_0x01a7:
            r3 = 4
            goto L_0x01d5
        L_0x01a9:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b2
            goto L_0x01d5
        L_0x01b2:
            r3 = 3
            goto L_0x01d5
        L_0x01b4:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01bd
            goto L_0x01d5
        L_0x01bd:
            r3 = 2
            goto L_0x01d5
        L_0x01bf:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01c8
            goto L_0x01d5
        L_0x01c8:
            r3 = r1
            goto L_0x01d5
        L_0x01ca:
            java.lang.String r0 = "vbHeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01d4
            goto L_0x01d5
        L_0x01d4:
            r3 = r2
        L_0x01d5:
            r0 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0438;
                case 1: goto L_0x0429;
                case 2: goto L_0x041f;
                case 3: goto L_0x0415;
                case 4: goto L_0x0407;
                case 5: goto L_0x03f9;
                case 6: goto L_0x03ef;
                case 7: goto L_0x03ca;
                case 8: goto L_0x03b8;
                case 9: goto L_0x03a6;
                case 10: goto L_0x0397;
                case 11: goto L_0x0385;
                case 12: goto L_0x0373;
                case 13: goto L_0x0368;
                case 14: goto L_0x035d;
                case 15: goto L_0x034e;
                case 16: goto L_0x033c;
                case 17: goto L_0x032a;
                case 18: goto L_0x031b;
                case 19: goto L_0x0309;
                case 20: goto L_0x02fa;
                case 21: goto L_0x02e8;
                case 22: goto L_0x02d9;
                case 23: goto L_0x02c7;
                case 24: goto L_0x02a0;
                case 25: goto L_0x0282;
                case 26: goto L_0x0273;
                case 27: goto L_0x0261;
                case 28: goto L_0x024f;
                case 29: goto L_0x0240;
                case 30: goto L_0x022e;
                case 31: goto L_0x021c;
                case 32: goto L_0x020a;
                case 33: goto L_0x01e1;
                default: goto L_0x01dc;
            }
        L_0x01dc:
            super.setProperty(r7, r8, r9)
            goto L_0x0448
        L_0x01e1:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01f0
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0448
        L_0x01f0:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01ff
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0448
        L_0x01ff:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0448
        L_0x020a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0211
            goto L_0x0217
        L_0x0211:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0217:
            r8.setMeetOrSlice(r7, r2)
            goto L_0x0448
        L_0x021c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0223
            goto L_0x0229
        L_0x0223:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x0229:
            r8.setResponsible(r7, r2)
            goto L_0x0448
        L_0x022e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0235
            goto L_0x023b
        L_0x0235:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x023b:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0448
        L_0x0240:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0247
            goto L_0x024a
        L_0x0247:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x024a:
            r8.setDisplay(r7, r5)
            goto L_0x0448
        L_0x024f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0256
            goto L_0x025c
        L_0x0256:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x025c:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0448
        L_0x0261:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0268
            goto L_0x026e
        L_0x0268:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x026e:
            r8.setClipRule(r7, r2)
            goto L_0x0448
        L_0x0273:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x027a
            goto L_0x027d
        L_0x027a:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x027d:
            r8.setClipPath(r7, r5)
            goto L_0x0448
        L_0x0282:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0291
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0448
        L_0x0291:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0448
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0448
        L_0x02a0:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02af
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0448
        L_0x02af:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02be
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0448
        L_0x02be:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0448
        L_0x02c7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x02ce
            goto L_0x02d4
        L_0x02ce:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x02d4:
            r8.setVbWidth(r7, r4)
            goto L_0x0448
        L_0x02d9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x02e0
            goto L_0x02e3
        L_0x02e0:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02e3:
            r8.setMarkerStart(r7, r5)
            goto L_0x0448
        L_0x02e8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x02ef
            goto L_0x02f5
        L_0x02ef:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02f5:
            r8.setVectorEffect(r7, r2)
            goto L_0x0448
        L_0x02fa:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0301
            goto L_0x0304
        L_0x0301:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0304:
            r8.setAlign(r7, r5)
            goto L_0x0448
        L_0x0309:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0310
            goto L_0x0316
        L_0x0310:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0316:
            r8.setStrokeMiterlimit(r7, r4)
            goto L_0x0448
        L_0x031b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0322
            goto L_0x0325
        L_0x0322:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0325:
            r8.setName(r7, r5)
            goto L_0x0448
        L_0x032a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0331
            goto L_0x0337
        L_0x0331:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0337:
            r8.setMinY(r7, r4)
            goto L_0x0448
        L_0x033c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0343
            goto L_0x0349
        L_0x0343:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0349:
            r8.setMinX(r7, r4)
            goto L_0x0448
        L_0x034e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0355
            goto L_0x0358
        L_0x0355:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0358:
            r8.setMask(r7, r5)
            goto L_0x0448
        L_0x035d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x0448
        L_0x0368:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0448
        L_0x0373:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x037a
            goto L_0x0380
        L_0x037a:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0380:
            r8.setStrokeDashoffset(r7, r4)
            goto L_0x0448
        L_0x0385:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x038c
            goto L_0x0392
        L_0x038c:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0392:
            r8.setFillOpacity(r7, r0)
            goto L_0x0448
        L_0x0397:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x039e
            goto L_0x03a1
        L_0x039e:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03a1:
            r8.setPointerEvents(r7, r5)
            goto L_0x0448
        L_0x03a6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x03ad
            goto L_0x03b3
        L_0x03ad:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x03b3:
            r8.setStrokeOpacity(r7, r0)
            goto L_0x0448
        L_0x03b8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x03bf
            goto L_0x03c5
        L_0x03bf:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x03c5:
            r8.setFillRule(r7, r1)
            goto L_0x0448
        L_0x03ca:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x03d9
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0448
        L_0x03d9:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x03e7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0448
        L_0x03e7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0448
        L_0x03ef:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0448
        L_0x03f9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x0400
            goto L_0x0403
        L_0x0400:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0403:
            r8.setMarkerMid(r7, r5)
            goto L_0x0448
        L_0x0407:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x040e
            goto L_0x0411
        L_0x040e:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0411:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0448
        L_0x0415:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0448
        L_0x041f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0448
        L_0x0429:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x042e
            goto L_0x0434
        L_0x042e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0434:
            r8.setOpacity(r7, r0)
            goto L_0x0448
        L_0x0438:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGSymbolManagerInterface) r8
            if (r9 != 0) goto L_0x043f
            goto L_0x0445
        L_0x043f:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0445:
            r8.setVbHeight(r7, r4)
        L_0x0448:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGSymbolManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
