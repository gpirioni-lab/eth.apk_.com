package com.google.firebase.messaging;

import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.Qualified;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class FirebaseMessagingRegistrar$$ExternalSyntheticLambda0 implements ComponentFactory {
    public final /* synthetic */ Qualified f$0;

    public /* synthetic */ FirebaseMessagingRegistrar$$ExternalSyntheticLambda0(Qualified qualified) {
        this.f$0 = qualified;
    }

    public final Object create(ComponentContainer componentContainer) {
        return MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver$$ExternalSyntheticThrowCCEIfNotNull0.m(componentContainer.get(FirebaseInstanceIdInternal.class));
    }
}
