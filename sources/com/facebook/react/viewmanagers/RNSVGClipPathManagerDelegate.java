package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGClipPathManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGClipPathManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: boolean} */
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
                case -1267206133: goto L_0x0175;
                case -1081239615: goto L_0x016a;
                case -993894751: goto L_0x015f;
                case -933864895: goto L_0x0154;
                case -933857362: goto L_0x0149;
                case -891980232: goto L_0x013e;
                case -734428249: goto L_0x0133;
                case -729118945: goto L_0x0128;
                case -416535885: goto L_0x011a;
                case -293492298: goto L_0x010c;
                case -53677816: goto L_0x00fe;
                case -44578051: goto L_0x00f0;
                case 3143043: goto L_0x00e2;
                case 3148879: goto L_0x00d4;
                case 3344108: goto L_0x00c6;
                case 3373707: goto L_0x00b8;
                case 78845486: goto L_0x00aa;
                case 104482996: goto L_0x009b;
                case 217109576: goto L_0x008d;
                case 365601008: goto L_0x007f;
                case 401643183: goto L_0x0071;
                case 917656469: goto L_0x0063;
                case 917735020: goto L_0x0055;
                case 1027575302: goto L_0x0047;
                case 1671764162: goto L_0x0039;
                case 1790285174: goto L_0x002b;
                case 1847674614: goto L_0x001d;
                case 1924065902: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x017f
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x017f
        L_0x0019:
            r3 = 27
            goto L_0x017f
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x017f
        L_0x0027:
            r3 = 26
            goto L_0x017f
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x017f
        L_0x0035:
            r3 = 25
            goto L_0x017f
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x017f
        L_0x0043:
            r3 = 24
            goto L_0x017f
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x017f
        L_0x0051:
            r3 = 23
            goto L_0x017f
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x017f
        L_0x005f:
            r3 = 22
            goto L_0x017f
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x017f
        L_0x006d:
            r3 = 21
            goto L_0x017f
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x017f
        L_0x007b:
            r3 = 20
            goto L_0x017f
        L_0x007f:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x017f
        L_0x0089:
            r3 = 19
            goto L_0x017f
        L_0x008d:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x017f
        L_0x0097:
            r3 = 18
            goto L_0x017f
        L_0x009b:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x017f
        L_0x00a6:
            r3 = 17
            goto L_0x017f
        L_0x00aa:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x017f
        L_0x00b4:
            r3 = 16
            goto L_0x017f
        L_0x00b8:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x017f
        L_0x00c2:
            r3 = 15
            goto L_0x017f
        L_0x00c6:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x017f
        L_0x00d0:
            r3 = 14
            goto L_0x017f
        L_0x00d4:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x017f
        L_0x00de:
            r3 = 13
            goto L_0x017f
        L_0x00e2:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x017f
        L_0x00ec:
            r3 = 12
            goto L_0x017f
        L_0x00f0:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x017f
        L_0x00fa:
            r3 = 11
            goto L_0x017f
        L_0x00fe:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x017f
        L_0x0108:
            r3 = 10
            goto L_0x017f
        L_0x010c:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0116
            goto L_0x017f
        L_0x0116:
            r3 = 9
            goto L_0x017f
        L_0x011a:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0124
            goto L_0x017f
        L_0x0124:
            r3 = 8
            goto L_0x017f
        L_0x0128:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0131
            goto L_0x017f
        L_0x0131:
            r3 = 7
            goto L_0x017f
        L_0x0133:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x013c
            goto L_0x017f
        L_0x013c:
            r3 = 6
            goto L_0x017f
        L_0x013e:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0147
            goto L_0x017f
        L_0x0147:
            r3 = 5
            goto L_0x017f
        L_0x0149:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0152
            goto L_0x017f
        L_0x0152:
            r3 = 4
            goto L_0x017f
        L_0x0154:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015d
            goto L_0x017f
        L_0x015d:
            r3 = 3
            goto L_0x017f
        L_0x015f:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0168
            goto L_0x017f
        L_0x0168:
            r3 = 2
            goto L_0x017f
        L_0x016a:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0173
            goto L_0x017f
        L_0x0173:
            r3 = r1
            goto L_0x017f
        L_0x0175:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017e
            goto L_0x017f
        L_0x017e:
            r3 = r2
        L_0x017f:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x037b;
                case 1: goto L_0x0371;
                case 2: goto L_0x0367;
                case 3: goto L_0x0359;
                case 4: goto L_0x034b;
                case 5: goto L_0x0341;
                case 6: goto L_0x031d;
                case 7: goto L_0x030b;
                case 8: goto L_0x02f9;
                case 9: goto L_0x02ea;
                case 10: goto L_0x02d8;
                case 11: goto L_0x02c6;
                case 12: goto L_0x02bb;
                case 13: goto L_0x02b0;
                case 14: goto L_0x02a1;
                case 15: goto L_0x0292;
                case 16: goto L_0x0280;
                case 17: goto L_0x026e;
                case 18: goto L_0x025f;
                case 19: goto L_0x0238;
                case 20: goto L_0x021a;
                case 21: goto L_0x020b;
                case 22: goto L_0x01f9;
                case 23: goto L_0x01e7;
                case 24: goto L_0x01d8;
                case 25: goto L_0x01c6;
                case 26: goto L_0x01b4;
                case 27: goto L_0x018b;
                default: goto L_0x0186;
            }
        L_0x0186:
            super.setProperty(r7, r8, r9)
            goto L_0x0389
        L_0x018b:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x019a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0389
        L_0x019a:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01a9
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0389
        L_0x01a9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0389
        L_0x01b4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x01bb
            goto L_0x01c1
        L_0x01bb:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01c1:
            r8.setResponsible(r7, r2)
            goto L_0x0389
        L_0x01c6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x01cd
            goto L_0x01d3
        L_0x01cd:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01d3:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0389
        L_0x01d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x01df
            goto L_0x01e2
        L_0x01df:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x01e2:
            r8.setDisplay(r7, r5)
            goto L_0x0389
        L_0x01e7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x01ee
            goto L_0x01f4
        L_0x01ee:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01f4:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0389
        L_0x01f9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0200
            goto L_0x0206
        L_0x0200:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0206:
            r8.setClipRule(r7, r2)
            goto L_0x0389
        L_0x020b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0212
            goto L_0x0215
        L_0x0212:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0215:
            r8.setClipPath(r7, r5)
            goto L_0x0389
        L_0x021a:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0229
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0389
        L_0x0229:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0389
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0389
        L_0x0238:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0247
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0389
        L_0x0247:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0256
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0389
        L_0x0256:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0389
        L_0x025f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0266
            goto L_0x0269
        L_0x0266:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0269:
            r8.setMarkerStart(r7, r5)
            goto L_0x0389
        L_0x026e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0275
            goto L_0x027b
        L_0x0275:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x027b:
            r8.setVectorEffect(r7, r2)
            goto L_0x0389
        L_0x0280:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0287
            goto L_0x028d
        L_0x0287:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x028d:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x0389
        L_0x0292:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0299
            goto L_0x029c
        L_0x0299:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x029c:
            r8.setName(r7, r5)
            goto L_0x0389
        L_0x02a1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x02a8
            goto L_0x02ab
        L_0x02a8:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02ab:
            r8.setMask(r7, r5)
            goto L_0x0389
        L_0x02b0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x0389
        L_0x02bb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0389
        L_0x02c6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x02cd
            goto L_0x02d3
        L_0x02cd:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x02d3:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x0389
        L_0x02d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x02df
            goto L_0x02e5
        L_0x02df:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x02e5:
            r8.setFillOpacity(r7, r4)
            goto L_0x0389
        L_0x02ea:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x02f1
            goto L_0x02f4
        L_0x02f1:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02f4:
            r8.setPointerEvents(r7, r5)
            goto L_0x0389
        L_0x02f9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0300
            goto L_0x0306
        L_0x0300:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0306:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x0389
        L_0x030b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0312
            goto L_0x0318
        L_0x0312:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x0318:
            r8.setFillRule(r7, r1)
            goto L_0x0389
        L_0x031d:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x032b
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0389
        L_0x032b:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0339
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0389
        L_0x0339:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0389
        L_0x0341:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0389
        L_0x034b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0352
            goto L_0x0355
        L_0x0352:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0355:
            r8.setMarkerMid(r7, r5)
            goto L_0x0389
        L_0x0359:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            if (r9 != 0) goto L_0x0360
            goto L_0x0363
        L_0x0360:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0363:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0389
        L_0x0367:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0389
        L_0x0371:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGClipPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0389
        L_0x037b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x0380
            goto L_0x0386
        L_0x0380:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0386:
            r8.setOpacity(r7, r4)
        L_0x0389:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGClipPathManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
