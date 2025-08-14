package kotlinx.coroutines.internal;

/* compiled from: LockFreeLinkedList.kt */
public abstract class LockFreeLinkedListHead extends LockFreeLinkedListNode {
    public boolean isRemoved() {
        return false;
    }
}
