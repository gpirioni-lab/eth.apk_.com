package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGPathManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGPathManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x0159;
                case -1081239615: goto L_0x014e;
                case -993894751: goto L_0x0143;
                case -933864895: goto L_0x0138;
                case -933857362: goto L_0x012d;
                case -891980232: goto L_0x0122;
                case -729118945: goto L_0x0117;
                case -416535885: goto L_0x010c;
                case -293492298: goto L_0x00fe;
                case -53677816: goto L_0x00f0;
                case -44578051: goto L_0x00e2;
                case 100: goto L_0x00d4;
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
            goto L_0x0163
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x0163
        L_0x0019:
            r3 = 25
            goto L_0x0163
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x0163
        L_0x0027:
            r3 = 24
            goto L_0x0163
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x0163
        L_0x0035:
            r3 = 23
            goto L_0x0163
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x0163
        L_0x0043:
            r3 = 22
            goto L_0x0163
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x0163
        L_0x0051:
            r3 = 21
            goto L_0x0163
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x0163
        L_0x005f:
            r3 = 20
            goto L_0x0163
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x0163
        L_0x006d:
            r3 = 19
            goto L_0x0163
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x0163
        L_0x007b:
            r3 = 18
            goto L_0x0163
        L_0x007f:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x0163
        L_0x0089:
            r3 = 17
            goto L_0x0163
        L_0x008d:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x0163
        L_0x0098:
            r3 = 16
            goto L_0x0163
        L_0x009c:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x0163
        L_0x00a6:
            r3 = 15
            goto L_0x0163
        L_0x00aa:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x0163
        L_0x00b4:
            r3 = 14
            goto L_0x0163
        L_0x00b8:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x0163
        L_0x00c2:
            r3 = 13
            goto L_0x0163
        L_0x00c6:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x0163
        L_0x00d0:
            r3 = 12
            goto L_0x0163
        L_0x00d4:
            java.lang.String r0 = "d"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x0163
        L_0x00de:
            r3 = 11
            goto L_0x0163
        L_0x00e2:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x0163
        L_0x00ec:
            r3 = 10
            goto L_0x0163
        L_0x00f0:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x0163
        L_0x00fa:
            r3 = 9
            goto L_0x0163
        L_0x00fe:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x0163
        L_0x0108:
            r3 = 8
            goto L_0x0163
        L_0x010c:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0115
            goto L_0x0163
        L_0x0115:
            r3 = 7
            goto L_0x0163
        L_0x0117:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0120
            goto L_0x0163
        L_0x0120:
            r3 = 6
            goto L_0x0163
        L_0x0122:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x012b
            goto L_0x0163
        L_0x012b:
            r3 = 5
            goto L_0x0163
        L_0x012d:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0136
            goto L_0x0163
        L_0x0136:
            r3 = 4
            goto L_0x0163
        L_0x0138:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0141
            goto L_0x0163
        L_0x0141:
            r3 = 3
            goto L_0x0163
        L_0x0143:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014c
            goto L_0x0163
        L_0x014c:
            r3 = 2
            goto L_0x0163
        L_0x014e:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0157
            goto L_0x0163
        L_0x0157:
            r3 = r1
            goto L_0x0163
        L_0x0159:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0162
            goto L_0x0163
        L_0x0162:
            r3 = r2
        L_0x0163:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0316;
                case 1: goto L_0x030c;
                case 2: goto L_0x0302;
                case 3: goto L_0x02f4;
                case 4: goto L_0x02e6;
                case 5: goto L_0x02dc;
                case 6: goto L_0x02cb;
                case 7: goto L_0x02ba;
                case 8: goto L_0x02ab;
                case 9: goto L_0x0299;
                case 10: goto L_0x0287;
                case 11: goto L_0x0278;
                case 12: goto L_0x026d;
                case 13: goto L_0x025e;
                case 14: goto L_0x024f;
                case 15: goto L_0x023d;
                case 16: goto L_0x022b;
                case 17: goto L_0x021c;
                case 18: goto L_0x01fe;
                case 19: goto L_0x01ef;
                case 20: goto L_0x01dd;
                case 21: goto L_0x01cb;
                case 22: goto L_0x01bc;
                case 23: goto L_0x01aa;
                case 24: goto L_0x0198;
                case 25: goto L_0x016f;
                default: goto L_0x016a;
            }
        L_0x016a:
            super.setProperty(r7, r8, r9)
            goto L_0x0324
        L_0x016f:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x017e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0324
        L_0x017e:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x018d
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0324
        L_0x018d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0324
        L_0x0198:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x019f
            goto L_0x01a5
        L_0x019f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01a5:
            r8.setResponsible(r7, r2)
            goto L_0x0324
        L_0x01aa:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x01b1
            goto L_0x01b7
        L_0x01b1:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01b7:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0324
        L_0x01bc:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x01c3
            goto L_0x01c6
        L_0x01c3:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x01c6:
            r8.setDisplay(r7, r5)
            goto L_0x0324
        L_0x01cb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x01d2
            goto L_0x01d8
        L_0x01d2:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01d8:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0324
        L_0x01dd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x01e4
            goto L_0x01ea
        L_0x01e4:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01ea:
            r8.setClipRule(r7, r2)
            goto L_0x0324
        L_0x01ef:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x01f6
            goto L_0x01f9
        L_0x01f6:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x01f9:
            r8.setClipPath(r7, r5)
            goto L_0x0324
        L_0x01fe:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x020d
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0324
        L_0x020d:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0324
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0324
        L_0x021c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x0223
            goto L_0x0226
        L_0x0223:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0226:
            r8.setMarkerStart(r7, r5)
            goto L_0x0324
        L_0x022b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x0232
            goto L_0x0238
        L_0x0232:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0238:
            r8.setVectorEffect(r7, r2)
            goto L_0x0324
        L_0x023d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x0244
            goto L_0x024a
        L_0x0244:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x024a:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x0324
        L_0x024f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x0256
            goto L_0x0259
        L_0x0256:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0259:
            r8.setName(r7, r5)
            goto L_0x0324
        L_0x025e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x0265
            goto L_0x0268
        L_0x0265:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0268:
            r8.setMask(r7, r5)
            goto L_0x0324
        L_0x026d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0324
        L_0x0278:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x027f
            goto L_0x0282
        L_0x027f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0282:
            r8.setD(r7, r5)
            goto L_0x0324
        L_0x0287:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x028e
            goto L_0x0294
        L_0x028e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0294:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x0324
        L_0x0299:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x02a0
            goto L_0x02a6
        L_0x02a0:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x02a6:
            r8.setFillOpacity(r7, r4)
            goto L_0x0324
        L_0x02ab:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x02b2
            goto L_0x02b5
        L_0x02b2:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02b5:
            r8.setPointerEvents(r7, r5)
            goto L_0x0324
        L_0x02ba:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x02c1
            goto L_0x02c7
        L_0x02c1:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x02c7:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x0324
        L_0x02cb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x02d2
            goto L_0x02d8
        L_0x02d2:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x02d8:
            r8.setFillRule(r7, r1)
            goto L_0x0324
        L_0x02dc:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0324
        L_0x02e6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x02ed
            goto L_0x02f0
        L_0x02ed:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02f0:
            r8.setMarkerMid(r7, r5)
            goto L_0x0324
        L_0x02f4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            if (r9 != 0) goto L_0x02fb
            goto L_0x02fe
        L_0x02fb:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02fe:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0324
        L_0x0302:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0324
        L_0x030c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0324
        L_0x0316:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x031b
            goto L_0x0321
        L_0x031b:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0321:
            r8.setOpacity(r7, r4)
        L_0x0324:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGPathManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
