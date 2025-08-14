package com.facebook.hermes.intl;

public abstract class LocaleIdentifier {
    static String canonicalizeLocaleId(String str) {
        return LocaleObject.createFromLocaleId(str).toCanonicalTag();
    }
}
