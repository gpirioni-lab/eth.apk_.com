package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.Arrays;
import java.util.HashSet;

public abstract class ViewProps {
    public static final int[] BORDER_SPACING_TYPES = {8, 4, 5, 1, 3, 0, 2};
    private static final HashSet LAYOUT_ONLY_PROPS = new HashSet(Arrays.asList(new String[]{"alignSelf", "alignItems", "collapsable", "flex", "flexBasis", "flexDirection", "flexGrow", "rowGap", "columnGap", "gap", "flexShrink", "flexWrap", "justifyContent", "alignContent", "display", "position", "right", "top", "bottom", "left", "start", "end", Snapshot.WIDTH, Snapshot.HEIGHT, "minWidth", "maxWidth", "minHeight", "maxHeight", "margin", "marginVertical", "marginHorizontal", "marginLeft", "marginRight", "marginTop", "marginBottom", "marginStart", "marginEnd", "padding", "paddingVertical", "paddingHorizontal", "paddingLeft", "paddingRight", "paddingTop", "paddingBottom", "paddingStart", "paddingEnd"}));
    public static final int[] PADDING_MARGIN_SPACING_TYPES = {8, 7, 6, 4, 5, 1, 3, 0, 2};
    public static final int[] POSITION_SPACING_TYPES = {4, 5, 1, 3};

    public static boolean isLayoutOnly(ReadableMap readableMap, String str) {
        ReadableType type;
        ReadableMap readableMap2 = readableMap;
        String str2 = str;
        if (LAYOUT_ONLY_PROPS.contains(str2)) {
            return true;
        }
        if ("pointerEvents".equals(str2)) {
            String string = readableMap.getString(str);
            if ("auto".equals(string) || "box-none".equals(string)) {
                return true;
            }
            return false;
        }
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1989576717:
                if (str2.equals("borderRightColor")) {
                    c = 0;
                    break;
                }
                break;
            case -1971292586:
                if (str2.equals("borderRightWidth")) {
                    c = 1;
                    break;
                }
                break;
            case -1470826662:
                if (str2.equals("borderTopColor")) {
                    c = 2;
                    break;
                }
                break;
            case -1452542531:
                if (str2.equals("borderTopWidth")) {
                    c = 3;
                    break;
                }
                break;
            case -1308858324:
                if (str2.equals("borderBottomColor")) {
                    c = 4;
                    break;
                }
                break;
            case -1290574193:
                if (str2.equals("borderBottomWidth")) {
                    c = 5;
                    break;
                }
                break;
            case -1267206133:
                if (str2.equals("opacity")) {
                    c = 6;
                    break;
                }
                break;
            case -242276144:
                if (str2.equals("borderLeftColor")) {
                    c = 7;
                    break;
                }
                break;
            case -223992013:
                if (str2.equals("borderLeftWidth")) {
                    c = 8;
                    break;
                }
                break;
            case 306963138:
                if (str2.equals("borderBlockStartColor")) {
                    c = 9;
                    break;
                }
                break;
            case 529642498:
                if (str2.equals("overflow")) {
                    c = 10;
                    break;
                }
                break;
            case 684610594:
                if (str2.equals("borderBlockColor")) {
                    c = 11;
                    break;
                }
                break;
            case 741115130:
                if (str2.equals("borderWidth")) {
                    c = 12;
                    break;
                }
                break;
            case 762983977:
                if (str2.equals("borderBlockEndColor")) {
                    c = 13;
                    break;
                }
                break;
            case 1349188574:
                if (str2.equals(Snapshot.BORDER_RADIUS)) {
                    c = 14;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ReadableMap readableMap3 = readableMap;
                return readableMap3.getType("borderRightColor") == ReadableType.Number && readableMap3.getInt("borderRightColor") == 0;
            case 1:
                ReadableMap readableMap4 = readableMap;
                return readableMap4.isNull("borderRightWidth") || readableMap4.getDouble("borderRightWidth") == 0.0d;
            case 2:
                ReadableMap readableMap5 = readableMap;
                return readableMap5.getType("borderTopColor") == ReadableType.Number && readableMap5.getInt("borderTopColor") == 0;
            case 3:
                ReadableMap readableMap6 = readableMap;
                return readableMap6.isNull("borderTopWidth") || readableMap6.getDouble("borderTopWidth") == 0.0d;
            case 4:
                ReadableMap readableMap7 = readableMap;
                return readableMap7.getType("borderBottomColor") == ReadableType.Number && readableMap7.getInt("borderBottomColor") == 0;
            case 5:
                ReadableMap readableMap8 = readableMap;
                return readableMap8.isNull("borderBottomWidth") || readableMap8.getDouble("borderBottomWidth") == 0.0d;
            case 6:
                ReadableMap readableMap9 = readableMap;
                return readableMap9.isNull("opacity") || readableMap9.getDouble("opacity") == 1.0d;
            case 7:
                ReadableMap readableMap10 = readableMap;
                return readableMap10.getType("borderLeftColor") == ReadableType.Number && readableMap10.getInt("borderLeftColor") == 0;
            case 8:
                ReadableMap readableMap11 = readableMap;
                return readableMap11.isNull("borderLeftWidth") || readableMap11.getDouble("borderLeftWidth") == 0.0d;
            case 9:
                ReadableMap readableMap12 = readableMap;
                return readableMap12.getType("borderBlockStartColor") == ReadableType.Number && readableMap12.getInt("borderBlockStartColor") == 0;
            case 10:
                ReadableMap readableMap13 = readableMap;
                return readableMap13.isNull("overflow") || "visible".equals(readableMap13.getString("overflow"));
            case 11:
                ReadableMap readableMap14 = readableMap;
                return readableMap14.getType("borderBlockColor") == ReadableType.Number && readableMap14.getInt("borderBlockColor") == 0;
            case 12:
                String str3 = "borderWidth";
                ReadableMap readableMap15 = readableMap;
                return readableMap15.isNull(str3) || readableMap15.getDouble(str3) == 0.0d;
            case 13:
                ReadableMap readableMap16 = readableMap;
                return readableMap16.getType("borderBlockEndColor") == ReadableType.Number && readableMap16.getInt("borderBlockEndColor") == 0;
            case 14:
                String str4 = "borderWidth";
                ReadableMap readableMap17 = readableMap;
                if (readableMap17.hasKey("backgroundColor") && (((type = readableMap17.getType("backgroundColor")) == ReadableType.Number && readableMap17.getInt("backgroundColor") != 0) || type != ReadableType.Null)) {
                    return false;
                }
                if (!readableMap17.hasKey(str4) || readableMap17.isNull(str4) || readableMap17.getDouble(str4) == 0.0d) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }
}
