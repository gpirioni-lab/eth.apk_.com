package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: Sequences.kt */
public final class GeneratorSequence$iterator$1 implements Iterator, KMappedMarker {
    private Object nextItem;
    private int nextState = -2;
    final /* synthetic */ GeneratorSequence this$0;

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    GeneratorSequence$iterator$1(GeneratorSequence generatorSequence) {
        this.this$0 = generatorSequence;
    }

    private final void calcNext() {
        Object obj;
        if (this.nextState == -2) {
            obj = this.this$0.getInitialValue.invoke();
        } else {
            Function1 access$getGetNextValue$p = this.this$0.getNextValue;
            Object obj2 = this.nextItem;
            Intrinsics.checkNotNull(obj2);
            obj = access$getGetNextValue$p.invoke(obj2);
        }
        this.nextItem = obj;
        this.nextState = obj == null ? 0 : 1;
    }

    public Object next() {
        if (this.nextState < 0) {
            calcNext();
        }
        if (this.nextState != 0) {
            Object obj = this.nextItem;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.nextState = -1;
            return obj;
        }
        throw new NoSuchElementException();
    }

    public boolean hasNext() {
        if (this.nextState < 0) {
            calcNext();
        }
        return this.nextState == 1;
    }
}
