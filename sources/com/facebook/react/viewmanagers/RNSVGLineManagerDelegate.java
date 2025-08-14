package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGLineManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGLineManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x0187;
                case -1081239615: goto L_0x017c;
                case -993894751: goto L_0x0171;
                case -933864895: goto L_0x0166;
                case -933857362: goto L_0x015b;
                case -891980232: goto L_0x0150;
                case -729118945: goto L_0x0145;
                case -416535885: goto L_0x013a;
                case -293492298: goto L_0x012c;
                case -53677816: goto L_0x011e;
                case -44578051: goto L_0x0110;
                case 3769: goto L_0x0101;
                case 3770: goto L_0x00f2;
                case 3800: goto L_0x00e3;
                case 3801: goto L_0x00d4;
                case 3143043: goto L_0x00c6;
                case 3344108: goto L_0x00b8;
                case 3373707: goto L_0x00aa;
                case 78845486: goto L_0x009c;
                case 104482996: goto L_0x008d;
                case 217109576: goto L_0x007f;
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
            goto L_0x0191
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x0191
        L_0x0019:
            r3 = 28
            goto L_0x0191
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x0191
        L_0x0027:
            r3 = 27
            goto L_0x0191
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x0191
        L_0x0035:
            r3 = 26
            goto L_0x0191
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x0191
        L_0x0043:
            r3 = 25
            goto L_0x0191
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x0191
        L_0x0051:
            r3 = 24
            goto L_0x0191
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x0191
        L_0x005f:
            r3 = 23
            goto L_0x0191
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x0191
        L_0x006d:
            r3 = 22
            goto L_0x0191
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x0191
        L_0x007b:
            r3 = 21
            goto L_0x0191
        L_0x007f:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x0191
        L_0x0089:
            r3 = 20
            goto L_0x0191
        L_0x008d:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x0191
        L_0x0098:
            r3 = 19
            goto L_0x0191
        L_0x009c:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x0191
        L_0x00a6:
            r3 = 18
            goto L_0x0191
        L_0x00aa:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x0191
        L_0x00b4:
            r3 = 17
            goto L_0x0191
        L_0x00b8:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x0191
        L_0x00c2:
            r3 = 16
            goto L_0x0191
        L_0x00c6:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x0191
        L_0x00d0:
            r3 = 15
            goto L_0x0191
        L_0x00d4:
            java.lang.String r0 = "y2"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00df
            goto L_0x0191
        L_0x00df:
            r3 = 14
            goto L_0x0191
        L_0x00e3:
            java.lang.String r0 = "y1"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ee
            goto L_0x0191
        L_0x00ee:
            r3 = 13
            goto L_0x0191
        L_0x00f2:
            java.lang.String r0 = "x2"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fd
            goto L_0x0191
        L_0x00fd:
            r3 = 12
            goto L_0x0191
        L_0x0101:
            java.lang.String r0 = "x1"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x010c
            goto L_0x0191
        L_0x010c:
            r3 = 11
            goto L_0x0191
        L_0x0110:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x011a
            goto L_0x0191
        L_0x011a:
            r3 = 10
            goto L_0x0191
        L_0x011e:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0128
            goto L_0x0191
        L_0x0128:
            r3 = 9
            goto L_0x0191
        L_0x012c:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0136
            goto L_0x0191
        L_0x0136:
            r3 = 8
            goto L_0x0191
        L_0x013a:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0143
            goto L_0x0191
        L_0x0143:
            r3 = 7
            goto L_0x0191
        L_0x0145:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014e
            goto L_0x0191
        L_0x014e:
            r3 = 6
            goto L_0x0191
        L_0x0150:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0159
            goto L_0x0191
        L_0x0159:
            r3 = 5
            goto L_0x0191
        L_0x015b:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0164
            goto L_0x0191
        L_0x0164:
            r3 = 4
            goto L_0x0191
        L_0x0166:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016f
            goto L_0x0191
        L_0x016f:
            r3 = 3
            goto L_0x0191
        L_0x0171:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017a
            goto L_0x0191
        L_0x017a:
            r3 = 2
            goto L_0x0191
        L_0x017c:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0185
            goto L_0x0191
        L_0x0185:
            r3 = r1
            goto L_0x0191
        L_0x0187:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0190
            goto L_0x0191
        L_0x0190:
            r3 = r2
        L_0x0191:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x03d1;
                case 1: goto L_0x03c7;
                case 2: goto L_0x03bd;
                case 3: goto L_0x03af;
                case 4: goto L_0x03a1;
                case 5: goto L_0x0397;
                case 6: goto L_0x0386;
                case 7: goto L_0x0375;
                case 8: goto L_0x0366;
                case 9: goto L_0x0354;
                case 10: goto L_0x0342;
                case 11: goto L_0x031b;
                case 12: goto L_0x02f4;
                case 13: goto L_0x02cd;
                case 14: goto L_0x02a6;
                case 15: goto L_0x029b;
                case 16: goto L_0x028c;
                case 17: goto L_0x027d;
                case 18: goto L_0x026b;
                case 19: goto L_0x0259;
                case 20: goto L_0x024a;
                case 21: goto L_0x022c;
                case 22: goto L_0x021d;
                case 23: goto L_0x020b;
                case 24: goto L_0x01f9;
                case 25: goto L_0x01ea;
                case 26: goto L_0x01d8;
                case 27: goto L_0x01c6;
                case 28: goto L_0x019d;
                default: goto L_0x0198;
            }
        L_0x0198:
            super.setProperty(r7, r8, r9)
            goto L_0x03df
        L_0x019d:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01ac
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x01ac:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01bb
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03df
        L_0x01bb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x01c6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x01cd
            goto L_0x01d3
        L_0x01cd:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01d3:
            r8.setResponsible(r7, r2)
            goto L_0x03df
        L_0x01d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x01df
            goto L_0x01e5
        L_0x01df:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01e5:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x03df
        L_0x01ea:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x01f1
            goto L_0x01f4
        L_0x01f1:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x01f4:
            r8.setDisplay(r7, r5)
            goto L_0x03df
        L_0x01f9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0200
            goto L_0x0206
        L_0x0200:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0206:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x03df
        L_0x020b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0212
            goto L_0x0218
        L_0x0212:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0218:
            r8.setClipRule(r7, r2)
            goto L_0x03df
        L_0x021d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0224
            goto L_0x0227
        L_0x0224:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0227:
            r8.setClipPath(r7, r5)
            goto L_0x03df
        L_0x022c:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x023b
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x023b:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x03df
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x03df
        L_0x024a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0251
            goto L_0x0254
        L_0x0251:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0254:
            r8.setMarkerStart(r7, r5)
            goto L_0x03df
        L_0x0259:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0260
            goto L_0x0266
        L_0x0260:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0266:
            r8.setVectorEffect(r7, r2)
            goto L_0x03df
        L_0x026b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0272
            goto L_0x0278
        L_0x0272:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0278:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x03df
        L_0x027d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0284
            goto L_0x0287
        L_0x0284:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0287:
            r8.setName(r7, r5)
            goto L_0x03df
        L_0x028c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0293
            goto L_0x0296
        L_0x0293:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0296:
            r8.setMask(r7, r5)
            goto L_0x03df
        L_0x029b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x03df
        L_0x02a6:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02b5
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY2((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x02b5:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02c4
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY2((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03df
        L_0x02c4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            r8.setY2((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03df
        L_0x02cd:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02dc
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY1((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x02dc:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02eb
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY1((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03df
        L_0x02eb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            r8.setY1((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03df
        L_0x02f4:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0303
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX2((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x0303:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0312
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX2((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03df
        L_0x0312:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            r8.setX2((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03df
        L_0x031b:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x032a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX1((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03df
        L_0x032a:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0339
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX1((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03df
        L_0x0339:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            r8.setX1((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03df
        L_0x0342:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x0349
            goto L_0x034f
        L_0x0349:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x034f:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x03df
        L_0x0354:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x035b
            goto L_0x0361
        L_0x035b:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0361:
            r8.setFillOpacity(r7, r4)
            goto L_0x03df
        L_0x0366:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x036d
            goto L_0x0370
        L_0x036d:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0370:
            r8.setPointerEvents(r7, r5)
            goto L_0x03df
        L_0x0375:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x037c
            goto L_0x0382
        L_0x037c:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0382:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x03df
        L_0x0386:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x038d
            goto L_0x0393
        L_0x038d:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x0393:
            r8.setFillRule(r7, r1)
            goto L_0x03df
        L_0x0397:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x03df
        L_0x03a1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x03a8
            goto L_0x03ab
        L_0x03a8:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03ab:
            r8.setMarkerMid(r7, r5)
            goto L_0x03df
        L_0x03af:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            if (r9 != 0) goto L_0x03b6
            goto L_0x03b9
        L_0x03b6:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03b9:
            r8.setMarkerEnd(r7, r5)
            goto L_0x03df
        L_0x03bd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x03df
        L_0x03c7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGLineManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGLineManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x03df
        L_0x03d1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x03d6
            goto L_0x03dc
        L_0x03d6:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03dc:
            r8.setOpacity(r7, r4)
        L_0x03df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGLineManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
