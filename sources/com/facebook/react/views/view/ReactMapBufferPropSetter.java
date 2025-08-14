package com.facebook.react.views.view;

import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.facebook.react.R$id;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.eac.EACTags;
import org.bouncycastle.i18n.TextBundle;

/* compiled from: ReactMapBufferPropSetter.kt */
public final class ReactMapBufferPropSetter {
    public static final ReactMapBufferPropSetter INSTANCE = new ReactMapBufferPropSetter();

    private ReactMapBufferPropSetter() {
    }

    public final void setProps(ReactViewGroup reactViewGroup, ReactViewManager reactViewManager, MapBuffer mapBuffer) {
        Intrinsics.checkNotNullParameter(reactViewGroup, "view");
        Intrinsics.checkNotNullParameter(reactViewManager, "viewManager");
        Intrinsics.checkNotNullParameter(mapBuffer, "props");
        Iterator it = mapBuffer.iterator();
        while (it.hasNext()) {
            MapBuffer.Entry entry = (MapBuffer.Entry) it.next();
            int key = entry.getKey();
            if (key != 46) {
                if (key == 47) {
                    role(reactViewGroup, entry.getIntValue());
                } else if (key == 100) {
                    borderWidth(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                } else if (key != 101) {
                    String str = null;
                    boolean z = true;
                    switch (key) {
                        case 0:
                            accessibilityActions(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                            break;
                        case 1:
                            String stringValue = entry.getStringValue();
                            if (stringValue.length() <= 0) {
                                z = false;
                            }
                            if (z) {
                                str = stringValue;
                            }
                            reactViewManager.setAccessibilityHint(reactViewGroup, str);
                            break;
                        case 2:
                            String stringValue2 = entry.getStringValue();
                            if (stringValue2.length() <= 0) {
                                z = false;
                            }
                            if (z) {
                                str = stringValue2;
                            }
                            reactViewManager.setAccessibilityLabel(reactViewGroup, str);
                            break;
                        case 3:
                            accessibilityLabelledBy(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                            break;
                        case 4:
                            accessibilityLiveRegion(reactViewGroup, entry.getIntValue());
                            break;
                        case 5:
                            String stringValue3 = entry.getStringValue();
                            if (stringValue3.length() <= 0) {
                                z = false;
                            }
                            if (z) {
                                str = stringValue3;
                            }
                            reactViewManager.setAccessibilityRole(reactViewGroup, str);
                            break;
                        case 6:
                            accessibilityState(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                            break;
                        case 7:
                            accessibilityValue(reactViewManager, reactViewGroup, entry.getStringValue());
                            break;
                        case 8:
                            reactViewManager.setAccessible(reactViewGroup, entry.getBooleanValue());
                            break;
                        case 9:
                            backfaceVisibility(reactViewManager, reactViewGroup, entry.getIntValue());
                            break;
                        case 10:
                            backgroundColor(reactViewManager, reactViewGroup, entry.getIntValue());
                            break;
                        case 11:
                            borderColor(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                            break;
                        case 12:
                            borderRadius(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                            break;
                        case 13:
                            MapBuffer mapBufferValue = entry.getMapBufferValue();
                            if (!mapBufferValue.contains(8)) {
                                break;
                            } else {
                                borderStyle(reactViewManager, reactViewGroup, (int) mapBufferValue.getDouble(8));
                                break;
                            }
                        default:
                            switch (key) {
                                case 15:
                                    reactViewManager.setElevation(reactViewGroup, (float) entry.getDoubleValue());
                                    break;
                                case 16:
                                    reactViewManager.setFocusable(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 17:
                                    reactViewManager.setTVPreferredFocus(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 18:
                                    hitSlop(reactViewGroup, entry.getMapBufferValue());
                                    break;
                                case 19:
                                    importantForAccessibility(reactViewGroup, entry.getIntValue());
                                    break;
                                case 20:
                                    nativeBackground(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                                    break;
                                case 21:
                                    nativeForeground(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                                    break;
                                case 22:
                                    String stringValue4 = entry.getStringValue();
                                    if (stringValue4.length() <= 0) {
                                        z = false;
                                    }
                                    if (z) {
                                        str = stringValue4;
                                    }
                                    reactViewManager.setNativeId(reactViewGroup, str);
                                    break;
                                case 23:
                                    reactViewManager.setNeedsOffscreenAlphaCompositing(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 24:
                                    reactViewManager.setOpacity(reactViewGroup, (float) entry.getDoubleValue());
                                    break;
                                case 25:
                                    pointerEvents(reactViewGroup, entry.getIntValue());
                                    break;
                                case 26:
                                    reactViewManager.setPointerEnter(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 27:
                                    reactViewManager.setPointerLeave(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 28:
                                    reactViewManager.setPointerMove(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 29:
                                    reactViewManager.setRemoveClippedSubviews(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 30:
                                    reactViewManager.setRenderToHardwareTexture(reactViewGroup, entry.getBooleanValue());
                                    break;
                                case 31:
                                    shadowColor(reactViewManager, reactViewGroup, entry.getIntValue());
                                    break;
                                case 32:
                                    String stringValue5 = entry.getStringValue();
                                    if (stringValue5.length() <= 0) {
                                        z = false;
                                    }
                                    if (z) {
                                        str = stringValue5;
                                    }
                                    reactViewManager.setTestId(reactViewGroup, str);
                                    break;
                                case 33:
                                    transform(reactViewManager, reactViewGroup, entry.getMapBufferValue());
                                    break;
                                case 34:
                                    reactViewManager.setZIndex(reactViewGroup, (float) entry.getIntValue());
                                    break;
                                default:
                                    switch (key) {
                                        case EACTags.CARD_EFFECTIVE_DATE /*38*/:
                                            reactViewManager.setPointerEnterCapture(reactViewGroup, entry.getBooleanValue());
                                            break;
                                        case EACTags.INTERCHANGE_CONTROL /*39*/:
                                            reactViewManager.setPointerLeaveCapture(reactViewGroup, entry.getBooleanValue());
                                            break;
                                        case 40:
                                            reactViewManager.setPointerMoveCapture(reactViewGroup, entry.getBooleanValue());
                                            break;
                                        case EACTags.INTERCHANGE_PROFILE /*41*/:
                                            reactViewManager.setPointerOut(reactViewGroup, entry.getBooleanValue());
                                            break;
                                        case EACTags.CURRENCY_CODE /*42*/:
                                            reactViewManager.setPointerOutCapture(reactViewGroup, entry.getBooleanValue());
                                            break;
                                        case EACTags.DATE_OF_BIRTH /*43*/:
                                            reactViewManager.setPointerOver(reactViewGroup, entry.getBooleanValue());
                                            break;
                                        case 44:
                                            reactViewManager.setPointerOverCapture(reactViewGroup, entry.getBooleanValue());
                                            break;
                                    }
                            }
                    }
                } else {
                    overflow(reactViewManager, reactViewGroup, entry.getIntValue());
                }
            }
        }
    }

    private final void accessibilityActions(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        ArrayList arrayList = new ArrayList();
        Iterator it = mapBuffer.iterator();
        while (it.hasNext()) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            MapBuffer mapBufferValue = ((MapBuffer.Entry) it.next()).getMapBufferValue();
            javaOnlyMap.putString("name", mapBufferValue.getString(0));
            if (mapBufferValue.contains(1)) {
                javaOnlyMap.putString("label", mapBufferValue.getString(1));
            }
            arrayList.add(javaOnlyMap);
        }
        reactViewManager.setAccessibilityActions(reactViewGroup, JavaOnlyArray.from(arrayList));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0007, code lost:
        if (r4 != 2) goto L_0x000b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void accessibilityLiveRegion(com.facebook.react.views.view.ReactViewGroup r3, int r4) {
        /*
            r2 = this;
            r0 = 0
            if (r4 == 0) goto L_0x000b
            r1 = 1
            if (r4 == r1) goto L_0x000a
            r1 = 2
            if (r4 == r1) goto L_0x000a
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            androidx.core.view.ViewCompat.setAccessibilityLiveRegion(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.view.ReactMapBufferPropSetter.accessibilityLiveRegion(com.facebook.react.views.view.ReactViewGroup, int):void");
    }

    private final void accessibilityState(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putBoolean("selected", mapBuffer.getBoolean(3));
        javaOnlyMap.putBoolean("busy", mapBuffer.getBoolean(0));
        javaOnlyMap.putBoolean("expanded", mapBuffer.getBoolean(2));
        javaOnlyMap.putBoolean("disabled", mapBuffer.getBoolean(1));
        int i = mapBuffer.getInt(4);
        if (i == 0) {
            javaOnlyMap.putBoolean("checked", false);
        } else if (i == 1) {
            javaOnlyMap.putBoolean("checked", true);
        } else if (i == 2) {
            javaOnlyMap.putString("checked", "mixed");
        }
        reactViewManager.setViewState(reactViewGroup, javaOnlyMap);
    }

    private final void accessibilityValue(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, String str) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (str.length() > 0) {
            javaOnlyMap.putString(TextBundle.TEXT_ENTRY, str);
        }
        reactViewManager.setAccessibilityValue(reactViewGroup, javaOnlyMap);
    }

    private final void accessibilityLabelledBy(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        DynamicFromObject dynamicFromObject;
        if (mapBuffer.getCount() == 0) {
            dynamicFromObject = new DynamicFromObject((Object) null);
        } else {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            Iterator it = mapBuffer.iterator();
            while (it.hasNext()) {
                javaOnlyArray.pushString(((MapBuffer.Entry) it.next()).getStringValue());
            }
            dynamicFromObject = new DynamicFromObject(javaOnlyArray);
        }
        reactViewManager.setAccessibilityLabelledBy(reactViewGroup, dynamicFromObject);
    }

    private final void backfaceVisibility(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, int i) {
        reactViewManager.setBackfaceVisibility(reactViewGroup, i != 1 ? i != 2 ? "auto" : "hidden" : "visible");
    }

    private final void backgroundColor(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, int i) {
        Integer valueOf = Integer.valueOf(i);
        int i2 = 0;
        if (!(valueOf.intValue() != Integer.MAX_VALUE)) {
            valueOf = null;
        }
        if (valueOf != null) {
            i2 = valueOf.intValue();
        }
        reactViewManager.setBackgroundColor(reactViewGroup, i2);
    }

    private final void borderColor(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        int i;
        Iterator it = mapBuffer.iterator();
        while (it.hasNext()) {
            MapBuffer.Entry entry = (MapBuffer.Entry) it.next();
            int key = entry.getKey();
            boolean z = false;
            switch (key) {
                case 0:
                    i = 3;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 5;
                    break;
                case 5:
                    i = 6;
                    break;
                case 6:
                    i = 0;
                    break;
                case 7:
                    i = 7;
                    break;
                case 8:
                    i = 8;
                    break;
                case 9:
                    i = 9;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown key for border color: " + key);
            }
            Integer valueOf = Integer.valueOf(entry.getIntValue());
            if (valueOf.intValue() != -1) {
                z = true;
            }
            if (!z) {
                valueOf = null;
            }
            reactViewManager.setBorderColor(reactViewGroup, i, valueOf);
        }
    }

    private final void borderRadius(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        int i;
        Iterator it = mapBuffer.iterator();
        while (it.hasNext()) {
            MapBuffer.Entry entry = (MapBuffer.Entry) it.next();
            int key = entry.getKey();
            switch (key) {
                case 0:
                    i = 1;
                    break;
                case 1:
                    i = 2;
                    break;
                case 2:
                    i = 3;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 5;
                    break;
                case 5:
                    i = 6;
                    break;
                case 6:
                    i = 8;
                    break;
                case 7:
                    i = 7;
                    break;
                case 8:
                    i = 0;
                    break;
                case 9:
                    i = 9;
                    break;
                case 10:
                    i = 10;
                    break;
                case 11:
                    i = 11;
                    break;
                case 12:
                    i = 12;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown key for border style: " + key);
            }
            double doubleValue = entry.getDoubleValue();
            if (!Double.isNaN(doubleValue)) {
                reactViewManager.setBorderRadius(reactViewGroup, i, (float) doubleValue);
            }
        }
    }

    private final void borderStyle(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, int i) {
        reactViewManager.setBorderStyle(reactViewGroup, i != 0 ? i != 1 ? i != 2 ? null : "dashed" : "dotted" : "solid");
    }

    private final void hitSlop(ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        reactViewGroup.setHitSlopRect(new Rect((int) PixelUtil.toPixelFromDIP(mapBuffer.getDouble(1)), (int) PixelUtil.toPixelFromDIP(mapBuffer.getDouble(0)), (int) PixelUtil.toPixelFromDIP(mapBuffer.getDouble(2)), (int) PixelUtil.toPixelFromDIP(mapBuffer.getDouble(3))));
    }

    private final void importantForAccessibility(ReactViewGroup reactViewGroup, int i) {
        int i2 = 0;
        if (i != 0) {
            int i3 = 1;
            if (i != 1) {
                i3 = 2;
                if (i != 2) {
                    if (i == 3) {
                        i2 = 4;
                    }
                }
            }
            i2 = i3;
        }
        ViewCompat.setImportantForAccessibility(reactViewGroup, i2);
    }

    private final void role(ReactViewGroup reactViewGroup, int i) {
        reactViewGroup.setTag(R$id.role, ReactAccessibilityDelegate.Role.values()[i]);
    }

    private final void pointerEvents(ReactViewGroup reactViewGroup, int i) {
        PointerEvents pointerEvents;
        if (i == 0) {
            pointerEvents = PointerEvents.AUTO;
        } else if (i == 1) {
            pointerEvents = PointerEvents.NONE;
        } else if (i == 2) {
            pointerEvents = PointerEvents.BOX_NONE;
        } else if (i == 3) {
            pointerEvents = PointerEvents.BOX_ONLY;
        } else {
            throw new IllegalArgumentException("Unknown value for pointer events: " + i);
        }
        reactViewGroup.setPointerEvents(pointerEvents);
    }

    private final void transform(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Iterator it = mapBuffer.iterator();
        while (it.hasNext()) {
            javaOnlyArray.pushDouble(((MapBuffer.Entry) it.next()).getDoubleValue());
        }
        reactViewManager.setTransform(reactViewGroup, javaOnlyArray);
    }

    private final void borderWidth(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        int i;
        Iterator it = mapBuffer.iterator();
        while (it.hasNext()) {
            MapBuffer.Entry entry = (MapBuffer.Entry) it.next();
            int key = entry.getKey();
            switch (key) {
                case 0:
                    i = 3;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 5;
                    break;
                case 5:
                    i = 6;
                    break;
                case 6:
                    i = 0;
                    break;
                default:
                    throw new IllegalArgumentException("Unknown key for border width: " + key);
            }
            double doubleValue = entry.getDoubleValue();
            if (!Double.isNaN(doubleValue)) {
                reactViewManager.setBorderWidth(reactViewGroup, i, (float) doubleValue);
            }
        }
    }

    private final void overflow(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, int i) {
        String str;
        if (i == 0) {
            str = "visible";
        } else if (i == 1) {
            str = "hidden";
        } else if (i == 2) {
            str = "scroll";
        } else {
            throw new IllegalArgumentException("Unknown overflow value: " + i);
        }
        reactViewManager.setOverflow(reactViewGroup, str);
    }

    private final void shadowColor(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, int i) {
        Integer valueOf = Integer.valueOf(i);
        if (!(valueOf.intValue() != Integer.MAX_VALUE)) {
            valueOf = null;
        }
        reactViewManager.setShadowColor(reactViewGroup, valueOf != null ? valueOf.intValue() : -16777216);
    }

    private final void nativeBackground(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        reactViewManager.setNativeBackground(reactViewGroup, toJsDrawableDescription(mapBuffer));
    }

    private final void nativeForeground(ReactViewManager reactViewManager, ReactViewGroup reactViewGroup, MapBuffer mapBuffer) {
        reactViewManager.setNativeForeground(reactViewGroup, toJsDrawableDescription(mapBuffer));
    }

    private final ReadableMap toJsDrawableDescription(MapBuffer mapBuffer) {
        if (mapBuffer.getCount() == 0) {
            return null;
        }
        int i = mapBuffer.getInt(0);
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (i == 0) {
            javaOnlyMap.putString("type", "ThemeAttrAndroid");
            javaOnlyMap.putString("attribute", mapBuffer.getString(1));
        } else if (i == 1) {
            javaOnlyMap.putString("type", "RippleAndroid");
            if (mapBuffer.contains(2)) {
                javaOnlyMap.putInt("color", mapBuffer.getInt(2));
            }
            javaOnlyMap.putBoolean("borderless", mapBuffer.getBoolean(3));
            if (mapBuffer.contains(4)) {
                javaOnlyMap.putDouble("rippleRadius", mapBuffer.getDouble(4));
            }
        } else {
            throw new IllegalArgumentException("Unknown native drawable: " + i);
        }
        return javaOnlyMap;
    }
}
