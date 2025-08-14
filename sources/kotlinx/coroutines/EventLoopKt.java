package kotlinx.coroutines;

/* compiled from: EventLoop.kt */
public abstract class EventLoopKt {
    public static final EventLoop createEventLoop() {
        return new BlockingEventLoop(Thread.currentThread());
    }
}
