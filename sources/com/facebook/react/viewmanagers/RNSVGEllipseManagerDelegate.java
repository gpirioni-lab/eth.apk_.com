package com.facebook.react.viewmanagers;

import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.BaseViewManagerInterface;

public class RNSVGEllipseManagerDelegate extends BaseViewManagerDelegate {
    public RNSVGEllipseManagerDelegate(BaseViewManagerInterface baseViewManagerInterface) {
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
                case -1267206133: goto L_0x0183;
                case -1081239615: goto L_0x0178;
                case -993894751: goto L_0x016d;
                case -933864895: goto L_0x0162;
                case -933857362: goto L_0x0157;
                case -891980232: goto L_0x014c;
                case -729118945: goto L_0x0141;
                case -416535885: goto L_0x0136;
                case -293492298: goto L_0x0128;
                case -53677816: goto L_0x011a;
                case -44578051: goto L_0x010c;
                case 3189: goto L_0x00fe;
                case 3190: goto L_0x00f0;
                case 3654: goto L_0x00e2;
                case 3655: goto L_0x00d4;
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
            goto L_0x018d
        L_0x000f:
            java.lang.String r0 = "strokeWidth"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0019
            goto L_0x018d
        L_0x0019:
            r3 = 28
            goto L_0x018d
        L_0x001d:
            java.lang.String r0 = "responsible"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0027
            goto L_0x018d
        L_0x0027:
            r3 = 27
            goto L_0x018d
        L_0x002b:
            java.lang.String r0 = "strokeLinejoin"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0035
            goto L_0x018d
        L_0x0035:
            r3 = 26
            goto L_0x018d
        L_0x0039:
            java.lang.String r0 = "display"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0043
            goto L_0x018d
        L_0x0043:
            r3 = 25
            goto L_0x018d
        L_0x0047:
            java.lang.String r0 = "strokeLinecap"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0051
            goto L_0x018d
        L_0x0051:
            r3 = 24
            goto L_0x018d
        L_0x0055:
            java.lang.String r0 = "clipRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x005f
            goto L_0x018d
        L_0x005f:
            r3 = 23
            goto L_0x018d
        L_0x0063:
            java.lang.String r0 = "clipPath"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x006d
            goto L_0x018d
        L_0x006d:
            r3 = 22
            goto L_0x018d
        L_0x0071:
            java.lang.String r0 = "strokeDasharray"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x007b
            goto L_0x018d
        L_0x007b:
            r3 = 21
            goto L_0x018d
        L_0x007f:
            java.lang.String r0 = "markerStart"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0089
            goto L_0x018d
        L_0x0089:
            r3 = 20
            goto L_0x018d
        L_0x008d:
            java.lang.String r0 = "vectorEffect"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0098
            goto L_0x018d
        L_0x0098:
            r3 = 19
            goto L_0x018d
        L_0x009c:
            java.lang.String r0 = "strokeMiterlimit"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00a6
            goto L_0x018d
        L_0x00a6:
            r3 = 18
            goto L_0x018d
        L_0x00aa:
            java.lang.String r0 = "name"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00b4
            goto L_0x018d
        L_0x00b4:
            r3 = 17
            goto L_0x018d
        L_0x00b8:
            java.lang.String r0 = "mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00c2
            goto L_0x018d
        L_0x00c2:
            r3 = 16
            goto L_0x018d
        L_0x00c6:
            java.lang.String r0 = "fill"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00d0
            goto L_0x018d
        L_0x00d0:
            r3 = 15
            goto L_0x018d
        L_0x00d4:
            java.lang.String r0 = "ry"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00de
            goto L_0x018d
        L_0x00de:
            r3 = 14
            goto L_0x018d
        L_0x00e2:
            java.lang.String r0 = "rx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00ec
            goto L_0x018d
        L_0x00ec:
            r3 = 13
            goto L_0x018d
        L_0x00f0:
            java.lang.String r0 = "cy"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x00fa
            goto L_0x018d
        L_0x00fa:
            r3 = 12
            goto L_0x018d
        L_0x00fe:
            java.lang.String r0 = "cx"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0108
            goto L_0x018d
        L_0x0108:
            r3 = 11
            goto L_0x018d
        L_0x010c:
            java.lang.String r0 = "strokeDashoffset"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0116
            goto L_0x018d
        L_0x0116:
            r3 = 10
            goto L_0x018d
        L_0x011a:
            java.lang.String r0 = "fillOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0124
            goto L_0x018d
        L_0x0124:
            r3 = 9
            goto L_0x018d
        L_0x0128:
            java.lang.String r0 = "pointerEvents"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0132
            goto L_0x018d
        L_0x0132:
            r3 = 8
            goto L_0x018d
        L_0x0136:
            java.lang.String r0 = "strokeOpacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x013f
            goto L_0x018d
        L_0x013f:
            r3 = 7
            goto L_0x018d
        L_0x0141:
            java.lang.String r0 = "fillRule"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x014a
            goto L_0x018d
        L_0x014a:
            r3 = 6
            goto L_0x018d
        L_0x014c:
            java.lang.String r0 = "stroke"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0155
            goto L_0x018d
        L_0x0155:
            r3 = 5
            goto L_0x018d
        L_0x0157:
            java.lang.String r0 = "markerMid"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0160
            goto L_0x018d
        L_0x0160:
            r3 = 4
            goto L_0x018d
        L_0x0162:
            java.lang.String r0 = "markerEnd"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x016b
            goto L_0x018d
        L_0x016b:
            r3 = 3
            goto L_0x018d
        L_0x016d:
            java.lang.String r0 = "propList"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0176
            goto L_0x018d
        L_0x0176:
            r3 = 2
            goto L_0x018d
        L_0x0178:
            java.lang.String r0 = "matrix"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x0181
            goto L_0x018d
        L_0x0181:
            r3 = r1
            goto L_0x018d
        L_0x0183:
            java.lang.String r0 = "opacity"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L_0x018c
            goto L_0x018d
        L_0x018c:
            r3 = r2
        L_0x018d:
            r0 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            switch(r3) {
                case 0: goto L_0x03cd;
                case 1: goto L_0x03c3;
                case 2: goto L_0x03b9;
                case 3: goto L_0x03ab;
                case 4: goto L_0x039d;
                case 5: goto L_0x0393;
                case 6: goto L_0x0382;
                case 7: goto L_0x0371;
                case 8: goto L_0x0362;
                case 9: goto L_0x0350;
                case 10: goto L_0x033e;
                case 11: goto L_0x0317;
                case 12: goto L_0x02f0;
                case 13: goto L_0x02c9;
                case 14: goto L_0x02a2;
                case 15: goto L_0x0297;
                case 16: goto L_0x0288;
                case 17: goto L_0x0279;
                case 18: goto L_0x0267;
                case 19: goto L_0x0255;
                case 20: goto L_0x0246;
                case 21: goto L_0x0228;
                case 22: goto L_0x0219;
                case 23: goto L_0x0207;
                case 24: goto L_0x01f5;
                case 25: goto L_0x01e6;
                case 26: goto L_0x01d4;
                case 27: goto L_0x01c2;
                case 28: goto L_0x0199;
                default: goto L_0x0194;
            }
        L_0x0194:
            super.setProperty(r7, r8, r9)
            goto L_0x03db
        L_0x0199:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x01a8
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x01a8:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x01b7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setStrokeWidth((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03db
        L_0x01b7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = "1"
            r8.setStrokeWidth((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x01c2:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x01c9
            goto L_0x01cf
        L_0x01c9:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r2 = r9.booleanValue()
        L_0x01cf:
            r8.setResponsible(r7, r2)
            goto L_0x03db
        L_0x01d4:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x01db
            goto L_0x01e1
        L_0x01db:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x01e1:
            r8.setStrokeLinejoin(r7, r2)
            goto L_0x03db
        L_0x01e6:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x01ed
            goto L_0x01f0
        L_0x01ed:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x01f0:
            r8.setDisplay(r7, r5)
            goto L_0x03db
        L_0x01f5:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x01fc
            goto L_0x0202
        L_0x01fc:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0202:
            r8.setStrokeLinecap(r7, r2)
            goto L_0x03db
        L_0x0207:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x020e
            goto L_0x0214
        L_0x020e:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0214:
            r8.setClipRule(r7, r2)
            goto L_0x03db
        L_0x0219:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0220
            goto L_0x0223
        L_0x0220:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0223:
            r8.setClipPath(r7, r5)
            goto L_0x03db
        L_0x0228:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0237
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setStrokeDasharray((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x0237:
            boolean r8 = r9 instanceof com.facebook.react.bridge.ReadableArray
            if (r8 == 0) goto L_0x03db
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setStrokeDasharray((android.view.View) r7, (com.facebook.react.bridge.ReadableArray) r9)
            goto L_0x03db
        L_0x0246:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x024d
            goto L_0x0250
        L_0x024d:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0250:
            r8.setMarkerStart(r7, r5)
            goto L_0x03db
        L_0x0255:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x025c
            goto L_0x0262
        L_0x025c:
            java.lang.Double r9 = (java.lang.Double) r9
            int r2 = r9.intValue()
        L_0x0262:
            r8.setVectorEffect(r7, r2)
            goto L_0x03db
        L_0x0267:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x026e
            goto L_0x0274
        L_0x026e:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x0274:
            r8.setStrokeMiterlimit(r7, r0)
            goto L_0x03db
        L_0x0279:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0280
            goto L_0x0283
        L_0x0280:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0283:
            r8.setName(r7, r5)
            goto L_0x03db
        L_0x0288:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x028f
            goto L_0x0292
        L_0x028f:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x0292:
            r8.setMask(r7, r5)
            goto L_0x03db
        L_0x0297:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setFill(r7, r9)
            goto L_0x03db
        L_0x02a2:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02b1
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setRy((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x02b1:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02c0
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setRy((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03db
        L_0x02c0:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            r8.setRy((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03db
        L_0x02c9:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02d8
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setRx((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x02d8:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x02e7
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setRx((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03db
        L_0x02e7:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            r8.setRx((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03db
        L_0x02f0:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x02ff
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setCy((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x02ff:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x030e
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setCy((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03db
        L_0x030e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            r8.setCy((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03db
        L_0x0317:
            boolean r8 = r9 instanceof java.lang.String
            if (r8 == 0) goto L_0x0326
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.String r9 = (java.lang.String) r9
            r8.setCx((android.view.View) r7, (java.lang.String) r9)
            goto L_0x03db
        L_0x0326:
            boolean r8 = r9 instanceof java.lang.Double
            if (r8 == 0) goto L_0x0335
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            java.lang.Double r9 = (java.lang.Double) r9
            r8.setCx((android.view.View) r7, (java.lang.Double) r9)
            goto L_0x03db
        L_0x0335:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            r8.setCx((android.view.View) r7, (java.lang.Double) r5)
            goto L_0x03db
        L_0x033e:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0345
            goto L_0x034b
        L_0x0345:
            java.lang.Double r9 = (java.lang.Double) r9
            float r0 = r9.floatValue()
        L_0x034b:
            r8.setStrokeDashoffset(r7, r0)
            goto L_0x03db
        L_0x0350:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0357
            goto L_0x035d
        L_0x0357:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x035d:
            r8.setFillOpacity(r7, r4)
            goto L_0x03db
        L_0x0362:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0369
            goto L_0x036c
        L_0x0369:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x036c:
            r8.setPointerEvents(r7, r5)
            goto L_0x03db
        L_0x0371:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0378
            goto L_0x037e
        L_0x0378:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x037e:
            r8.setStrokeOpacity(r7, r4)
            goto L_0x03db
        L_0x0382:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x0389
            goto L_0x038f
        L_0x0389:
            java.lang.Double r9 = (java.lang.Double) r9
            int r1 = r9.intValue()
        L_0x038f:
            r8.setFillRule(r7, r1)
            goto L_0x03db
        L_0x0393:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            com.facebook.react.bridge.ReadableMap r9 = (com.facebook.react.bridge.ReadableMap) r9
            r8.setStroke(r7, r9)
            goto L_0x03db
        L_0x039d:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x03a4
            goto L_0x03a7
        L_0x03a4:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03a7:
            r8.setMarkerMid(r7, r5)
            goto L_0x03db
        L_0x03ab:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            if (r9 != 0) goto L_0x03b2
            goto L_0x03b5
        L_0x03b2:
            r5 = r9
            java.lang.String r5 = (java.lang.String) r5
        L_0x03b5:
            r8.setMarkerEnd(r7, r5)
            goto L_0x03db
        L_0x03b9:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setPropList(r7, r9)
            goto L_0x03db
        L_0x03c3:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface r8 = (com.facebook.react.viewmanagers.RNSVGEllipseManagerInterface) r8
            com.facebook.react.bridge.ReadableArray r9 = (com.facebook.react.bridge.ReadableArray) r9
            r8.setMatrix(r7, r9)
            goto L_0x03db
        L_0x03cd:
            com.facebook.react.uimanager.BaseViewManagerInterface r8 = r6.mViewManager
            if (r9 != 0) goto L_0x03d2
            goto L_0x03d8
        L_0x03d2:
            java.lang.Double r9 = (java.lang.Double) r9
            float r4 = r9.floatValue()
        L_0x03d8:
            r8.setOpacity(r7, r4)
        L_0x03db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.viewmanagers.RNSVGEllipseManagerDelegate.setProperty(android.view.View, java.lang.String, java.lang.Object):void");
    }
}
