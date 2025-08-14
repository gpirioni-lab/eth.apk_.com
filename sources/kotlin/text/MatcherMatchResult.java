package kotlin.text;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Regex.kt */
final class MatcherMatchResult implements MatchResult {
    private final MatchGroupCollection groups = new MatcherMatchResult$groups$1(this);
    private final CharSequence input;
    private final Matcher matcher;

    public MatcherMatchResult(Matcher matcher2, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(matcher2, "matcher");
        Intrinsics.checkNotNullParameter(charSequence, "input");
        this.matcher = matcher2;
        this.input = charSequence;
    }

    /* access modifiers changed from: private */
    public final MatchResult getMatchResult() {
        return this.matcher;
    }

    public MatchGroupCollection getGroups() {
        return this.groups;
    }

    public MatchResult next() {
        int end = getMatchResult().end() + (getMatchResult().end() == getMatchResult().start() ? 1 : 0);
        if (end > this.input.length()) {
            return null;
        }
        Matcher matcher2 = this.matcher.pattern().matcher(this.input);
        Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
        return RegexKt.findNext(matcher2, end, this.input);
    }
}
