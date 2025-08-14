package kotlinx.coroutines;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* compiled from: Await.kt */
public abstract class AwaitKt {
    public static final Object awaitAll(Collection collection, Continuation continuation) {
        return collection.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : new AwaitAll((Deferred[]) collection.toArray(new Deferred[0])).await(continuation);
    }
}
