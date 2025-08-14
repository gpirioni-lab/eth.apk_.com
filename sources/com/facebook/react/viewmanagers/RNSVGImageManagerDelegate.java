package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGImageManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGImageManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x01b0;
                case -1221029593: goto L_0x01a5;
                case -1081239615: goto L_0x019a;
                case -993894751: goto L_0x018f;
                case -933864895: goto L_0x0184;
                case -933857362: goto L_0x0179;
                case -891980232: goto L_0x016e;
                case -729118945: goto L_0x0163;
                case -416535885: goto L_0x0155;
                case -293492298: goto L_0x0147;
                case -53677816: goto L_0x0139;
                case -44578051: goto L_0x012b;
                case 120: goto L_0x011c;
                case 121: goto L_0x010d;
                case 114148: goto L_0x00ff;
                case 3143043: goto L_0x00f1;
                case 3344108: goto L_0x00e3;
                case 3373707: goto L_0x00d5;
                case 78845486: goto L_0x00c7;
                case 92903173: goto L_0x00b9;
                case 104482996: goto L_0x00aa;
                case 113126854: goto L_0x009b;
                case 217109576: goto L_0x008d;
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
            java.lang.String r0 = "meetOrSlice"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x01ba
        L_0x0027:
            r3 = 30
            goto L_0x01ba
        L_0x002b:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x01ba
        L_0x0035:
            r3 = 29
            goto L_0x01ba
        L_0x0039:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x01ba
        L_0x0043:
            r3 = 28
            goto L_0x01ba
        L_0x0047:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x01ba
        L_0x0051:
            r3 = 27
            goto L_0x01ba
        L_0x0055:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x01ba
        L_0x005f:
            r3 = 26
            goto L_0x01ba
        L_0x0063:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x01ba
        L_0x006d:
            r3 = 25
            goto L_0x01ba
        L_0x0071:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x01ba
        L_0x007b:
            r3 = 24
            goto L_0x01ba
        L_0x007f:
            java.lang.String r0 = "strokeDasharray"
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
            java.lang.String r0 = "align"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c3
            goto L_0x01ba
        L_0x00c3:
            r3 = 19
            goto L_0x01ba
        L_0x00c7:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d1
            goto L_0x01ba
        L_0x00d1:
            r3 = 18
            goto L_0x01ba
        L_0x00d5:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00df
            goto L_0x01ba
        L_0x00df:
            r3 = 17
            goto L_0x01ba
        L_0x00e3:
            java.lang.String r0 = "mask"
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
            java.lang.String r0 = "src"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0109
            goto L_0x01ba
        L_0x0109:
            r3 = 14
            goto L_0x01ba
        L_0x010d:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0118
            goto L_0x01ba
        L_0x0118:
            r3 = 13
            goto L_0x01ba
        L_0x011c:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0127
            goto L_0x01ba
        L_0x0127:
            r3 = 12
            goto L_0x01ba
        L_0x012b:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0135
            goto L_0x01ba
        L_0x0135:
            r3 = 11
            goto L_0x01ba
        L_0x0139:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0143
            goto L_0x01ba
        L_0x0143:
            r3 = 10
            goto L_0x01ba
        L_0x0147:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0151
            goto L_0x01ba
        L_0x0151:
            r3 = 9
            goto L_0x01ba
        L_0x0155:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015f
            goto L_0x01ba
        L_0x015f:
            r3 = 8
            goto L_0x01ba
        L_0x0163:
            java.lang.String r0 = "fillRule"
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
                case 0: goto L_0x0425;
                case 1: goto L_0x0401;
                case 2: goto L_0x03f7;
                case 3: goto L_0x03ed;
                case 4: goto L_0x03df;
                case 5: goto L_0x03d1;
                case 6: goto L_0x03c7;
                case 7: goto L_0x03b5;
                case 8: goto L_0x03a3;
                case 9: goto L_0x0394;
                case 10: goto L_0x0382;
                case 11: goto L_0x0370;
                case 12: goto L_0x0349;
                case 13: goto L_0x0322;
                case 14: goto L_0x0317;
                case 15: goto L_0x030c;
                case 16: goto L_0x02fd;
                case 17: goto L_0x02ee;
                case 18: goto L_0x02dc;
                case 19: goto L_0x02cd;
                case 20: goto L_0x02bb;
                case 21: goto L_0x0294;
                case 22: goto L_0x0285;
                case 23: goto L_0x0267;
                case 24: goto L_0x0258;
                case 25: goto L_0x0246;
                case 26: goto L_0x0234;
                case 27: goto L_0x0225;
                case 28: goto L_0x0213;
                case 29: goto L_0x0201;
                case 30: goto L_0x01ef;
                case 31: goto L_0x01c6;
                default: goto L_0x01c1;
            }
        L_0x01c1:
            super.setProperty(r7, r8, r9)
            goto L_0x0433
        L_0x01c6:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01d5
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x01d5:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01e4
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0433
        L_0x01e4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x01ef:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x01f6
            goto L_0x01fc
        L_0x01f6:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01fc:
            r8.setMeetOrSlice(r7, r2)
            goto L_0x0433
        L_0x0201:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x0208
            goto L_0x020e
        L_0x0208:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x020e:
            r8.setResponsible(r7, r2)
            goto L_0x0433
        L_0x0213:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x021a
            goto L_0x0220
        L_0x021a:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0220:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0433
        L_0x0225:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x022c
            goto L_0x022f
        L_0x022c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x022f:
            r8.setDisplay(r7, r5)
            goto L_0x0433
        L_0x0234:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x023b
            goto L_0x0241
        L_0x023b:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0241:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0433
        L_0x0246:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x024d
            goto L_0x0253
        L_0x024d:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0253:
            r8.setClipRule(r7, r2)
            goto L_0x0433
        L_0x0258:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x025f
            goto L_0x0262
        L_0x025f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0262:
            r8.setClipPath(r7, r5)
            goto L_0x0433
        L_0x0267:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0276
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x0276:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0433
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0433
        L_0x0285:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x028c
            goto L_0x028f
        L_0x028c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x028f:
            r8.setMarkerStart(r7, r5)
            goto L_0x0433
        L_0x0294:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02a3
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x02a3:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02b2
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0433
        L_0x02b2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            r8.setWidth((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0433
        L_0x02bb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x02c2
            goto L_0x02c8
        L_0x02c2:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02c8:
            r8.setVectorEffect(r7, r2)
            goto L_0x0433
        L_0x02cd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x02d4
            goto L_0x02d7
        L_0x02d4:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02d7:
            r8.setAlign(r7, r5)
            goto L_0x0433
        L_0x02dc:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x02e3
            goto L_0x02e9
        L_0x02e3:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x02e9:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x0433
        L_0x02ee:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x02f5
            goto L_0x02f8
        L_0x02f5:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02f8:
            r8.setName(r7, r5)
            goto L_0x0433
        L_0x02fd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x0304
            goto L_0x0307
        L_0x0304:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0307:
            r8.setMask(r7, r5)
            goto L_0x0433
        L_0x030c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0433
        L_0x0317:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setSrc(r7, r9)
            goto L_0x0433
        L_0x0322:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0331
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setY((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x0331:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0340
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setY((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0433
        L_0x0340:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            r8.setY((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0433
        L_0x0349:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0358
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setX((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x0358:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0367
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setX((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0433
        L_0x0367:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            r8.setX((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0433
        L_0x0370:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x0377
            goto L_0x037d
        L_0x0377:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x037d:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x0433
        L_0x0382:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x0389
            goto L_0x038f
        L_0x0389:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x038f:
            r8.setFillOpacity(r7, r4)
            goto L_0x0433
        L_0x0394:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x039b
            goto L_0x039e
        L_0x039b:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x039e:
            r8.setPointerEvents(r7, r5)
            goto L_0x0433
        L_0x03a3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x03aa
            goto L_0x03b0
        L_0x03aa:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03b0:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x0433
        L_0x03b5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x03bc
            goto L_0x03c2
        L_0x03bc:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x03c2:
            r8.setFillRule(r7, r1)
            goto L_0x0433
        L_0x03c7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0433
        L_0x03d1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x03d8
            goto L_0x03db
        L_0x03d8:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03db:
            r8.setMarkerMid(r7, r5)
            goto L_0x0433
        L_0x03df:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            if (r9 != 0) goto L_0x03e6
            goto L_0x03e9
        L_0x03e6:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03e9:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0433
        L_0x03ed:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0433
        L_0x03f7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0433
        L_0x0401:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x040f
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setHeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0433
        L_0x040f:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x041d
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setHeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0433
        L_0x041d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGImageManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGImageManagerInterface) r8
            r8.setHeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0433
        L_0x0425:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x042a
            goto L_0x0430
        L_0x042a:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0430:
            r8.setOpacity(r7, r4)
        L_0x0433:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGImageManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
