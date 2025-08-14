package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGForeignObjectManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGForeignObjectManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x01b0;
                case -1221029593: goto L_0x01a5;
                case -1081239615: goto L_0x019a;
                case -993894751: goto L_0x018f;
                case -933864895: goto L_0x0184;
                case -933857362: goto L_0x0179;
                case -891980232: goto L_0x016e;
                case -734428249: goto L_0x0163;
                case -729118945: goto L_0x0155;
                case -416535885: goto L_0x0147;
                case -293492298: goto L_0x0139;
                case -53677816: goto L_0x012b;
                case -44578051: goto L_0x011d;
                case 120: goto L_0x010e;
                case 121: goto L_0x00ff;
                case 3143043: goto L_0x00f1;
                case 3148879: goto L_0x00e3;
                case 3344108: goto L_0x00d5;
                case 3373707: goto L_0x00c7;
                case 78845486: goto L_0x00b9;
                case 104482996: goto L_0x00aa;
                case 113126854: goto L_0x009b;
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
            goto L_0x01ba
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x01ba
        L_0x0019:
            r3 = 31
            goto L_0x01ba
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x01ba
        L_0x0027:
            r3 = 30
            goto L_0x01ba
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x01ba
        L_0x0035:
            r3 = 29
            goto L_0x01ba
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x01ba
        L_0x0043:
            r3 = 28
            goto L_0x01ba
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x01ba
        L_0x0051:
            r3 = 27
            goto L_0x01ba
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x01ba
        L_0x005f:
            r3 = 26
            goto L_0x01ba
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x01ba
        L_0x006d:
            r3 = 25
            goto L_0x01ba
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x01ba
        L_0x007b:
            r3 = 24
            goto L_0x01ba
        L_0x007f:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x01ba
        L_0x0089:
            r3 = 23
            goto L_0x01ba
        L_0x008d:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x01ba
        L_0x0097:
            r3 = 22
            goto L_0x01ba
        L_0x009b:
            java.lang.String r0 = "width"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x01ba
        L_0x00a6:
            r3 = 21
            goto L_0x01ba
        L_0x00aa:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b5
            goto L_0x01ba
        L_0x00b5:
            r3 = 20
            goto L_0x01ba
        L_0x00b9:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c3
            goto L_0x01ba
        L_0x00c3:
            r3 = 19
            goto L_0x01ba
        L_0x00c7:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d1
            goto L_0x01ba
        L_0x00d1:
            r3 = 18
            goto L_0x01ba
        L_0x00d5:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00df
            goto L_0x01ba
        L_0x00df:
            r3 = 17
            goto L_0x01ba
        L_0x00e3:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ed
            goto L_0x01ba
        L_0x00ed:
            r3 = 16
            goto L_0x01ba
        L_0x00f1:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fb
            goto L_0x01ba
        L_0x00fb:
            r3 = 15
            goto L_0x01ba
        L_0x00ff:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x010a
            goto L_0x01ba
        L_0x010a:
            r3 = 14
            goto L_0x01ba
        L_0x010e:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0119
            goto L_0x01ba
        L_0x0119:
            r3 = 13
            goto L_0x01ba
        L_0x011d:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0127
            goto L_0x01ba
        L_0x0127:
            r3 = 12
            goto L_0x01ba
        L_0x012b:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0135
            goto L_0x01ba
        L_0x0135:
            r3 = 11
            goto L_0x01ba
        L_0x0139:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0143
            goto L_0x01ba
        L_0x0143:
            r3 = 10
            goto L_0x01ba
        L_0x0147:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0151
            goto L_0x01ba
        L_0x0151:
            r3 = 9
            goto L_0x01ba
        L_0x0155:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015f
            goto L_0x01ba
        L_0x015f:
            r3 = 8
            goto L_0x01ba
        L_0x0163:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016c
            goto L_0x01ba
        L_0x016c:
            r3 = 7
            goto L_0x01ba
        L_0x016e:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0177
            goto L_0x01ba
        L_0x0177:
            r3 = 6
            goto L_0x01ba
        L_0x0179:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0182
            goto L_0x01ba
        L_0x0182:
            r3 = 5
            goto L_0x01ba
        L_0x0184:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x018d
            goto L_0x01ba
        L_0x018d:
            r3 = 4
            goto L_0x01ba
        L_0x018f:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0198
            goto L_0x01ba
        L_0x0198:
            r3 = 3
            goto L_0x01ba
        L_0x019a:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a3
            goto L_0x01ba
        L_0x01a3:
            r3 = 2
            goto L_0x01ba
        L_0x01a5:
            java.lang.String r0 = "height"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01ae
            goto L_0x01ba
        L_0x01ae:
            r3 = r1
            goto L_0x01ba
        L_0x01b0:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b9
            goto L_0x01ba
        L_0x01b9:
            r3 = r2
        L_0x01ba:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0452;
                case 1: goto L_0x042e;
                case 2: goto L_0x0424;
                case 3: goto L_0x041a;
                case 4: goto L_0x040c;
                case 5: goto L_0x03fe;
                case 6: goto L_0x03f4;
                case 7: goto L_0x03cd;
                case 8: goto L_0x03bb;
                case 9: goto L_0x03a9;
                case 10: goto L_0x039a;
                case 11: goto L_0x0388;
                case 12: goto L_0x0376;
                case 13: goto L_0x034f;
                case 14: goto L_0x0328;
                case 15: goto L_0x031d;
                case 16: goto L_0x0312;
                case 17: goto L_0x0303;
                case 18: goto L_0x02f4;
                case 19: goto L_0x02e2;
                case 20: goto L_0x02d0;
                case 21: goto L_0x02a9;
                case 22: goto L_0x029a;
                case 23: goto L_0x0273;
                case 24: goto L_0x0255;
                case 25: goto L_0x0246;
                case 26: goto L_0x0234;
                case 27: goto L_0x0222;
                case 28: goto L_0x0213;
                case 29: goto L_0x0201;
                case 30: goto L_0x01ef;
                case 31: goto L_0x01c6;
                default: goto L_0x01c1;
            }
        L_0x01c1:
            super.setProperty(r7, r8, r9)
            goto L_0x0460
        L_0x01c6:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01d5
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x01d5:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01e4
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x01e4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x01ef:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x01f6
            goto L_0x01fc
        L_0x01f6:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01fc:
            r8.setResponsible(r7, r2)
            goto L_0x0460
        L_0x0201:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x0208
            goto L_0x020e
        L_0x0208:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x020e:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0460
        L_0x0213:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x021a
            goto L_0x021d
        L_0x021a:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x021d:
            r8.setDisplay(r7, r5)
            goto L_0x0460
        L_0x0222:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x0229
            goto L_0x022f
        L_0x0229:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x022f:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0460
        L_0x0234:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x023b
            goto L_0x0241
        L_0x023b:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0241:
            r8.setClipRule(r7, r2)
            goto L_0x0460
        L_0x0246:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x024d
            goto L_0x0250
        L_0x024d:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0250:
            r8.setClipPath(r7, r5)
            goto L_0x0460
        L_0x0255:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0264
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x0264:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0460
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0460
        L_0x0273:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0282
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x0282:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0291
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x0291:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0460
        L_0x029a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x02a1
            goto L_0x02a4
        L_0x02a1:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02a4:
            r8.setMarkerStart(r7, r5)
            goto L_0x0460
        L_0x02a9:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02b8
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x02b8:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02c7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x02c7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            r8.setWidth((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0460
        L_0x02d0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x02d7
            goto L_0x02dd
        L_0x02d7:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02dd:
            r8.setVectorEffect(r7, r2)
            goto L_0x0460
        L_0x02e2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x02e9
            goto L_0x02ef
        L_0x02e9:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x02ef:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x0460
        L_0x02f4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x02fb
            goto L_0x02fe
        L_0x02fb:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02fe:
            r8.setName(r7, r5)
            goto L_0x0460
        L_0x0303:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x030a
            goto L_0x030d
        L_0x030a:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x030d:
            r8.setMask(r7, r5)
            goto L_0x0460
        L_0x0312:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x0460
        L_0x031d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0460
        L_0x0328:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0337
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x0337:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0346
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x0346:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            r8.setY((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0460
        L_0x034f:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x035e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x035e:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x036d
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x036d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            r8.setX((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0460
        L_0x0376:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x037d
            goto L_0x0383
        L_0x037d:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0383:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x0460
        L_0x0388:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x038f
            goto L_0x0395
        L_0x038f:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0395:
            r8.setFillOpacity(r7, r4)
            goto L_0x0460
        L_0x039a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x03a1
            goto L_0x03a4
        L_0x03a1:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03a4:
            r8.setPointerEvents(r7, r5)
            goto L_0x0460
        L_0x03a9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x03b0
            goto L_0x03b6
        L_0x03b0:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03b6:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x0460
        L_0x03bb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x03c2
            goto L_0x03c8
        L_0x03c2:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x03c8:
            r8.setFillRule(r7, r1)
            goto L_0x0460
        L_0x03cd:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x03dc
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x03dc:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x03eb
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x03eb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0460
        L_0x03f4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0460
        L_0x03fe:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x0405
            goto L_0x0408
        L_0x0405:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0408:
            r8.setMarkerMid(r7, r5)
            goto L_0x0460
        L_0x040c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            if (r9 != 0) goto L_0x0413
            goto L_0x0416
        L_0x0413:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0416:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0460
        L_0x041a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0460
        L_0x0424:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0460
        L_0x042e:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x043c
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setHeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0460
        L_0x043c:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x044a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setHeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0460
        L_0x044a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGForeignObjectManagerInterface) r8
            r8.setHeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0460
        L_0x0452:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x0457
            goto L_0x045d
        L_0x0457:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x045d:
            r8.setOpacity(r7, r4)
        L_0x0460:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGForeignObjectManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
