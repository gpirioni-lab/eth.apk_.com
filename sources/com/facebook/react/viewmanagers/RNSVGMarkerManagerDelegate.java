package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGMarkerManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGMarkerManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1567958285: goto L_0x021e;
                case -1267206133: goto L_0x0213;
                case -1081239615: goto L_0x0208;
                case -1008621499: goto L_0x01fd;
                case -993894751: goto L_0x01f2;
                case -933864895: goto L_0x01e7;
                case -933857362: goto L_0x01dc;
                case -891980232: goto L_0x01d1;
                case -734428249: goto L_0x01c3;
                case -729118945: goto L_0x01b5;
                case -416535885: goto L_0x01a7;
                case -293492298: goto L_0x0199;
                case -53677816: goto L_0x018b;
                case -44578051: goto L_0x017d;
                case 3143043: goto L_0x016f;
                case 3148879: goto L_0x0161;
                case 3344108: goto L_0x0153;
                case 3351622: goto L_0x0145;
                case 3351623: goto L_0x0137;
                case 3373707: goto L_0x0129;
                case 3496485: goto L_0x011b;
                case 3496486: goto L_0x010d;
                case 78845486: goto L_0x00ff;
                case 92903173: goto L_0x00f1;
                case 104482996: goto L_0x00e2;
                case 217109576: goto L_0x00d4;
                case 218785621: goto L_0x00c6;
                case 220478892: goto L_0x00b8;
                case 240482938: goto L_0x00a9;
                case 365601008: goto L_0x009b;
                case 401643183: goto L_0x008d;
                case 917656469: goto L_0x007f;
                case 917735020: goto L_0x0071;
                case 1027575302: goto L_0x0063;
                case 1671764162: goto L_0x0055;
                case 1790285174: goto L_0x0047;
                case 1847674614: goto L_0x0039;
                case 1908075304: goto L_0x002b;
                case 1924065902: goto L_0x001d;
                case 2106883585: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0229
        L_0x000f:
            java.lang.String r0 = "markerHeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x0229
        L_0x0019:
            r3 = 39
            goto L_0x0229
        L_0x001d:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x0229
        L_0x0027:
            r3 = 38
            goto L_0x0229
        L_0x002b:
            java.lang.String r0 = "meetOrSlice"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x0229
        L_0x0035:
            r3 = 37
            goto L_0x0229
        L_0x0039:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x0229
        L_0x0043:
            r3 = 36
            goto L_0x0229
        L_0x0047:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x0229
        L_0x0051:
            r3 = 35
            goto L_0x0229
        L_0x0055:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x0229
        L_0x005f:
            r3 = 34
            goto L_0x0229
        L_0x0063:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x0229
        L_0x006d:
            r3 = 33
            goto L_0x0229
        L_0x0071:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x0229
        L_0x007b:
            r3 = 32
            goto L_0x0229
        L_0x007f:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x0229
        L_0x0089:
            r3 = 31
            goto L_0x0229
        L_0x008d:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x0229
        L_0x0097:
            r3 = 30
            goto L_0x0229
        L_0x009b:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a5
            goto L_0x0229
        L_0x00a5:
            r3 = 29
            goto L_0x0229
        L_0x00a9:
            java.lang.String r0 = "vbWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x0229
        L_0x00b4:
            r3 = 28
            goto L_0x0229
        L_0x00b8:
            java.lang.String r0 = "markerWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x0229
        L_0x00c2:
            r3 = 27
            goto L_0x0229
        L_0x00c6:
            java.lang.String r0 = "markerUnits"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x0229
        L_0x00d0:
            r3 = 26
            goto L_0x0229
        L_0x00d4:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x0229
        L_0x00de:
            r3 = 25
            goto L_0x0229
        L_0x00e2:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ed
            goto L_0x0229
        L_0x00ed:
            r3 = 24
            goto L_0x0229
        L_0x00f1:
            java.lang.String r0 = "align"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fb
            goto L_0x0229
        L_0x00fb:
            r3 = 23
            goto L_0x0229
        L_0x00ff:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0109
            goto L_0x0229
        L_0x0109:
            r3 = 22
            goto L_0x0229
        L_0x010d:
            java.lang.String r0 = "refY"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0117
            goto L_0x0229
        L_0x0117:
            r3 = 21
            goto L_0x0229
        L_0x011b:
            java.lang.String r0 = "refX"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0125
            goto L_0x0229
        L_0x0125:
            r3 = 20
            goto L_0x0229
        L_0x0129:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0133
            goto L_0x0229
        L_0x0133:
            r3 = 19
            goto L_0x0229
        L_0x0137:
            java.lang.String r0 = "minY"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0141
            goto L_0x0229
        L_0x0141:
            r3 = 18
            goto L_0x0229
        L_0x0145:
            java.lang.String r0 = "minX"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014f
            goto L_0x0229
        L_0x014f:
            r3 = 17
            goto L_0x0229
        L_0x0153:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015d
            goto L_0x0229
        L_0x015d:
            r3 = 16
            goto L_0x0229
        L_0x0161:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016b
            goto L_0x0229
        L_0x016b:
            r3 = 15
            goto L_0x0229
        L_0x016f:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0179
            goto L_0x0229
        L_0x0179:
            r3 = 14
            goto L_0x0229
        L_0x017d:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0187
            goto L_0x0229
        L_0x0187:
            r3 = 13
            goto L_0x0229
        L_0x018b:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0195
            goto L_0x0229
        L_0x0195:
            r3 = 12
            goto L_0x0229
        L_0x0199:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a3
            goto L_0x0229
        L_0x01a3:
            r3 = 11
            goto L_0x0229
        L_0x01a7:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b1
            goto L_0x0229
        L_0x01b1:
            r3 = 10
            goto L_0x0229
        L_0x01b5:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01bf
            goto L_0x0229
        L_0x01bf:
            r3 = 9
            goto L_0x0229
        L_0x01c3:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01cd
            goto L_0x0229
        L_0x01cd:
            r3 = 8
            goto L_0x0229
        L_0x01d1:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01da
            goto L_0x0229
        L_0x01da:
            r3 = 7
            goto L_0x0229
        L_0x01dc:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01e5
            goto L_0x0229
        L_0x01e5:
            r3 = 6
            goto L_0x0229
        L_0x01e7:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01f0
            goto L_0x0229
        L_0x01f0:
            r3 = 5
            goto L_0x0229
        L_0x01f2:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01fb
            goto L_0x0229
        L_0x01fb:
            r3 = 4
            goto L_0x0229
        L_0x01fd:
            java.lang.String r0 = "orient"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0206
            goto L_0x0229
        L_0x0206:
            r3 = 3
            goto L_0x0229
        L_0x0208:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0211
            goto L_0x0229
        L_0x0211:
            r3 = 2
            goto L_0x0229
        L_0x0213:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x021c
            goto L_0x0229
        L_0x021c:
            r3 = r1
            goto L_0x0229
        L_0x021e:
            java.lang.String r0 = "vbHeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0228
            goto L_0x0229
        L_0x0228:
            r3 = r2
        L_0x0229:
            r0 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0547;
                case 1: goto L_0x0538;
                case 2: goto L_0x052e;
                case 3: goto L_0x0520;
                case 4: goto L_0x0516;
                case 5: goto L_0x0508;
                case 6: goto L_0x04fa;
                case 7: goto L_0x04f0;
                case 8: goto L_0x04c9;
                case 9: goto L_0x04b7;
                case 10: goto L_0x04a5;
                case 11: goto L_0x0496;
                case 12: goto L_0x0484;
                case 13: goto L_0x0472;
                case 14: goto L_0x0467;
                case 15: goto L_0x045c;
                case 16: goto L_0x044d;
                case 17: goto L_0x043b;
                case 18: goto L_0x0429;
                case 19: goto L_0x041a;
                case 20: goto L_0x03f3;
                case 21: goto L_0x03cc;
                case 22: goto L_0x03ba;
                case 23: goto L_0x03ab;
                case 24: goto L_0x0399;
                case 25: goto L_0x038a;
                case 26: goto L_0x037b;
                case 27: goto L_0x0354;
                case 28: goto L_0x0342;
                case 29: goto L_0x031b;
                case 30: goto L_0x02fd;
                case 31: goto L_0x02ee;
                case 32: goto L_0x02dc;
                case 33: goto L_0x02ca;
                case 34: goto L_0x02bb;
                case 35: goto L_0x02a9;
                case 36: goto L_0x0297;
                case 37: goto L_0x0285;
                case 38: goto L_0x025c;
                case 39: goto L_0x0235;
                default: goto L_0x0230;
            }
        L_0x0230:
            super.setProperty(r7, r8, r9)
            goto L_0x0557
        L_0x0235:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0244
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setMarkerHeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x0244:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0253
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setMarkerHeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x0253:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            r8.setMarkerHeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0557
        L_0x025c:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x026b
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x026b:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x027a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x027a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x0285:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x028c
            goto L_0x0292
        L_0x028c:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0292:
            r8.setMeetOrSlice(r7, r2)
            goto L_0x0557
        L_0x0297:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x029e
            goto L_0x02a4
        L_0x029e:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x02a4:
            r8.setResponsible(r7, r2)
            goto L_0x0557
        L_0x02a9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x02b0
            goto L_0x02b6
        L_0x02b0:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02b6:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0557
        L_0x02bb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x02c2
            goto L_0x02c5
        L_0x02c2:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02c5:
            r8.setDisplay(r7, r5)
            goto L_0x0557
        L_0x02ca:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x02d1
            goto L_0x02d7
        L_0x02d1:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02d7:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0557
        L_0x02dc:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x02e3
            goto L_0x02e9
        L_0x02e3:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02e9:
            r8.setClipRule(r7, r2)
            goto L_0x0557
        L_0x02ee:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x02f5
            goto L_0x02f8
        L_0x02f5:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02f8:
            r8.setClipPath(r7, r5)
            goto L_0x0557
        L_0x02fd:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x030c
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x030c:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0557
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0557
        L_0x031b:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x032a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x032a:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0339
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x0339:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0557
        L_0x0342:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0349
            goto L_0x034f
        L_0x0349:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x034f:
            r8.setVbWidth(r7, r4)
            goto L_0x0557
        L_0x0354:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0363
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setMarkerWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x0363:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0372
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setMarkerWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x0372:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            r8.setMarkerWidth((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0557
        L_0x037b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0382
            goto L_0x0385
        L_0x0382:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0385:
            r8.setMarkerUnits(r7, r5)
            goto L_0x0557
        L_0x038a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0391
            goto L_0x0394
        L_0x0391:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0394:
            r8.setMarkerStart(r7, r5)
            goto L_0x0557
        L_0x0399:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x03a0
            goto L_0x03a6
        L_0x03a0:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x03a6:
            r8.setVectorEffect(r7, r2)
            goto L_0x0557
        L_0x03ab:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x03b2
            goto L_0x03b5
        L_0x03b2:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03b5:
            r8.setAlign(r7, r5)
            goto L_0x0557
        L_0x03ba:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x03c1
            goto L_0x03c7
        L_0x03c1:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03c7:
            r8.setStrokeMiterlimit(r7, r4)
            goto L_0x0557
        L_0x03cc:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x03db
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setRefY((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x03db:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x03ea
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setRefY((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x03ea:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            r8.setRefY((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0557
        L_0x03f3:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0402
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setRefX((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x0402:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0411
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setRefX((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x0411:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            r8.setRefX((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0557
        L_0x041a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0421
            goto L_0x0424
        L_0x0421:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0424:
            r8.setName(r7, r5)
            goto L_0x0557
        L_0x0429:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0430
            goto L_0x0436
        L_0x0430:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0436:
            r8.setMinY(r7, r4)
            goto L_0x0557
        L_0x043b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0442
            goto L_0x0448
        L_0x0442:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0448:
            r8.setMinX(r7, r4)
            goto L_0x0557
        L_0x044d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0454
            goto L_0x0457
        L_0x0454:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0457:
            r8.setMask(r7, r5)
            goto L_0x0557
        L_0x045c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x0557
        L_0x0467:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0557
        L_0x0472:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0479
            goto L_0x047f
        L_0x0479:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x047f:
            r8.setStrokeDashoffset(r7, r4)
            goto L_0x0557
        L_0x0484:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x048b
            goto L_0x0491
        L_0x048b:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0491:
            r8.setFillOpacity(r7, r0)
            goto L_0x0557
        L_0x0496:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x049d
            goto L_0x04a0
        L_0x049d:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04a0:
            r8.setPointerEvents(r7, r5)
            goto L_0x0557
        L_0x04a5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x04ac
            goto L_0x04b2
        L_0x04ac:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x04b2:
            r8.setStrokeOpacity(r7, r0)
            goto L_0x0557
        L_0x04b7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x04be
            goto L_0x04c4
        L_0x04be:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x04c4:
            r8.setFillRule(r7, r1)
            goto L_0x0557
        L_0x04c9:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x04d8
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0557
        L_0x04d8:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x04e7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0557
        L_0x04e7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0557
        L_0x04f0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0557
        L_0x04fa:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0501
            goto L_0x0504
        L_0x0501:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0504:
            r8.setMarkerMid(r7, r5)
            goto L_0x0557
        L_0x0508:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x050f
            goto L_0x0512
        L_0x050f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0512:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0557
        L_0x0516:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0557
        L_0x0520:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x0527
            goto L_0x052a
        L_0x0527:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x052a:
            r8.setOrient(r7, r5)
            goto L_0x0557
        L_0x052e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0557
        L_0x0538:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x053d
            goto L_0x0543
        L_0x053d:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0543:
            r8.setOpacity(r7, r0)
            goto L_0x0557
        L_0x0547:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGMarkerManagerInterface) r8
            if (r9 != 0) goto L_0x054e
            goto L_0x0554
        L_0x054e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0554:
            r8.setVbHeight(r7, r4)
        L_0x0557:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGMarkerManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
