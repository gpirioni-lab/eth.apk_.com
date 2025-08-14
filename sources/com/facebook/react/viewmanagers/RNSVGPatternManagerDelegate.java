package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGPatternManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGPatternManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: boolean} */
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
                case -1567958285: goto L_0x022f;
                case -1267206133: goto L_0x0224;
                case -1221029593: goto L_0x0219;
                case -1081239615: goto L_0x020e;
                case -993894751: goto L_0x0203;
                case -933864895: goto L_0x01f8;
                case -933857362: goto L_0x01ed;
                case -891980232: goto L_0x01e2;
                case -734428249: goto L_0x01d4;
                case -729118945: goto L_0x01c6;
                case -416535885: goto L_0x01b8;
                case -293492298: goto L_0x01aa;
                case -207800897: goto L_0x019c;
                case -128680410: goto L_0x018e;
                case -53677816: goto L_0x0180;
                case -44578051: goto L_0x0172;
                case 120: goto L_0x0163;
                case 121: goto L_0x0154;
                case 3143043: goto L_0x0146;
                case 3148879: goto L_0x0138;
                case 3344108: goto L_0x012a;
                case 3351622: goto L_0x011c;
                case 3351623: goto L_0x010e;
                case 3373707: goto L_0x0100;
                case 78845486: goto L_0x00f2;
                case 92903173: goto L_0x00e4;
                case 104482996: goto L_0x00d5;
                case 113126854: goto L_0x00c6;
                case 217109576: goto L_0x00b8;
                case 240482938: goto L_0x00a9;
                case 365601008: goto L_0x009b;
                case 401643183: goto L_0x008d;
                case 746561980: goto L_0x007f;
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
            goto L_0x023a
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x023a
        L_0x0019:
            r3 = 40
            goto L_0x023a
        L_0x001d:
            java.lang.String r0 = "meetOrSlice"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x023a
        L_0x0027:
            r3 = 39
            goto L_0x023a
        L_0x002b:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x023a
        L_0x0035:
            r3 = 38
            goto L_0x023a
        L_0x0039:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x023a
        L_0x0043:
            r3 = 37
            goto L_0x023a
        L_0x0047:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x023a
        L_0x0051:
            r3 = 36
            goto L_0x023a
        L_0x0055:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x023a
        L_0x005f:
            r3 = 35
            goto L_0x023a
        L_0x0063:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x023a
        L_0x006d:
            r3 = 34
            goto L_0x023a
        L_0x0071:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x023a
        L_0x007b:
            r3 = 33
            goto L_0x023a
        L_0x007f:
            java.lang.String r0 = "patternTransform"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x023a
        L_0x0089:
            r3 = 32
            goto L_0x023a
        L_0x008d:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x023a
        L_0x0097:
            r3 = 31
            goto L_0x023a
        L_0x009b:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a5
            goto L_0x023a
        L_0x00a5:
            r3 = 30
            goto L_0x023a
        L_0x00a9:
            java.lang.String r0 = "vbWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x023a
        L_0x00b4:
            r3 = 29
            goto L_0x023a
        L_0x00b8:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x023a
        L_0x00c2:
            r3 = 28
            goto L_0x023a
        L_0x00c6:
            java.lang.String r0 = "width"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d1
            goto L_0x023a
        L_0x00d1:
            r3 = 27
            goto L_0x023a
        L_0x00d5:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00e0
            goto L_0x023a
        L_0x00e0:
            r3 = 26
            goto L_0x023a
        L_0x00e4:
            java.lang.String r0 = "align"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ee
            goto L_0x023a
        L_0x00ee:
            r3 = 25
            goto L_0x023a
        L_0x00f2:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fc
            goto L_0x023a
        L_0x00fc:
            r3 = 24
            goto L_0x023a
        L_0x0100:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x010a
            goto L_0x023a
        L_0x010a:
            r3 = 23
            goto L_0x023a
        L_0x010e:
            java.lang.String r0 = "minY"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0118
            goto L_0x023a
        L_0x0118:
            r3 = 22
            goto L_0x023a
        L_0x011c:
            java.lang.String r0 = "minX"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0126
            goto L_0x023a
        L_0x0126:
            r3 = 21
            goto L_0x023a
        L_0x012a:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0134
            goto L_0x023a
        L_0x0134:
            r3 = 20
            goto L_0x023a
        L_0x0138:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0142
            goto L_0x023a
        L_0x0142:
            r3 = 19
            goto L_0x023a
        L_0x0146:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0150
            goto L_0x023a
        L_0x0150:
            r3 = 18
            goto L_0x023a
        L_0x0154:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015f
            goto L_0x023a
        L_0x015f:
            r3 = 17
            goto L_0x023a
        L_0x0163:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016e
            goto L_0x023a
        L_0x016e:
            r3 = 16
            goto L_0x023a
        L_0x0172:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017c
            goto L_0x023a
        L_0x017c:
            r3 = 15
            goto L_0x023a
        L_0x0180:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x018a
            goto L_0x023a
        L_0x018a:
            r3 = 14
            goto L_0x023a
        L_0x018e:
            java.lang.String r0 = "patternContentUnits"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0198
            goto L_0x023a
        L_0x0198:
            r3 = 13
            goto L_0x023a
        L_0x019c:
            java.lang.String r0 = "patternUnits"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a6
            goto L_0x023a
        L_0x01a6:
            r3 = 12
            goto L_0x023a
        L_0x01aa:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b4
            goto L_0x023a
        L_0x01b4:
            r3 = 11
            goto L_0x023a
        L_0x01b8:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01c2
            goto L_0x023a
        L_0x01c2:
            r3 = 10
            goto L_0x023a
        L_0x01c6:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01d0
            goto L_0x023a
        L_0x01d0:
            r3 = 9
            goto L_0x023a
        L_0x01d4:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01de
            goto L_0x023a
        L_0x01de:
            r3 = 8
            goto L_0x023a
        L_0x01e2:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01eb
            goto L_0x023a
        L_0x01eb:
            r3 = 7
            goto L_0x023a
        L_0x01ed:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01f6
            goto L_0x023a
        L_0x01f6:
            r3 = 6
            goto L_0x023a
        L_0x01f8:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0201
            goto L_0x023a
        L_0x0201:
            r3 = 5
            goto L_0x023a
        L_0x0203:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x020c
            goto L_0x023a
        L_0x020c:
            r3 = 4
            goto L_0x023a
        L_0x020e:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0217
            goto L_0x023a
        L_0x0217:
            r3 = 3
            goto L_0x023a
        L_0x0219:
            java.lang.String r0 = "height"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0222
            goto L_0x023a
        L_0x0222:
            r3 = 2
            goto L_0x023a
        L_0x0224:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x022d
            goto L_0x023a
        L_0x022d:
            r3 = r1
            goto L_0x023a
        L_0x022f:
            java.lang.String r0 = "vbHeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0239
            goto L_0x023a
        L_0x0239:
            r3 = r2
        L_0x023a:
            r0 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0569;
                case 1: goto L_0x055a;
                case 2: goto L_0x0536;
                case 3: goto L_0x052c;
                case 4: goto L_0x0522;
                case 5: goto L_0x0514;
                case 6: goto L_0x0505;
                case 7: goto L_0x04fa;
                case 8: goto L_0x04d3;
                case 9: goto L_0x04c1;
                case 10: goto L_0x04af;
                case 11: goto L_0x04a0;
                case 12: goto L_0x048e;
                case 13: goto L_0x047c;
                case 14: goto L_0x046a;
                case 15: goto L_0x0458;
                case 16: goto L_0x0431;
                case 17: goto L_0x040a;
                case 18: goto L_0x03ff;
                case 19: goto L_0x03f4;
                case 20: goto L_0x03e5;
                case 21: goto L_0x03d3;
                case 22: goto L_0x03c1;
                case 23: goto L_0x03b2;
                case 24: goto L_0x03a0;
                case 25: goto L_0x0391;
                case 26: goto L_0x037f;
                case 27: goto L_0x0358;
                case 28: goto L_0x0349;
                case 29: goto L_0x0337;
                case 30: goto L_0x0310;
                case 31: goto L_0x02f2;
                case 32: goto L_0x02e7;
                case 33: goto L_0x02d8;
                case 34: goto L_0x02c6;
                case 35: goto L_0x02b4;
                case 36: goto L_0x02a5;
                case 37: goto L_0x0293;
                case 38: goto L_0x0281;
                case 39: goto L_0x026f;
                case 40: goto L_0x0246;
                default: goto L_0x0241;
            }
        L_0x0241:
            super.setProperty(r7, r8, r9)
            goto L_0x0579
        L_0x0246:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0255
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x0255:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0264
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x0264:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x026f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0276
            goto L_0x027c
        L_0x0276:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x027c:
            r8.setMeetOrSlice(r7, r2)
            goto L_0x0579
        L_0x0281:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0288
            goto L_0x028e
        L_0x0288:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x028e:
            r8.setResponsible(r7, r2)
            goto L_0x0579
        L_0x0293:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x029a
            goto L_0x02a0
        L_0x029a:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02a0:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0579
        L_0x02a5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x02ac
            goto L_0x02af
        L_0x02ac:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02af:
            r8.setDisplay(r7, r5)
            goto L_0x0579
        L_0x02b4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x02bb
            goto L_0x02c1
        L_0x02bb:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02c1:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0579
        L_0x02c6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x02cd
            goto L_0x02d3
        L_0x02cd:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02d3:
            r8.setClipRule(r7, r2)
            goto L_0x0579
        L_0x02d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x02df
            goto L_0x02e2
        L_0x02df:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02e2:
            r8.setClipPath(r7, r5)
            goto L_0x0579
        L_0x02e7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPatternTransform(r7, r9)
            goto L_0x0579
        L_0x02f2:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0301
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x0301:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0579
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0579
        L_0x0310:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x031f
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x031f:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x032e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x032e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0579
        L_0x0337:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x033e
            goto L_0x0344
        L_0x033e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0344:
            r8.setVbWidth(r7, r4)
            goto L_0x0579
        L_0x0349:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0350
            goto L_0x0353
        L_0x0350:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0353:
            r8.setMarkerStart(r7, r5)
            goto L_0x0579
        L_0x0358:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0367
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x0367:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0376
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x0376:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            r8.setWidth((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0579
        L_0x037f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0386
            goto L_0x038c
        L_0x0386:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x038c:
            r8.setVectorEffect(r7, r2)
            goto L_0x0579
        L_0x0391:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0398
            goto L_0x039b
        L_0x0398:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x039b:
            r8.setAlign(r7, r5)
            goto L_0x0579
        L_0x03a0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x03a7
            goto L_0x03ad
        L_0x03a7:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03ad:
            r8.setStrokeMiterlimit(r7, r4)
            goto L_0x0579
        L_0x03b2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x03b9
            goto L_0x03bc
        L_0x03b9:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03bc:
            r8.setName(r7, r5)
            goto L_0x0579
        L_0x03c1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x03c8
            goto L_0x03ce
        L_0x03c8:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03ce:
            r8.setMinY(r7, r4)
            goto L_0x0579
        L_0x03d3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x03da
            goto L_0x03e0
        L_0x03da:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03e0:
            r8.setMinX(r7, r4)
            goto L_0x0579
        L_0x03e5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x03ec
            goto L_0x03ef
        L_0x03ec:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03ef:
            r8.setMask(r7, r5)
            goto L_0x0579
        L_0x03f4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x0579
        L_0x03ff:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0579
        L_0x040a:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0419
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x0419:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0428
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x0428:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            r8.setY((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0579
        L_0x0431:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0440
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x0440:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x044f
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x044f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            r8.setX((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0579
        L_0x0458:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x045f
            goto L_0x0465
        L_0x045f:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0465:
            r8.setStrokeDashoffset(r7, r4)
            goto L_0x0579
        L_0x046a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0471
            goto L_0x0477
        L_0x0471:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0477:
            r8.setFillOpacity(r7, r0)
            goto L_0x0579
        L_0x047c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0483
            goto L_0x0489
        L_0x0483:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0489:
            r8.setPatternContentUnits(r7, r2)
            goto L_0x0579
        L_0x048e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0495
            goto L_0x049b
        L_0x0495:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x049b:
            r8.setPatternUnits(r7, r2)
            goto L_0x0579
        L_0x04a0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x04a7
            goto L_0x04aa
        L_0x04a7:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04aa:
            r8.setPointerEvents(r7, r5)
            goto L_0x0579
        L_0x04af:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x04b6
            goto L_0x04bc
        L_0x04b6:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x04bc:
            r8.setStrokeOpacity(r7, r0)
            goto L_0x0579
        L_0x04c1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x04c8
            goto L_0x04ce
        L_0x04c8:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x04ce:
            r8.setFillRule(r7, r1)
            goto L_0x0579
        L_0x04d3:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x04e2
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x04e2:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x04f1
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x04f1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0579
        L_0x04fa:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0579
        L_0x0505:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x050c
            goto L_0x050f
        L_0x050c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x050f:
            r8.setMarkerMid(r7, r5)
            goto L_0x0579
        L_0x0514:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x051b
            goto L_0x051e
        L_0x051b:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x051e:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0579
        L_0x0522:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0579
        L_0x052c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0579
        L_0x0536:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0544
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setHeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0579
        L_0x0544:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0552
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setHeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0579
        L_0x0552:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            r8.setHeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0579
        L_0x055a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x055f
            goto L_0x0565
        L_0x055f:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0565:
            r8.setOpacity(r7, r0)
            goto L_0x0579
        L_0x0569:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPatternManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPatternManagerInterface) r8
            if (r9 != 0) goto L_0x0570
            goto L_0x0576
        L_0x0570:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0576:
            r8.setVbHeight(r7, r4)
        L_0x0579:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGPatternManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
