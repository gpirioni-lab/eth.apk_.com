package androidx.camera.core.impl;

import java.util.concurrent.Executor;

public interface Observable {

    public interface Observer {
        void onError(Throwable th);

        void onNewData(Object obj);
    }

    void addObserver(Executor executor, Observer observer);

    void removeObserver(Observer observer);
}
