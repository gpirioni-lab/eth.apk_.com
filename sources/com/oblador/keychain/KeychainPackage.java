package com.oblador.keychain;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Collections;
import java.util.List;

public class KeychainPackage implements ReactPackage {
    private final KeychainModuleBuilder builder;

    public KeychainPackage() {
        this(new KeychainModuleBuilder());
    }

    public KeychainPackage(KeychainModuleBuilder keychainModuleBuilder) {
        this.builder = keychainModuleBuilder;
    }

    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        return Collections.singletonList(this.builder.withReactContext(reactApplicationContext).build());
    }

    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
