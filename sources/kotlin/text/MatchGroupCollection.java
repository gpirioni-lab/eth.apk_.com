package kotlin.text;

import java.util.Collection;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: MatchResult.kt */
public interface MatchGroupCollection extends Collection, KMappedMarker {
    MatchGroup get(int i);
}
