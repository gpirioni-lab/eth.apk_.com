package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Sequences.kt */
final class GeneratorSequence implements Sequence {
    /* access modifiers changed from: private */
    public final Function0 getInitialValue;
    /* access modifiers changed from: private */
    public final Function1 getNextValue;

    public GeneratorSequence(Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(function0, "getInitialValue");
        Intrinsics.checkNotNullParameter(function1, "getNextValue");
        this.getInitialValue = function0;
        this.getNextValue = function1;
    }

    public Iterator iterator() {
        return new GeneratorSequence$iterator$1(this);
    }
}
