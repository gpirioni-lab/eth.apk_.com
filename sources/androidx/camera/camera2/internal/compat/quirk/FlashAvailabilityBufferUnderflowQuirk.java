package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.impl.Quirk;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class FlashAvailabilityBufferUnderflowQuirk implements Quirk {
    private static final Set KNOWN_AFFECTED_MODELS = new HashSet(Arrays.asList(new Pair[]{new Pair("sprd", "lemp")}));

    static boolean load() {
        Set set = KNOWN_AFFECTED_MODELS;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
