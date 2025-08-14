package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGUseManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGUseManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x0194;
                case -1221029593: goto L_0x0189;
                case -1081239615: goto L_0x017e;
                case -993894751: goto L_0x0173;
                case -933864895: goto L_0x0168;
                case -933857362: goto L_0x015d;
                case -891980232: goto L_0x0152;
                case -729118945: goto L_0x0147;
                case -416535885: goto L_0x0139;
                case -293492298: goto L_0x012b;
                case -53677816: goto L_0x011d;
                case -44578051: goto L_0x010f;
                case 120: goto L_0x0100;
                case 121: goto L_0x00f1;
                case 3143043: goto L_0x00e3;
                case 3211051: goto L_0x00d5;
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
            goto L_0x019e
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x019e
        L_0x0019:
            r3 = 29
            goto L_0x019e
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x019e
        L_0x0027:
            r3 = 28
            goto L_0x019e
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x019e
        L_0x0035:
            r3 = 27
            goto L_0x019e
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x019e
        L_0x0043:
            r3 = 26
            goto L_0x019e
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x019e
        L_0x0051:
            r3 = 25
            goto L_0x019e
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x019e
        L_0x005f:
            r3 = 24
            goto L_0x019e
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x019e
        L_0x006d:
            r3 = 23
            goto L_0x019e
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x019e
        L_0x007b:
            r3 = 22
            goto L_0x019e
        L_0x007f:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x019e
        L_0x0089:
            r3 = 21
            goto L_0x019e
        L_0x008d:
            java.lang.String r0 = "width"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x019e
        L_0x0098:
            r3 = 20
            goto L_0x019e
        L_0x009c:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a7
            goto L_0x019e
        L_0x00a7:
            r3 = 19
            goto L_0x019e
        L_0x00ab:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b5
            goto L_0x019e
        L_0x00b5:
            r3 = 18
            goto L_0x019e
        L_0x00b9:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c3
            goto L_0x019e
        L_0x00c3:
            r3 = 17
            goto L_0x019e
        L_0x00c7:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d1
            goto L_0x019e
        L_0x00d1:
            r3 = 16
            goto L_0x019e
        L_0x00d5:
            java.lang.String r0 = "href"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00df
            goto L_0x019e
        L_0x00df:
            r3 = 15
            goto L_0x019e
        L_0x00e3:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ed
            goto L_0x019e
        L_0x00ed:
            r3 = 14
            goto L_0x019e
        L_0x00f1:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fc
            goto L_0x019e
        L_0x00fc:
            r3 = 13
            goto L_0x019e
        L_0x0100:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x010b
            goto L_0x019e
        L_0x010b:
            r3 = 12
            goto L_0x019e
        L_0x010f:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0119
            goto L_0x019e
        L_0x0119:
            r3 = 11
            goto L_0x019e
        L_0x011d:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0127
            goto L_0x019e
        L_0x0127:
            r3 = 10
            goto L_0x019e
        L_0x012b:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0135
            goto L_0x019e
        L_0x0135:
            r3 = 9
            goto L_0x019e
        L_0x0139:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0143
            goto L_0x019e
        L_0x0143:
            r3 = 8
            goto L_0x019e
        L_0x0147:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0150
            goto L_0x019e
        L_0x0150:
            r3 = 7
            goto L_0x019e
        L_0x0152:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015b
            goto L_0x019e
        L_0x015b:
            r3 = 6
            goto L_0x019e
        L_0x015d:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0166
            goto L_0x019e
        L_0x0166:
            r3 = 5
            goto L_0x019e
        L_0x0168:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0171
            goto L_0x019e
        L_0x0171:
            r3 = 4
            goto L_0x019e
        L_0x0173:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017c
            goto L_0x019e
        L_0x017c:
            r3 = 3
            goto L_0x019e
        L_0x017e:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0187
            goto L_0x019e
        L_0x0187:
            r3 = 2
            goto L_0x019e
        L_0x0189:
            java.lang.String r0 = "height"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0192
            goto L_0x019e
        L_0x0192:
            r3 = r1
            goto L_0x019e
        L_0x0194:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x019d
            goto L_0x019e
        L_0x019d:
            r3 = r2
        L_0x019e:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x03ec;
                case 1: goto L_0x03c8;
                case 2: goto L_0x03be;
                case 3: goto L_0x03b4;
                case 4: goto L_0x03a6;
                case 5: goto L_0x0398;
                case 6: goto L_0x038e;
                case 7: goto L_0x037c;
                case 8: goto L_0x036a;
                case 9: goto L_0x035b;
                case 10: goto L_0x0349;
                case 11: goto L_0x0337;
                case 12: goto L_0x0310;
                case 13: goto L_0x02e9;
                case 14: goto L_0x02de;
                case 15: goto L_0x02cf;
                case 16: goto L_0x02c0;
                case 17: goto L_0x02b1;
                case 18: goto L_0x029f;
                case 19: goto L_0x028d;
                case 20: goto L_0x0266;
                case 21: goto L_0x0257;
                case 22: goto L_0x0239;
                case 23: goto L_0x022a;
                case 24: goto L_0x0218;
                case 25: goto L_0x0206;
                case 26: goto L_0x01f7;
                case 27: goto L_0x01e5;
                case 28: goto L_0x01d3;
                case 29: goto L_0x01aa;
                default: goto L_0x01a5;
            }
        L_0x01a5:
            super.setProperty(r7, r8, r9)
            goto L_0x03fa
        L_0x01aa:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01b9
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x01b9:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01c8
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03fa
        L_0x01c8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x01d3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x01da
            goto L_0x01e0
        L_0x01da:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01e0:
            r8.setResponsible(r7, r2)
            goto L_0x03fa
        L_0x01e5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x01ec
            goto L_0x01f2
        L_0x01ec:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01f2:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x03fa
        L_0x01f7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x01fe
            goto L_0x0201
        L_0x01fe:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0201:
            r8.setDisplay(r7, r5)
            goto L_0x03fa
        L_0x0206:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x020d
            goto L_0x0213
        L_0x020d:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0213:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x03fa
        L_0x0218:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x021f
            goto L_0x0225
        L_0x021f:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0225:
            r8.setClipRule(r7, r2)
            goto L_0x03fa
        L_0x022a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x0231
            goto L_0x0234
        L_0x0231:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0234:
            r8.setClipPath(r7, r5)
            goto L_0x03fa
        L_0x0239:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0248
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x0248:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x03fa
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x03fa
        L_0x0257:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x025e
            goto L_0x0261
        L_0x025e:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0261:
            r8.setMarkerStart(r7, r5)
            goto L_0x03fa
        L_0x0266:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0275
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x0275:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0284
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03fa
        L_0x0284:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            r8.setWidth((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03fa
        L_0x028d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x0294
            goto L_0x029a
        L_0x0294:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x029a:
            r8.setVectorEffect(r7, r2)
            goto L_0x03fa
        L_0x029f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x02a6
            goto L_0x02ac
        L_0x02a6:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x02ac:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x03fa
        L_0x02b1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x02b8
            goto L_0x02bb
        L_0x02b8:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02bb:
            r8.setName(r7, r5)
            goto L_0x03fa
        L_0x02c0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x02c7
            goto L_0x02ca
        L_0x02c7:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02ca:
            r8.setMask(r7, r5)
            goto L_0x03fa
        L_0x02cf:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x02d6
            goto L_0x02d9
        L_0x02d6:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02d9:
            r8.setHref(r7, r5)
            goto L_0x03fa
        L_0x02de:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x03fa
        L_0x02e9:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02f8
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x02f8:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0307
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03fa
        L_0x0307:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            r8.setY((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03fa
        L_0x0310:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x031f
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x031f:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x032e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03fa
        L_0x032e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            r8.setX((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03fa
        L_0x0337:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x033e
            goto L_0x0344
        L_0x033e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0344:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x03fa
        L_0x0349:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x0350
            goto L_0x0356
        L_0x0350:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0356:
            r8.setFillOpacity(r7, r4)
            goto L_0x03fa
        L_0x035b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x0362
            goto L_0x0365
        L_0x0362:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0365:
            r8.setPointerEvents(r7, r5)
            goto L_0x03fa
        L_0x036a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x0371
            goto L_0x0377
        L_0x0371:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0377:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x03fa
        L_0x037c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x0383
            goto L_0x0389
        L_0x0383:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x0389:
            r8.setFillRule(r7, r1)
            goto L_0x03fa
        L_0x038e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x03fa
        L_0x0398:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x039f
            goto L_0x03a2
        L_0x039f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03a2:
            r8.setMarkerMid(r7, r5)
            goto L_0x03fa
        L_0x03a6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            if (r9 != 0) goto L_0x03ad
            goto L_0x03b0
        L_0x03ad:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03b0:
            r8.setMarkerEnd(r7, r5)
            goto L_0x03fa
        L_0x03b4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x03fa
        L_0x03be:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x03fa
        L_0x03c8:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x03d6
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setHeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03fa
        L_0x03d6:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x03e4
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setHeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03fa
        L_0x03e4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGUseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGUseManagerInterface) r8
            r8.setHeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03fa
        L_0x03ec:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x03f1
            goto L_0x03f7
        L_0x03f1:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03f7:
            r8.setOpacity(r7, r4)
        L_0x03fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGUseManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
