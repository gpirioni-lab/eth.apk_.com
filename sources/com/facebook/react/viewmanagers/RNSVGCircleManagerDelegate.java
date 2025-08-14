package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGCircleManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGCircleManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -729118945: goto L_0x0133;
                case -416535885: goto L_0x0128;
                case -293492298: goto L_0x011a;
                case -53677816: goto L_0x010c;
                case -44578051: goto L_0x00fe;
                case 114: goto L_0x00f0;
                case 3189: goto L_0x00e2;
                case 3190: goto L_0x00d4;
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
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x017f
        L_0x0089:
            r3 = 19
            goto L_0x017f
        L_0x008d:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x017f
        L_0x0098:
            r3 = 18
            goto L_0x017f
        L_0x009c:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x017f
        L_0x00a6:
            r3 = 17
            goto L_0x017f
        L_0x00aa:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x017f
        L_0x00b4:
            r3 = 16
            goto L_0x017f
        L_0x00b8:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x017f
        L_0x00c2:
            r3 = 15
            goto L_0x017f
        L_0x00c6:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x017f
        L_0x00d0:
            r3 = 14
            goto L_0x017f
        L_0x00d4:
            java.lang.String r0 = "cy"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x017f
        L_0x00de:
            r3 = 13
            goto L_0x017f
        L_0x00e2:
            java.lang.String r0 = "cx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x017f
        L_0x00ec:
            r3 = 12
            goto L_0x017f
        L_0x00f0:
            java.lang.String r0 = "r"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x017f
        L_0x00fa:
            r3 = 11
            goto L_0x017f
        L_0x00fe:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x017f
        L_0x0108:
            r3 = 10
            goto L_0x017f
        L_0x010c:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0116
            goto L_0x017f
        L_0x0116:
            r3 = 9
            goto L_0x017f
        L_0x011a:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0124
            goto L_0x017f
        L_0x0124:
            r3 = 8
            goto L_0x017f
        L_0x0128:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0131
            goto L_0x017f
        L_0x0131:
            r3 = 7
            goto L_0x017f
        L_0x0133:
            java.lang.String r0 = "fillRule"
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
                case 0: goto L_0x0398;
                case 1: goto L_0x038e;
                case 2: goto L_0x0384;
                case 3: goto L_0x0376;
                case 4: goto L_0x0368;
                case 5: goto L_0x035e;
                case 6: goto L_0x034d;
                case 7: goto L_0x033c;
                case 8: goto L_0x032d;
                case 9: goto L_0x031b;
                case 10: goto L_0x0309;
                case 11: goto L_0x02e2;
                case 12: goto L_0x02bb;
                case 13: goto L_0x0294;
                case 14: goto L_0x0289;
                case 15: goto L_0x027a;
                case 16: goto L_0x026b;
                case 17: goto L_0x0259;
                case 18: goto L_0x0247;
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
            goto L_0x03a6
        L_0x018b:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x019a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03a6
        L_0x019a:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01a9
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03a6
        L_0x01a9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03a6
        L_0x01b4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x01bb
            goto L_0x01c1
        L_0x01bb:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01c1:
            r8.setResponsible(r7, r2)
            goto L_0x03a6
        L_0x01c6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x01cd
            goto L_0x01d3
        L_0x01cd:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01d3:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x03a6
        L_0x01d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x01df
            goto L_0x01e2
        L_0x01df:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x01e2:
            r8.setDisplay(r7, r5)
            goto L_0x03a6
        L_0x01e7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x01ee
            goto L_0x01f4
        L_0x01ee:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01f4:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x03a6
        L_0x01f9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0200
            goto L_0x0206
        L_0x0200:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0206:
            r8.setClipRule(r7, r2)
            goto L_0x03a6
        L_0x020b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0212
            goto L_0x0215
        L_0x0212:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0215:
            r8.setClipPath(r7, r5)
            goto L_0x03a6
        L_0x021a:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0229
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03a6
        L_0x0229:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x03a6
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x03a6
        L_0x0238:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x023f
            goto L_0x0242
        L_0x023f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0242:
            r8.setMarkerStart(r7, r5)
            goto L_0x03a6
        L_0x0247:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x024e
            goto L_0x0254
        L_0x024e:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0254:
            r8.setVectorEffect(r7, r2)
            goto L_0x03a6
        L_0x0259:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0260
            goto L_0x0266
        L_0x0260:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0266:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x03a6
        L_0x026b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0272
            goto L_0x0275
        L_0x0272:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0275:
            r8.setName(r7, r5)
            goto L_0x03a6
        L_0x027a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0281
            goto L_0x0284
        L_0x0281:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0284:
            r8.setMask(r7, r5)
            goto L_0x03a6
        L_0x0289:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x03a6
        L_0x0294:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02a3
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setCy((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03a6
        L_0x02a3:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02b2
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setCy((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03a6
        L_0x02b2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            r8.setCy((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03a6
        L_0x02bb:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02ca
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setCx((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03a6
        L_0x02ca:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02d9
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setCx((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03a6
        L_0x02d9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            r8.setCx((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03a6
        L_0x02e2:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02f1
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setR((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03a6
        L_0x02f1:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0300
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setR((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03a6
        L_0x0300:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            r8.setR((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03a6
        L_0x0309:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0310
            goto L_0x0316
        L_0x0310:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0316:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x03a6
        L_0x031b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0322
            goto L_0x0328
        L_0x0322:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0328:
            r8.setFillOpacity(r7, r4)
            goto L_0x03a6
        L_0x032d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0334
            goto L_0x0337
        L_0x0334:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0337:
            r8.setPointerEvents(r7, r5)
            goto L_0x03a6
        L_0x033c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0343
            goto L_0x0349
        L_0x0343:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0349:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x03a6
        L_0x034d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x0354
            goto L_0x035a
        L_0x0354:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x035a:
            r8.setFillRule(r7, r1)
            goto L_0x03a6
        L_0x035e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x03a6
        L_0x0368:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x036f
            goto L_0x0372
        L_0x036f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0372:
            r8.setMarkerMid(r7, r5)
            goto L_0x03a6
        L_0x0376:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            if (r9 != 0) goto L_0x037d
            goto L_0x0380
        L_0x037d:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0380:
            r8.setMarkerEnd(r7, r5)
            goto L_0x03a6
        L_0x0384:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x03a6
        L_0x038e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGCircleManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGCircleManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x03a6
        L_0x0398:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x039d
            goto L_0x03a3
        L_0x039d:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03a3:
            r8.setOpacity(r7, r4)
        L_0x03a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGCircleManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
