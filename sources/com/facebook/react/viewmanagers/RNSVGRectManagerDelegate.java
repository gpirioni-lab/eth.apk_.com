package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGRectManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGRectManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x01a2;
                case -1221029593: goto L_0x0197;
                case -1081239615: goto L_0x018c;
                case -993894751: goto L_0x0181;
                case -933864895: goto L_0x0176;
                case -933857362: goto L_0x016b;
                case -891980232: goto L_0x0160;
                case -729118945: goto L_0x0155;
                case -416535885: goto L_0x0147;
                case -293492298: goto L_0x0139;
                case -53677816: goto L_0x012b;
                case -44578051: goto L_0x011d;
                case 120: goto L_0x010e;
                case 121: goto L_0x00ff;
                case 3654: goto L_0x00f1;
                case 3655: goto L_0x00e3;
                case 3143043: goto L_0x00d5;
                case 3344108: goto L_0x00c7;
                case 3373707: goto L_0x00b9;
                case 78845486: goto L_0x00ab;
                case 104482996: goto L_0x009c;
                case 113126854: goto L_0x008d;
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
            goto L_0x01ac
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x01ac
        L_0x0019:
            r3 = 30
            goto L_0x01ac
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x01ac
        L_0x0027:
            r3 = 29
            goto L_0x01ac
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x01ac
        L_0x0035:
            r3 = 28
            goto L_0x01ac
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x01ac
        L_0x0043:
            r3 = 27
            goto L_0x01ac
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x01ac
        L_0x0051:
            r3 = 26
            goto L_0x01ac
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x01ac
        L_0x005f:
            r3 = 25
            goto L_0x01ac
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x01ac
        L_0x006d:
            r3 = 24
            goto L_0x01ac
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x01ac
        L_0x007b:
            r3 = 23
            goto L_0x01ac
        L_0x007f:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x01ac
        L_0x0089:
            r3 = 22
            goto L_0x01ac
        L_0x008d:
            java.lang.String r0 = "width"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x01ac
        L_0x0098:
            r3 = 21
            goto L_0x01ac
        L_0x009c:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a7
            goto L_0x01ac
        L_0x00a7:
            r3 = 20
            goto L_0x01ac
        L_0x00ab:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b5
            goto L_0x01ac
        L_0x00b5:
            r3 = 19
            goto L_0x01ac
        L_0x00b9:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c3
            goto L_0x01ac
        L_0x00c3:
            r3 = 18
            goto L_0x01ac
        L_0x00c7:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d1
            goto L_0x01ac
        L_0x00d1:
            r3 = 17
            goto L_0x01ac
        L_0x00d5:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00df
            goto L_0x01ac
        L_0x00df:
            r3 = 16
            goto L_0x01ac
        L_0x00e3:
            java.lang.String r0 = "ry"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ed
            goto L_0x01ac
        L_0x00ed:
            r3 = 15
            goto L_0x01ac
        L_0x00f1:
            java.lang.String r0 = "rx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fb
            goto L_0x01ac
        L_0x00fb:
            r3 = 14
            goto L_0x01ac
        L_0x00ff:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x010a
            goto L_0x01ac
        L_0x010a:
            r3 = 13
            goto L_0x01ac
        L_0x010e:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0119
            goto L_0x01ac
        L_0x0119:
            r3 = 12
            goto L_0x01ac
        L_0x011d:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0127
            goto L_0x01ac
        L_0x0127:
            r3 = 11
            goto L_0x01ac
        L_0x012b:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0135
            goto L_0x01ac
        L_0x0135:
            r3 = 10
            goto L_0x01ac
        L_0x0139:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0143
            goto L_0x01ac
        L_0x0143:
            r3 = 9
            goto L_0x01ac
        L_0x0147:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0151
            goto L_0x01ac
        L_0x0151:
            r3 = 8
            goto L_0x01ac
        L_0x0155:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015e
            goto L_0x01ac
        L_0x015e:
            r3 = 7
            goto L_0x01ac
        L_0x0160:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0169
            goto L_0x01ac
        L_0x0169:
            r3 = 6
            goto L_0x01ac
        L_0x016b:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0174
            goto L_0x01ac
        L_0x0174:
            r3 = 5
            goto L_0x01ac
        L_0x0176:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017f
            goto L_0x01ac
        L_0x017f:
            r3 = 4
            goto L_0x01ac
        L_0x0181:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x018a
            goto L_0x01ac
        L_0x018a:
            r3 = 3
            goto L_0x01ac
        L_0x018c:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0195
            goto L_0x01ac
        L_0x0195:
            r3 = 2
            goto L_0x01ac
        L_0x0197:
            java.lang.String r0 = "height"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a0
            goto L_0x01ac
        L_0x01a0:
            r3 = r1
            goto L_0x01ac
        L_0x01a2:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01ab
            goto L_0x01ac
        L_0x01ab:
            r3 = r2
        L_0x01ac:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0439;
                case 1: goto L_0x0415;
                case 2: goto L_0x040b;
                case 3: goto L_0x0401;
                case 4: goto L_0x03f3;
                case 5: goto L_0x03e5;
                case 6: goto L_0x03db;
                case 7: goto L_0x03c9;
                case 8: goto L_0x03b7;
                case 9: goto L_0x03a8;
                case 10: goto L_0x0396;
                case 11: goto L_0x0384;
                case 12: goto L_0x035d;
                case 13: goto L_0x0336;
                case 14: goto L_0x030f;
                case 15: goto L_0x02e8;
                case 16: goto L_0x02dd;
                case 17: goto L_0x02ce;
                case 18: goto L_0x02bf;
                case 19: goto L_0x02ad;
                case 20: goto L_0x029b;
                case 21: goto L_0x0274;
                case 22: goto L_0x0265;
                case 23: goto L_0x0247;
                case 24: goto L_0x0238;
                case 25: goto L_0x0226;
                case 26: goto L_0x0214;
                case 27: goto L_0x0205;
                case 28: goto L_0x01f3;
                case 29: goto L_0x01e1;
                case 30: goto L_0x01b8;
                default: goto L_0x01b3;
            }
        L_0x01b3:
            super.setProperty(r7, r8, r9)
            goto L_0x0447
        L_0x01b8:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01c7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x01c7:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01d6
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x01d6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x01e1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x01e8
            goto L_0x01ee
        L_0x01e8:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01ee:
            r8.setResponsible(r7, r2)
            goto L_0x0447
        L_0x01f3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x01fa
            goto L_0x0200
        L_0x01fa:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0200:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0447
        L_0x0205:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x020c
            goto L_0x020f
        L_0x020c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x020f:
            r8.setDisplay(r7, r5)
            goto L_0x0447
        L_0x0214:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x021b
            goto L_0x0221
        L_0x021b:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0221:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0447
        L_0x0226:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x022d
            goto L_0x0233
        L_0x022d:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0233:
            r8.setClipRule(r7, r2)
            goto L_0x0447
        L_0x0238:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x023f
            goto L_0x0242
        L_0x023f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0242:
            r8.setClipPath(r7, r5)
            goto L_0x0447
        L_0x0247:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0256
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x0256:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0447
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0447
        L_0x0265:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x026c
            goto L_0x026f
        L_0x026c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x026f:
            r8.setMarkerStart(r7, r5)
            goto L_0x0447
        L_0x0274:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0283
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x0283:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0292
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x0292:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            r8.setWidth((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0447
        L_0x029b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x02a2
            goto L_0x02a8
        L_0x02a2:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02a8:
            r8.setVectorEffect(r7, r2)
            goto L_0x0447
        L_0x02ad:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x02b4
            goto L_0x02ba
        L_0x02b4:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x02ba:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x0447
        L_0x02bf:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x02c6
            goto L_0x02c9
        L_0x02c6:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02c9:
            r8.setName(r7, r5)
            goto L_0x0447
        L_0x02ce:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x02d5
            goto L_0x02d8
        L_0x02d5:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02d8:
            r8.setMask(r7, r5)
            goto L_0x0447
        L_0x02dd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0447
        L_0x02e8:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02f7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setRy((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x02f7:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0306
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setRy((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x0306:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            r8.setRy((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0447
        L_0x030f:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x031e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setRx((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x031e:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x032d
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setRx((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x032d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            r8.setRx((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0447
        L_0x0336:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0345
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x0345:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0354
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x0354:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            r8.setY((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0447
        L_0x035d:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x036c
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x036c:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x037b
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x037b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            r8.setX((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0447
        L_0x0384:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x038b
            goto L_0x0391
        L_0x038b:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0391:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x0447
        L_0x0396:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x039d
            goto L_0x03a3
        L_0x039d:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03a3:
            r8.setFillOpacity(r7, r4)
            goto L_0x0447
        L_0x03a8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x03af
            goto L_0x03b2
        L_0x03af:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03b2:
            r8.setPointerEvents(r7, r5)
            goto L_0x0447
        L_0x03b7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x03be
            goto L_0x03c4
        L_0x03be:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03c4:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x0447
        L_0x03c9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x03d0
            goto L_0x03d6
        L_0x03d0:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x03d6:
            r8.setFillRule(r7, r1)
            goto L_0x0447
        L_0x03db:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0447
        L_0x03e5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x03ec
            goto L_0x03ef
        L_0x03ec:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03ef:
            r8.setMarkerMid(r7, r5)
            goto L_0x0447
        L_0x03f3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            if (r9 != 0) goto L_0x03fa
            goto L_0x03fd
        L_0x03fa:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03fd:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0447
        L_0x0401:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0447
        L_0x040b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0447
        L_0x0415:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0423
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setHeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0447
        L_0x0423:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0431
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setHeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0447
        L_0x0431:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGRectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGRectManagerInterface) r8
            r8.setHeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0447
        L_0x0439:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x043e
            goto L_0x0444
        L_0x043e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0444:
            r8.setOpacity(r7, r4)
        L_0x0447:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGRectManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
