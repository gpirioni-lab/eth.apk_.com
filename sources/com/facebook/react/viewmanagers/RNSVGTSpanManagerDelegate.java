package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGTSpanManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGTSpanManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1603134955: goto L_0x0220;
                case -1267206133: goto L_0x0215;
                case -1171891896: goto L_0x020a;
                case -1139902161: goto L_0x01fe;
                case -1081239615: goto L_0x01f3;
                case -993894751: goto L_0x01e8;
                case -933864895: goto L_0x01dd;
                case -933857362: goto L_0x01d2;
                case -925180581: goto L_0x01c4;
                case -891980232: goto L_0x01b6;
                case -734428249: goto L_0x01a8;
                case -729118945: goto L_0x019a;
                case -416535885: goto L_0x018c;
                case -293492298: goto L_0x017e;
                case -53677816: goto L_0x0170;
                case -44578051: goto L_0x0162;
                case 120: goto L_0x0153;
                case 121: goto L_0x0144;
                case 3220: goto L_0x0136;
                case 3221: goto L_0x0128;
                case 3143043: goto L_0x011a;
                case 3148879: goto L_0x010c;
                case 3344108: goto L_0x00fe;
                case 3373707: goto L_0x00f0;
                case 78845486: goto L_0x00e2;
                case 104482996: goto L_0x00d3;
                case 217109576: goto L_0x00c5;
                case 275888445: goto L_0x00b7;
                case 365601008: goto L_0x00a9;
                case 401643183: goto L_0x009b;
                case 778043962: goto L_0x008d;
                case 917656469: goto L_0x007f;
                case 917735020: goto L_0x0071;
                case 951530617: goto L_0x0063;
                case 1027575302: goto L_0x0055;
                case 1637488243: goto L_0x0047;
                case 1671764162: goto L_0x0039;
                case 1790285174: goto L_0x002b;
                case 1847674614: goto L_0x001d;
                case 1924065902: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x022a
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x022a
        L_0x0019:
            r3 = 39
            goto L_0x022a
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x022a
        L_0x0027:
            r3 = 38
            goto L_0x022a
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x022a
        L_0x0035:
            r3 = 37
            goto L_0x022a
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x022a
        L_0x0043:
            r3 = 36
            goto L_0x022a
        L_0x0047:
            java.lang.String r0 = "textLength"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x022a
        L_0x0051:
            r3 = 35
            goto L_0x022a
        L_0x0055:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x022a
        L_0x005f:
            r3 = 34
            goto L_0x022a
        L_0x0063:
            java.lang.String r0 = "content"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x022a
        L_0x006d:
            r3 = 33
            goto L_0x022a
        L_0x0071:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x022a
        L_0x007b:
            r3 = 32
            goto L_0x022a
        L_0x007f:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x022a
        L_0x0089:
            r3 = 31
            goto L_0x022a
        L_0x008d:
            java.lang.String r0 = "inlineSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0097
            goto L_0x022a
        L_0x0097:
            r3 = 30
            goto L_0x022a
        L_0x009b:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a5
            goto L_0x022a
        L_0x00a5:
            r3 = 29
            goto L_0x022a
        L_0x00a9:
            java.lang.String r0 = "fontSize"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b3
            goto L_0x022a
        L_0x00b3:
            r3 = 28
            goto L_0x022a
        L_0x00b7:
            java.lang.String r0 = "baselineShift"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c1
            goto L_0x022a
        L_0x00c1:
            r3 = 27
            goto L_0x022a
        L_0x00c5:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00cf
            goto L_0x022a
        L_0x00cf:
            r3 = 26
            goto L_0x022a
        L_0x00d3:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x022a
        L_0x00de:
            r3 = 25
            goto L_0x022a
        L_0x00e2:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x022a
        L_0x00ec:
            r3 = 24
            goto L_0x022a
        L_0x00f0:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x022a
        L_0x00fa:
            r3 = 23
            goto L_0x022a
        L_0x00fe:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x022a
        L_0x0108:
            r3 = 22
            goto L_0x022a
        L_0x010c:
            java.lang.String r0 = "font"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0116
            goto L_0x022a
        L_0x0116:
            r3 = 21
            goto L_0x022a
        L_0x011a:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0124
            goto L_0x022a
        L_0x0124:
            r3 = 20
            goto L_0x022a
        L_0x0128:
            java.lang.String r0 = "dy"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0132
            goto L_0x022a
        L_0x0132:
            r3 = 19
            goto L_0x022a
        L_0x0136:
            java.lang.String r0 = "dx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0140
            goto L_0x022a
        L_0x0140:
            r3 = 18
            goto L_0x022a
        L_0x0144:
            java.lang.String r0 = "y"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014f
            goto L_0x022a
        L_0x014f:
            r3 = 17
            goto L_0x022a
        L_0x0153:
            java.lang.String r0 = "x"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x015e
            goto L_0x022a
        L_0x015e:
            r3 = 16
            goto L_0x022a
        L_0x0162:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016c
            goto L_0x022a
        L_0x016c:
            r3 = 15
            goto L_0x022a
        L_0x0170:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x017a
            goto L_0x022a
        L_0x017a:
            r3 = 14
            goto L_0x022a
        L_0x017e:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0188
            goto L_0x022a
        L_0x0188:
            r3 = 13
            goto L_0x022a
        L_0x018c:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0196
            goto L_0x022a
        L_0x0196:
            r3 = 12
            goto L_0x022a
        L_0x019a:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01a4
            goto L_0x022a
        L_0x01a4:
            r3 = 11
            goto L_0x022a
        L_0x01a8:
            java.lang.String r0 = "fontWeight"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01b2
            goto L_0x022a
        L_0x01b2:
            r3 = 10
            goto L_0x022a
        L_0x01b6:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01c0
            goto L_0x022a
        L_0x01c0:
            r3 = 9
            goto L_0x022a
        L_0x01c4:
            java.lang.String r0 = "rotate"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01ce
            goto L_0x022a
        L_0x01ce:
            r3 = 8
            goto L_0x022a
        L_0x01d2:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01db
            goto L_0x022a
        L_0x01db:
            r3 = 7
            goto L_0x022a
        L_0x01dd:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01e6
            goto L_0x022a
        L_0x01e6:
            r3 = 6
            goto L_0x022a
        L_0x01e8:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01f1
            goto L_0x022a
        L_0x01f1:
            r3 = 5
            goto L_0x022a
        L_0x01f3:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x01fc
            goto L_0x022a
        L_0x01fc:
            r3 = 4
            goto L_0x022a
        L_0x01fe:
            java.lang.String r0 = "verticalAlign"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0208
            goto L_0x022a
        L_0x0208:
            r3 = 3
            goto L_0x022a
        L_0x020a:
            java.lang.String r0 = "alignmentBaseline"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0213
            goto L_0x022a
        L_0x0213:
            r3 = 2
            goto L_0x022a
        L_0x0215:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x021e
            goto L_0x022a
        L_0x021e:
            r3 = r1
            goto L_0x022a
        L_0x0220:
            java.lang.String r0 = "lengthAdjust"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0229
            goto L_0x022a
        L_0x0229:
            r3 = r2
        L_0x022a:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x0510;
                case 1: goto L_0x0501;
                case 2: goto L_0x04f3;
                case 3: goto L_0x04e5;
                case 4: goto L_0x04db;
                case 5: goto L_0x04d1;
                case 6: goto L_0x04c3;
                case 7: goto L_0x04b5;
                case 8: goto L_0x04aa;
                case 9: goto L_0x049f;
                case 10: goto L_0x0478;
                case 11: goto L_0x0466;
                case 12: goto L_0x0454;
                case 13: goto L_0x0445;
                case 14: goto L_0x0433;
                case 15: goto L_0x0421;
                case 16: goto L_0x0416;
                case 17: goto L_0x040b;
                case 18: goto L_0x0400;
                case 19: goto L_0x03f5;
                case 20: goto L_0x03ea;
                case 21: goto L_0x03df;
                case 22: goto L_0x03d0;
                case 23: goto L_0x03c1;
                case 24: goto L_0x03af;
                case 25: goto L_0x039d;
                case 26: goto L_0x038e;
                case 27: goto L_0x0367;
                case 28: goto L_0x0340;
                case 29: goto L_0x0322;
                case 30: goto L_0x02fb;
                case 31: goto L_0x02ec;
                case 32: goto L_0x02da;
                case 33: goto L_0x02cb;
                case 34: goto L_0x02b9;
                case 35: goto L_0x0292;
                case 36: goto L_0x0283;
                case 37: goto L_0x0271;
                case 38: goto L_0x025f;
                case 39: goto L_0x0236;
                default: goto L_0x0231;
            }
        L_0x0231:
            super.setProperty(r7, r8, r9)
            goto L_0x051d
        L_0x0236:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0245
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x0245:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0254
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x051d
        L_0x0254:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x025f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x0266
            goto L_0x026c
        L_0x0266:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x026c:
            r8.setResponsible(r7, r2)
            goto L_0x051d
        L_0x0271:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x0278
            goto L_0x027e
        L_0x0278:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x027e:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x051d
        L_0x0283:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x028a
            goto L_0x028d
        L_0x028a:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x028d:
            r8.setDisplay(r7, r5)
            goto L_0x051d
        L_0x0292:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02a1
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setTextLength((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x02a1:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02b0
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setTextLength((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x051d
        L_0x02b0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            r8.setTextLength((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x051d
        L_0x02b9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x02c0
            goto L_0x02c6
        L_0x02c0:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02c6:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x051d
        L_0x02cb:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x02d2
            goto L_0x02d5
        L_0x02d2:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02d5:
            r8.setContent(r7, r5)
            goto L_0x051d
        L_0x02da:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x02e1
            goto L_0x02e7
        L_0x02e1:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x02e7:
            r8.setClipRule(r7, r2)
            goto L_0x051d
        L_0x02ec:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x02f3
            goto L_0x02f6
        L_0x02f3:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x02f6:
            r8.setClipPath(r7, r5)
            goto L_0x051d
        L_0x02fb:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x030a
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setInlineSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x030a:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0319
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setInlineSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x051d
        L_0x0319:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            r8.setInlineSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x051d
        L_0x0322:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0331
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x0331:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x051d
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x051d
        L_0x0340:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x034f
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontSize((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x034f:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x035e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x051d
        L_0x035e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            r8.setFontSize((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x051d
        L_0x0367:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0376
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setBaselineShift((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x0376:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0385
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setBaselineShift((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x051d
        L_0x0385:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            r8.setBaselineShift((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x051d
        L_0x038e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x0395
            goto L_0x0398
        L_0x0395:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0398:
            r8.setMarkerStart(r7, r5)
            goto L_0x051d
        L_0x039d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x03a4
            goto L_0x03aa
        L_0x03a4:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x03aa:
            r8.setVectorEffect(r7, r2)
            goto L_0x051d
        L_0x03af:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x03b6
            goto L_0x03bc
        L_0x03b6:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x03bc:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x051d
        L_0x03c1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x03c8
            goto L_0x03cb
        L_0x03c8:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03cb:
            r8.setName(r7, r5)
            goto L_0x051d
        L_0x03d0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x03d7
            goto L_0x03da
        L_0x03d7:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03da:
            r8.setMask(r7, r5)
            goto L_0x051d
        L_0x03df:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFont(r7, r9)
            goto L_0x051d
        L_0x03ea:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x051d
        L_0x03f5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setDy(r7, r9)
            goto L_0x051d
        L_0x0400:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setDx(r7, r9)
            goto L_0x051d
        L_0x040b:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setY(r7, r9)
            goto L_0x051d
        L_0x0416:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setX(r7, r9)
            goto L_0x051d
        L_0x0421:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x0428
            goto L_0x042e
        L_0x0428:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x042e:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x051d
        L_0x0433:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x043a
            goto L_0x0440
        L_0x043a:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0440:
            r8.setFillOpacity(r7, r4)
            goto L_0x051d
        L_0x0445:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x044c
            goto L_0x044f
        L_0x044c:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x044f:
            r8.setPointerEvents(r7, r5)
            goto L_0x051d
        L_0x0454:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x045b
            goto L_0x0461
        L_0x045b:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x0461:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x051d
        L_0x0466:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x046d
            goto L_0x0473
        L_0x046d:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x0473:
            r8.setFillRule(r7, r1)
            goto L_0x051d
        L_0x0478:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0487
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.String) r9)
            goto L_0x051d
        L_0x0487:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0496
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x051d
        L_0x0496:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            r8.setFontWeight((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x051d
        L_0x049f:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x051d
        L_0x04aa:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setRotate(r7, r9)
            goto L_0x051d
        L_0x04b5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x04bc
            goto L_0x04bf
        L_0x04bc:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04bf:
            r8.setMarkerMid(r7, r5)
            goto L_0x051d
        L_0x04c3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x04ca
            goto L_0x04cd
        L_0x04ca:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04cd:
            r8.setMarkerEnd(r7, r5)
            goto L_0x051d
        L_0x04d1:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x051d
        L_0x04db:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x051d
        L_0x04e5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x04ec
            goto L_0x04ef
        L_0x04ec:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04ef:
            r8.setVerticalAlign(r7, r5)
            goto L_0x051d
        L_0x04f3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x04fa
            goto L_0x04fd
        L_0x04fa:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x04fd:
            r8.setAlignmentBaseline(r7, r5)
            goto L_0x051d
        L_0x0501:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x0506
            goto L_0x050c
        L_0x0506:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x050c:
            r8.setOpacity(r7, r4)
            goto L_0x051d
        L_0x0510:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGTSpanManagerInterface) r8
            if (r9 != 0) goto L_0x0517
            goto L_0x051a
        L_0x0517:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x051a:
            r8.setLengthAdjust(r7, r5)
        L_0x051d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGTSpanManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
