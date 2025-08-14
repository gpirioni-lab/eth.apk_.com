package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGTextManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGTextManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1603134955: goto L_0x0212;
                case -1267206133: goto L_0x0207;
                case -1171891896: goto L_0x01fc;
                case -1139902161: goto L_0x01f0;
                case -1081239615: goto L_0x01e5;
                case -993894751: goto L_0x01da;
                case -933864895: goto L_0x01cf;
                case -933857362: goto L_0x01c4;
                case -925180581: goto L_0x01b6;
                case -891980232: goto L_0x01a8;
                case -734428249: goto L_0x019a;
                case -729118945: goto L_0x018c;
                case -416535885: goto L_0x017e;
                case -293492298: goto L_0x0170;
                case -53677816: goto L_0x0162;
                case -44578051: goto L_0x0154;
                case 120: goto L_0x0145;
                case 121: goto L_0x0136;
                case 3220: goto L_0x0128;
                case 3221: goto L_0x011a;
                case 3143043: goto L_0x010c;
                case 3148879: goto L_0x00fe;
                case 3344108: goto L_0x00f0;
                case 3373707: goto L_0x00e2;
                case 78845486: goto L_0x00d4;
                case 104482996: goto L_0x00c5;
                case 217109576: goto L_0x00b7;
                case 275888445: goto L_0x00a9;
                case 365601008: goto L_0x009b;
                case 401643183: goto L_0x008d;
                case 778043962: goto L_0x007f;
                case 917656469: goto L_0x0071;
                case 917735020: goto L_0x0063;
                case 1027575302: goto L_0x0055;
                case 1637488243: goto L_0x0047;
                case 1671764162: goto L_0x0039;
                case 1790285174: goto L_0x002b;
                case 1847674614: goto L_0x001d;
                case 1924065902: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x021c
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x021c
        L_0x0019:
            r3 = 38
            goto L_0x021c
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x021c
        L_0x0027:
            r3 = 37
            goto L_0x021c
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x021c
        L_0x0035:
            r3 = 36
            goto L_0x021c
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x021c
        L_0x0043:
            r3 = 35
            goto L_0x021c
        L_0x0047:
            java.lang.String r0 = "textLength"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x021c
        L_0x0051:
            r3 = 34
            goto L_0x021c
        L_0x0055:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x021c
        L_0x005f:
            r3 = 33
            goto L_0x021c
        L_0x0063:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x021c
        L_0x006d:
            r3 = 32
            goto L_0x021c
        L_0x0071:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x021c
        L_0x007b:
            r3 = 31
            goto L_0x021c
        L_0x007f:
            java.lang.String r0 = "inlineSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x021c
        L_0x0089:
            r3 = 30
            goto L_0x021c
        L_0x008d:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x021c
        L_0x0097:
            r3 = 29
            goto L_0x021c
        L_0x009b:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a5
            goto L_0x021c
        L_0x00a5:
            r3 = 28
            goto L_0x021c
        L_0x00a9:
            java.lang.String r0 = "baselineShift"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b3
            goto L_0x021c
        L_0x00b3:
            r3 = 27
            goto L_0x021c
        L_0x00b7:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c1
            goto L_0x021c
        L_0x00c1:
            r3 = 26
            goto L_0x021c
        L_0x00c5:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x021c
        L_0x00d0:
            r3 = 25
            goto L_0x021c
        L_0x00d4:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x021c
        L_0x00de:
            r3 = 24
            goto L_0x021c
        L_0x00e2:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x021c
        L_0x00ec:
            r3 = 23
            goto L_0x021c
        L_0x00f0:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x021c
        L_0x00fa:
            r3 = 22
            goto L_0x021c
        L_0x00fe:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x021c
        L_0x0108:
            r3 = 21
            goto L_0x021c
        L_0x010c:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0116
            goto L_0x021c
        L_0x0116:
            r3 = 20
            goto L_0x021c
        L_0x011a:
            java.lang.String r0 = "dy"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0124
            goto L_0x021c
        L_0x0124:
            r3 = 19
            goto L_0x021c
        L_0x0128:
            java.lang.String r0 = "dx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0132
            goto L_0x021c
        L_0x0132:
            r3 = 18
            goto L_0x021c
        L_0x0136:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0141
            goto L_0x021c
        L_0x0141:
            r3 = 17
            goto L_0x021c
        L_0x0145:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0150
            goto L_0x021c
        L_0x0150:
            r3 = 16
            goto L_0x021c
        L_0x0154:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015e
            goto L_0x021c
        L_0x015e:
            r3 = 15
            goto L_0x021c
        L_0x0162:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016c
            goto L_0x021c
        L_0x016c:
            r3 = 14
            goto L_0x021c
        L_0x0170:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017a
            goto L_0x021c
        L_0x017a:
            r3 = 13
            goto L_0x021c
        L_0x017e:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0188
            goto L_0x021c
        L_0x0188:
            r3 = 12
            goto L_0x021c
        L_0x018c:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0196
            goto L_0x021c
        L_0x0196:
            r3 = 11
            goto L_0x021c
        L_0x019a:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a4
            goto L_0x021c
        L_0x01a4:
            r3 = 10
            goto L_0x021c
        L_0x01a8:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b2
            goto L_0x021c
        L_0x01b2:
            r3 = 9
            goto L_0x021c
        L_0x01b6:
            java.lang.String r0 = "rotate"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01c0
            goto L_0x021c
        L_0x01c0:
            r3 = 8
            goto L_0x021c
        L_0x01c4:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01cd
            goto L_0x021c
        L_0x01cd:
            r3 = 7
            goto L_0x021c
        L_0x01cf:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01d8
            goto L_0x021c
        L_0x01d8:
            r3 = 6
            goto L_0x021c
        L_0x01da:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01e3
            goto L_0x021c
        L_0x01e3:
            r3 = 5
            goto L_0x021c
        L_0x01e5:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01ee
            goto L_0x021c
        L_0x01ee:
            r3 = 4
            goto L_0x021c
        L_0x01f0:
            java.lang.String r0 = "verticalAlign"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01fa
            goto L_0x021c
        L_0x01fa:
            r3 = 3
            goto L_0x021c
        L_0x01fc:
            java.lang.String r0 = "alignmentBaseline"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0205
            goto L_0x021c
        L_0x0205:
            r3 = 2
            goto L_0x021c
        L_0x0207:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0210
            goto L_0x021c
        L_0x0210:
            r3 = r1
            goto L_0x021c
        L_0x0212:
            java.lang.String r0 = "lengthAdjust"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x021b
            goto L_0x021c
        L_0x021b:
            r3 = r2
        L_0x021c:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x04f3;
                case 1: goto L_0x04e4;
                case 2: goto L_0x04d6;
                case 3: goto L_0x04c8;
                case 4: goto L_0x04be;
                case 5: goto L_0x04b4;
                case 6: goto L_0x04a6;
                case 7: goto L_0x0498;
                case 8: goto L_0x048d;
                case 9: goto L_0x0482;
                case 10: goto L_0x045b;
                case 11: goto L_0x0449;
                case 12: goto L_0x0437;
                case 13: goto L_0x0428;
                case 14: goto L_0x0416;
                case 15: goto L_0x0404;
                case 16: goto L_0x03f9;
                case 17: goto L_0x03ee;
                case 18: goto L_0x03e3;
                case 19: goto L_0x03d8;
                case 20: goto L_0x03cd;
                case 21: goto L_0x03c2;
                case 22: goto L_0x03b3;
                case 23: goto L_0x03a4;
                case 24: goto L_0x0392;
                case 25: goto L_0x0380;
                case 26: goto L_0x0371;
                case 27: goto L_0x034a;
                case 28: goto L_0x0323;
                case 29: goto L_0x0305;
                case 30: goto L_0x02de;
                case 31: goto L_0x02cf;
                case 32: goto L_0x02bd;
                case 33: goto L_0x02ab;
                case 34: goto L_0x0284;
                case 35: goto L_0x0275;
                case 36: goto L_0x0263;
                case 37: goto L_0x0251;
                case 38: goto L_0x0228;
                default: goto L_0x0223;
            }
        L_0x0223:
            super.setProperty(r7, r8, r9)
            goto L_0x0500
        L_0x0228:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0237
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x0237:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0246
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0500
        L_0x0246:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x0251:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x0258
            goto L_0x025e
        L_0x0258:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x025e:
            r8.setResponsible(r7, r2)
            goto L_0x0500
        L_0x0263:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x026a
            goto L_0x0270
        L_0x026a:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0270:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x0500
        L_0x0275:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x027c
            goto L_0x027f
        L_0x027c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x027f:
            r8.setDisplay(r7, r5)
            goto L_0x0500
        L_0x0284:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0293
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setTextLength((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x0293:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02a2
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setTextLength((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0500
        L_0x02a2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            r8.setTextLength((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0500
        L_0x02ab:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x02b2
            goto L_0x02b8
        L_0x02b2:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02b8:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x0500
        L_0x02bd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x02c4
            goto L_0x02ca
        L_0x02c4:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02ca:
            r8.setClipRule(r7, r2)
            goto L_0x0500
        L_0x02cf:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x02d6
            goto L_0x02d9
        L_0x02d6:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02d9:
            r8.setClipPath(r7, r5)
            goto L_0x0500
        L_0x02de:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02ed
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setInlineSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x02ed:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02fc
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setInlineSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0500
        L_0x02fc:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            r8.setInlineSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0500
        L_0x0305:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0314
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x0314:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x0500
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x0500
        L_0x0323:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0332
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x0332:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0341
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0500
        L_0x0341:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0500
        L_0x034a:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0359
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setBaselineShift((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x0359:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0368
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setBaselineShift((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0500
        L_0x0368:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            r8.setBaselineShift((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0500
        L_0x0371:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x0378
            goto L_0x037b
        L_0x0378:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x037b:
            r8.setMarkerStart(r7, r5)
            goto L_0x0500
        L_0x0380:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x0387
            goto L_0x038d
        L_0x0387:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x038d:
            r8.setVectorEffect(r7, r2)
            goto L_0x0500
        L_0x0392:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x0399
            goto L_0x039f
        L_0x0399:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x039f:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x0500
        L_0x03a4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x03ab
            goto L_0x03ae
        L_0x03ab:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03ae:
            r8.setName(r7, r5)
            goto L_0x0500
        L_0x03b3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x03ba
            goto L_0x03bd
        L_0x03ba:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03bd:
            r8.setMask(r7, r5)
            goto L_0x0500
        L_0x03c2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x0500
        L_0x03cd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x0500
        L_0x03d8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setDy(r7, r9)
            goto L_0x0500
        L_0x03e3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setDx(r7, r9)
            goto L_0x0500
        L_0x03ee:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setY(r7, r9)
            goto L_0x0500
        L_0x03f9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setX(r7, r9)
            goto L_0x0500
        L_0x0404:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x040b
            goto L_0x0411
        L_0x040b:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0411:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x0500
        L_0x0416:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x041d
            goto L_0x0423
        L_0x041d:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0423:
            r8.setFillOpacity(r7, r4)
            goto L_0x0500
        L_0x0428:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x042f
            goto L_0x0432
        L_0x042f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0432:
            r8.setPointerEvents(r7, r5)
            goto L_0x0500
        L_0x0437:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x043e
            goto L_0x0444
        L_0x043e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0444:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x0500
        L_0x0449:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x0450
            goto L_0x0456
        L_0x0450:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x0456:
            r8.setFillRule(r7, r1)
            goto L_0x0500
        L_0x045b:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x046a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x0500
        L_0x046a:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0479
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x0500
        L_0x0479:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x0500
        L_0x0482:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x0500
        L_0x048d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setRotate(r7, r9)
            goto L_0x0500
        L_0x0498:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x049f
            goto L_0x04a2
        L_0x049f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04a2:
            r8.setMarkerMid(r7, r5)
            goto L_0x0500
        L_0x04a6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x04ad
            goto L_0x04b0
        L_0x04ad:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04b0:
            r8.setMarkerEnd(r7, r5)
            goto L_0x0500
        L_0x04b4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x0500
        L_0x04be:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x0500
        L_0x04c8:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x04cf
            goto L_0x04d2
        L_0x04cf:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04d2:
            r8.setVerticalAlign(r7, r5)
            goto L_0x0500
        L_0x04d6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x04dd
            goto L_0x04e0
        L_0x04dd:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04e0:
            r8.setAlignmentBaseline(r7, r5)
            goto L_0x0500
        L_0x04e4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x04e9
            goto L_0x04ef
        L_0x04e9:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x04ef:
            r8.setOpacity(r7, r4)
            goto L_0x0500
        L_0x04f3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTextManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTextManagerInterface) r8
            if (r9 != 0) goto L_0x04fa
            goto L_0x04fd
        L_0x04fa:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04fd:
            r8.setLengthAdjust(r7, r5)
        L_0x0500:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGTextManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
