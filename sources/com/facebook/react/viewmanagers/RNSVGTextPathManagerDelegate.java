package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGTextPathManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGTextPathManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -2012158909: goto L_0x0266;
                case -1993948267: goto L_0x025b;
                case -1603134955: goto L_0x0250;
                case -1267206133: goto L_0x0245;
                case -1171891896: goto L_0x023a;
                case -1139902161: goto L_0x022e;
                case -1081239615: goto L_0x0223;
                case -1077554975: goto L_0x0218;
                case -993894751: goto L_0x020a;
                case -933864895: goto L_0x01fc;
                case -933857362: goto L_0x01ee;
                case -925180581: goto L_0x01e0;
                case -891980232: goto L_0x01d2;
                case -734428249: goto L_0x01c4;
                case -729118945: goto L_0x01b6;
                case -416535885: goto L_0x01a8;
                case -293492298: goto L_0x019a;
                case -53677816: goto L_0x018c;
                case -44578051: goto L_0x017e;
                case 120: goto L_0x016f;
                case 121: goto L_0x0160;
                case 3220: goto L_0x0152;
                case 3221: goto L_0x0144;
                case 3143043: goto L_0x0136;
                case 3148879: goto L_0x0128;
                case 3211051: goto L_0x011a;
                case 3344108: goto L_0x010c;
                case 3373707: goto L_0x00fe;
                case 3530071: goto L_0x00f0;
                case 78845486: goto L_0x00e2;
                case 104482996: goto L_0x00d3;
                case 217109576: goto L_0x00c5;
                case 275888445: goto L_0x00b7;
                case 365601008: goto L_0x00a9;
                case 401643183: goto L_0x009b;
                case 778043962: goto L_0x008d;
                case 917656469: goto L_0x007f;
                case 917735020: goto L_0x0071;
                case 1027575302: goto L_0x0063;
                case 1054434908: goto L_0x0055;
                case 1637488243: goto L_0x0047;
                case 1671764162: goto L_0x0039;
                case 1790285174: goto L_0x002b;
                case 1847674614: goto L_0x001d;
                case 1924065902: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0270
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x0270
        L_0x0019:
            r3 = 44
            goto L_0x0270
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x0270
        L_0x0027:
            r3 = 43
            goto L_0x0270
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x0270
        L_0x0035:
            r3 = 42
            goto L_0x0270
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x0270
        L_0x0043:
            r3 = 41
            goto L_0x0270
        L_0x0047:
            java.lang.String r0 = "textLength"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x0270
        L_0x0051:
            r3 = 40
            goto L_0x0270
        L_0x0055:
            java.lang.String r0 = "midLine"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x0270
        L_0x005f:
            r3 = 39
            goto L_0x0270
        L_0x0063:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x0270
        L_0x006d:
            r3 = 38
            goto L_0x0270
        L_0x0071:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x0270
        L_0x007b:
            r3 = 37
            goto L_0x0270
        L_0x007f:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x0270
        L_0x0089:
            r3 = 36
            goto L_0x0270
        L_0x008d:
            java.lang.String r0 = "inlineSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x0270
        L_0x0097:
            r3 = 35
            goto L_0x0270
        L_0x009b:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a5
            goto L_0x0270
        L_0x00a5:
            r3 = 34
            goto L_0x0270
        L_0x00a9:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b3
            goto L_0x0270
        L_0x00b3:
            r3 = 33
            goto L_0x0270
        L_0x00b7:
            java.lang.String r0 = "baselineShift"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c1
            goto L_0x0270
        L_0x00c1:
            r3 = 32
            goto L_0x0270
        L_0x00c5:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00cf
            goto L_0x0270
        L_0x00cf:
            r3 = 31
            goto L_0x0270
        L_0x00d3:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x0270
        L_0x00de:
            r3 = 30
            goto L_0x0270
        L_0x00e2:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x0270
        L_0x00ec:
            r3 = 29
            goto L_0x0270
        L_0x00f0:
            java.lang.String r0 = "side"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x0270
        L_0x00fa:
            r3 = 28
            goto L_0x0270
        L_0x00fe:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x0270
        L_0x0108:
            r3 = 27
            goto L_0x0270
        L_0x010c:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0116
            goto L_0x0270
        L_0x0116:
            r3 = 26
            goto L_0x0270
        L_0x011a:
            java.lang.String r0 = "href"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0124
            goto L_0x0270
        L_0x0124:
            r3 = 25
            goto L_0x0270
        L_0x0128:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0132
            goto L_0x0270
        L_0x0132:
            r3 = 24
            goto L_0x0270
        L_0x0136:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0140
            goto L_0x0270
        L_0x0140:
            r3 = 23
            goto L_0x0270
        L_0x0144:
            java.lang.String r0 = "dy"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014e
            goto L_0x0270
        L_0x014e:
            r3 = 22
            goto L_0x0270
        L_0x0152:
            java.lang.String r0 = "dx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015c
            goto L_0x0270
        L_0x015c:
            r3 = 21
            goto L_0x0270
        L_0x0160:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016b
            goto L_0x0270
        L_0x016b:
            r3 = 20
            goto L_0x0270
        L_0x016f:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017a
            goto L_0x0270
        L_0x017a:
            r3 = 19
            goto L_0x0270
        L_0x017e:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0188
            goto L_0x0270
        L_0x0188:
            r3 = 18
            goto L_0x0270
        L_0x018c:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0196
            goto L_0x0270
        L_0x0196:
            r3 = 17
            goto L_0x0270
        L_0x019a:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a4
            goto L_0x0270
        L_0x01a4:
            r3 = 16
            goto L_0x0270
        L_0x01a8:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b2
            goto L_0x0270
        L_0x01b2:
            r3 = 15
            goto L_0x0270
        L_0x01b6:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01c0
            goto L_0x0270
        L_0x01c0:
            r3 = 14
            goto L_0x0270
        L_0x01c4:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01ce
            goto L_0x0270
        L_0x01ce:
            r3 = 13
            goto L_0x0270
        L_0x01d2:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01dc
            goto L_0x0270
        L_0x01dc:
            r3 = 12
            goto L_0x0270
        L_0x01e0:
            java.lang.String r0 = "rotate"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01ea
            goto L_0x0270
        L_0x01ea:
            r3 = 11
            goto L_0x0270
        L_0x01ee:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01f8
            goto L_0x0270
        L_0x01f8:
            r3 = 10
            goto L_0x0270
        L_0x01fc:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0206
            goto L_0x0270
        L_0x0206:
            r3 = 9
            goto L_0x0270
        L_0x020a:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0214
            goto L_0x0270
        L_0x0214:
            r3 = 8
            goto L_0x0270
        L_0x0218:
            java.lang.String r0 = "method"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0221
            goto L_0x0270
        L_0x0221:
            r3 = 7
            goto L_0x0270
        L_0x0223:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x022c
            goto L_0x0270
        L_0x022c:
            r3 = 6
            goto L_0x0270
        L_0x022e:
            java.lang.String r0 = "verticalAlign"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0238
            goto L_0x0270
        L_0x0238:
            r3 = 5
            goto L_0x0270
        L_0x023a:
            java.lang.String r0 = "alignmentBaseline"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0243
            goto L_0x0270
        L_0x0243:
            r3 = 4
            goto L_0x0270
        L_0x0245:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x024e
            goto L_0x0270
        L_0x024e:
            r3 = 3
            goto L_0x0270
        L_0x0250:
            java.lang.String r0 = "lengthAdjust"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0259
            goto L_0x0270
        L_0x0259:
            r3 = 2
            goto L_0x0270
        L_0x025b:
            java.lang.String r0 = "startOffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0264
            goto L_0x0270
        L_0x0264:
            r3 = r1
            goto L_0x0270
        L_0x0266:
            java.lang.String r0 = "spacing"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x026f
            goto L_0x0270
        L_0x026f:
            r3 = r2
        L_0x0270:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x05b9;
                case 1: goto L_0x0595;
                case 2: goto L_0x0587;
                case 3: goto L_0x0578;
                case 4: goto L_0x056a;
                case 5: goto L_0x055c;
                case 6: goto L_0x0551;
                case 7: goto L_0x0542;
                case 8: goto L_0x0537;
                case 9: goto L_0x0528;
                case 10: goto L_0x0519;
                case 11: goto L_0x050e;
                case 12: goto L_0x0503;
                case 13: goto L_0x04dc;
                case 14: goto L_0x04ca;
                case 15: goto L_0x04b8;
                case 16: goto L_0x04a9;
                case 17: goto L_0x0497;
                case 18: goto L_0x0485;
                case 19: goto L_0x047a;
                case 20: goto L_0x046f;
                case 21: goto L_0x0464;
                case 22: goto L_0x0459;
                case 23: goto L_0x044e;
                case 24: goto L_0x0443;
                case 25: goto L_0x0434;
                case 26: goto L_0x0425;
                case 27: goto L_0x0416;
                case 28: goto L_0x0407;
                case 29: goto L_0x03f5;
                case 30: goto L_0x03e3;
                case 31: goto L_0x03d4;
                case 32: goto L_0x03ad;
                case 33: goto L_0x0386;
                case 34: goto L_0x0368;
                case 35: goto L_0x0341;
                case 36: goto L_0x0332;
                case 37: goto L_0x0320;
                case 38: goto L_0x030e;
                case 39: goto L_0x02ff;
                case 40: goto L_0x02d8;
                case 41: goto L_0x02c9;
                case 42: goto L_0x02b7;
                case 43: goto L_0x02a5;
                case 44: goto L_0x027c;
                default: goto L_0x0277;
            }
        L_0x0277:
            super.setProperty(r7, r8, r9)
            goto L_0x05c6
        L_0x027c:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x028b
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x028b:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x029a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x029a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x02a5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x02ac
            goto L_0x02b2
        L_0x02ac:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x02b2:
            r8.setResponsible(r7, r2)
            goto L_0x05c6
        L_0x02b7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x02be
            goto L_0x02c4
        L_0x02be:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02c4:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x05c6
        L_0x02c9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x02d0
            goto L_0x02d3
        L_0x02d0:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02d3:
            r8.setDisplay(r7, r5)
            goto L_0x05c6
        L_0x02d8:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02e7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setTextLength((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x02e7:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02f6
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setTextLength((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x02f6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            r8.setTextLength((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x05c6
        L_0x02ff:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0306
            goto L_0x0309
        L_0x0306:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0309:
            r8.setMidLine(r7, r5)
            goto L_0x05c6
        L_0x030e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0315
            goto L_0x031b
        L_0x0315:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x031b:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x05c6
        L_0x0320:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0327
            goto L_0x032d
        L_0x0327:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x032d:
            r8.setClipRule(r7, r2)
            goto L_0x05c6
        L_0x0332:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0339
            goto L_0x033c
        L_0x0339:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x033c:
            r8.setClipPath(r7, r5)
            goto L_0x05c6
        L_0x0341:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0350
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setInlineSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x0350:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x035f
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setInlineSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x035f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            r8.setInlineSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x05c6
        L_0x0368:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0377
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x0377:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x05c6
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x05c6
        L_0x0386:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0395
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x0395:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x03a4
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x03a4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x05c6
        L_0x03ad:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x03bc
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setBaselineShift((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x03bc:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x03cb
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setBaselineShift((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x03cb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            r8.setBaselineShift((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x05c6
        L_0x03d4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x03db
            goto L_0x03de
        L_0x03db:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03de:
            r8.setMarkerStart(r7, r5)
            goto L_0x05c6
        L_0x03e3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x03ea
            goto L_0x03f0
        L_0x03ea:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x03f0:
            r8.setVectorEffect(r7, r2)
            goto L_0x05c6
        L_0x03f5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x03fc
            goto L_0x0402
        L_0x03fc:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0402:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x05c6
        L_0x0407:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x040e
            goto L_0x0411
        L_0x040e:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0411:
            r8.setSide(r7, r5)
            goto L_0x05c6
        L_0x0416:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x041d
            goto L_0x0420
        L_0x041d:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0420:
            r8.setName(r7, r5)
            goto L_0x05c6
        L_0x0425:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x042c
            goto L_0x042f
        L_0x042c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x042f:
            r8.setMask(r7, r5)
            goto L_0x05c6
        L_0x0434:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x043b
            goto L_0x043e
        L_0x043b:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x043e:
            r8.setHref(r7, r5)
            goto L_0x05c6
        L_0x0443:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x05c6
        L_0x044e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x05c6
        L_0x0459:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setDy(r7, r9)
            goto L_0x05c6
        L_0x0464:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setDx(r7, r9)
            goto L_0x05c6
        L_0x046f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setY(r7, r9)
            goto L_0x05c6
        L_0x047a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setX(r7, r9)
            goto L_0x05c6
        L_0x0485:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x048c
            goto L_0x0492
        L_0x048c:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0492:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x05c6
        L_0x0497:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x049e
            goto L_0x04a4
        L_0x049e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x04a4:
            r8.setFillOpacity(r7, r4)
            goto L_0x05c6
        L_0x04a9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x04b0
            goto L_0x04b3
        L_0x04b0:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04b3:
            r8.setPointerEvents(r7, r5)
            goto L_0x05c6
        L_0x04b8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x04bf
            goto L_0x04c5
        L_0x04bf:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x04c5:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x05c6
        L_0x04ca:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x04d1
            goto L_0x04d7
        L_0x04d1:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x04d7:
            r8.setFillRule(r7, r1)
            goto L_0x05c6
        L_0x04dc:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x04eb
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x04eb:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x04fa
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x04fa:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x05c6
        L_0x0503:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x05c6
        L_0x050e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setRotate(r7, r9)
            goto L_0x05c6
        L_0x0519:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0520
            goto L_0x0523
        L_0x0520:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0523:
            r8.setMarkerMid(r7, r5)
            goto L_0x05c6
        L_0x0528:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x052f
            goto L_0x0532
        L_0x052f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0532:
            r8.setMarkerEnd(r7, r5)
            goto L_0x05c6
        L_0x0537:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x05c6
        L_0x0542:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0549
            goto L_0x054c
        L_0x0549:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x054c:
            r8.setMethod(r7, r5)
            goto L_0x05c6
        L_0x0551:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x05c6
        L_0x055c:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0563
            goto L_0x0566
        L_0x0563:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0566:
            r8.setVerticalAlign(r7, r5)
            goto L_0x05c6
        L_0x056a:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x0571
            goto L_0x0574
        L_0x0571:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0574:
            r8.setAlignmentBaseline(r7, r5)
            goto L_0x05c6
        L_0x0578:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x057d
            goto L_0x0583
        L_0x057d:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0583:
            r8.setOpacity(r7, r4)
            goto L_0x05c6
        L_0x0587:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x058e
            goto L_0x0591
        L_0x058e:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0591:
            r8.setLengthAdjust(r7, r5)
            goto L_0x05c6
        L_0x0595:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x05a3
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStartOffset((android.view.View) r7, (java.lang.String) r9)
            goto L_0x05c6
        L_0x05a3:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x05b1
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStartOffset((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x05c6
        L_0x05b1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            r8.setStartOffset((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x05c6
        L_0x05b9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextPathManagerInterface) r8
            if (r9 != 0) goto L_0x05c0
            goto L_0x05c3
        L_0x05c0:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x05c3:
            r8.setSpacing(r7, r5)
        L_0x05c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGTextPathManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
