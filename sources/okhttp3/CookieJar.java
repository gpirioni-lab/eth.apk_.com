package okhttp3;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CookieJar.kt */
public interface CookieJar {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final CookieJar NO_COOKIES = new Companion.NoCookies();

    List<Cookie> loadForRequest(HttpUrl httpUrl);

    void saveFromResponse(HttpUrl httpUrl, List<Cookie> list);

    /* compiled from: CookieJar.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* compiled from: CookieJar.kt */
        private static final class NoCookies implements CookieJar {
            public void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
                Intrinsics.checkNotNullParameter(httpUrl, "url");
                Intrinsics.checkNotNullParameter(list, "cookies");
            }

            public List<Cookie> loadForRequest(HttpUrl httpUrl) {
                Intrinsics.checkNotNullParameter(httpUrl, "url");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
    }
}
