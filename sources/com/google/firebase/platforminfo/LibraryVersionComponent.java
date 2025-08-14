package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;

public abstract class LibraryVersionComponent {

    public interface VersionExtractor {
        String extract(Object obj);
    }

    public static Component create(String str, String str2) {
        return Component.intoSet(LibraryVersion.create(str, str2), LibraryVersion.class);
    }

    public static Component fromContext(String str, VersionExtractor versionExtractor) {
        return Component.intoSetBuilder(LibraryVersion.class).add(Dependency.required(Context.class)).factory(new LibraryVersionComponent$$ExternalSyntheticLambda0(str, versionExtractor)).build();
    }
}
