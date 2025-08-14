package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import java.util.Set;

public interface ComponentContainer {
    Provider getProvider(Qualified qualified);

    Provider setOfProvider(Qualified qualified);

    Object get(Class cls) {
        return get(Qualified.unqualified(cls));
    }

    Provider getProvider(Class cls) {
        return getProvider(Qualified.unqualified(cls));
    }

    Set setOf(Class cls) {
        return setOf(Qualified.unqualified(cls));
    }

    Object get(Qualified qualified) {
        Provider provider = getProvider(qualified);
        if (provider == null) {
            return null;
        }
        return provider.get();
    }

    Set setOf(Qualified qualified) {
        return (Set) setOfProvider(qualified).get();
    }
}
