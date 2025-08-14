package com.facebook.react;

import com.facebook.infer.annotation.Assertions;
import com.facebook.react.bridge.CxxModuleWrapper;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class ReactPackageTurboModuleManagerDelegate extends TurboModuleManagerDelegate {
    private final List mModuleProviders = new ArrayList();
    private final Map mPackageModuleInfos = new HashMap();
    private final boolean mShouldEnableLegacyModuleInterop;
    private final boolean mShouldRouteTurboModulesThroughLegacyModuleInterop;

    interface ModuleProvider {
        NativeModule getModule(String str);
    }

    protected ReactPackageTurboModuleManagerDelegate(ReactApplicationContext reactApplicationContext, List list) {
        ReactModuleInfo reactModuleInfo;
        ReactApplicationContext reactApplicationContext2 = reactApplicationContext;
        boolean z = true;
        boolean z2 = ReactFeatureFlags.enableBridgelessArchitecture && ReactFeatureFlags.unstable_useTurboModuleInterop;
        this.mShouldEnableLegacyModuleInterop = z2;
        this.mShouldRouteTurboModulesThroughLegacyModuleInterop = (!z2 || !ReactFeatureFlags.unstable_useTurboModuleInteropForAllTurboModules) ? false : z;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReactPackage reactPackage = (ReactPackage) it.next();
            if (reactPackage instanceof TurboReactPackage) {
                TurboReactPackage turboReactPackage = (TurboReactPackage) reactPackage;
                ReactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda0 reactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda0 = new ReactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda0(turboReactPackage, reactApplicationContext2);
                this.mModuleProviders.add(reactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda0);
                this.mPackageModuleInfos.put(reactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda0, turboReactPackage.getReactModuleInfoProvider().getReactModuleInfos());
            } else {
                boolean shouldSupportLegacyPackages = shouldSupportLegacyPackages();
                boolean shouldSupportLegacyPackages2 = shouldSupportLegacyPackages();
                if (shouldSupportLegacyPackages()) {
                    List<NativeModule> createNativeModules = reactPackage.createNativeModules(reactApplicationContext2);
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    for (NativeModule nativeModule : createNativeModules) {
                        Class<?> cls = nativeModule.getClass();
                        ReactModule reactModule = (ReactModule) cls.getAnnotation(ReactModule.class);
                        String name = reactModule != null ? reactModule.name() : nativeModule.getName();
                        Class<TurboModule> cls2 = TurboModule.class;
                        if (reactModule != null) {
                            reactModuleInfo = new ReactModuleInfo(name, cls.getName(), reactModule.canOverrideExistingModule(), true, reactModule.isCxxModule(), cls2.isAssignableFrom(cls));
                        } else {
                            reactModuleInfo = new ReactModuleInfo(name, cls.getName(), nativeModule.canOverrideExistingModule(), true, CxxModuleWrapper.class.isAssignableFrom(cls), cls2.isAssignableFrom(cls));
                        }
                        hashMap2.put(name, reactModuleInfo);
                        hashMap.put(name, nativeModule);
                    }
                    ReactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda1 reactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda1 = new ReactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda1(hashMap);
                    this.mModuleProviders.add(reactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda1);
                    this.mPackageModuleInfos.put(reactPackageTurboModuleManagerDelegate$$ExternalSyntheticLambda1, hashMap2);
                }
            }
        }
    }

    public boolean unstable_shouldEnableLegacyModuleInterop() {
        return this.mShouldEnableLegacyModuleInterop;
    }

    public boolean unstable_shouldRouteTurboModulesThroughLegacyModuleInterop() {
        return this.mShouldRouteTurboModulesThroughLegacyModuleInterop;
    }

    public TurboModule getModule(String str) {
        NativeModule module;
        NativeModule nativeModule = null;
        for (ModuleProvider moduleProvider : this.mModuleProviders) {
            try {
                ReactModuleInfo reactModuleInfo = (ReactModuleInfo) ((Map) this.mPackageModuleInfos.get(moduleProvider)).get(str);
                if (reactModuleInfo != null && reactModuleInfo.isTurboModule()) {
                    if ((nativeModule == null || reactModuleInfo.canOverrideExistingModule()) && (module = moduleProvider.getModule(str)) != null) {
                        nativeModule = module;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        return (TurboModule) nativeModule;
    }

    public boolean unstable_isModuleRegistered(String str) {
        for (ModuleProvider moduleProvider : this.mModuleProviders) {
            ReactModuleInfo reactModuleInfo = (ReactModuleInfo) ((Map) this.mPackageModuleInfos.get(moduleProvider)).get(str);
            if (reactModuleInfo != null && reactModuleInfo.isTurboModule()) {
                return true;
            }
        }
        return false;
    }

    public boolean unstable_isLegacyModuleRegistered(String str) {
        for (ModuleProvider moduleProvider : this.mModuleProviders) {
            ReactModuleInfo reactModuleInfo = (ReactModuleInfo) ((Map) this.mPackageModuleInfos.get(moduleProvider)).get(str);
            if (reactModuleInfo != null && !reactModuleInfo.isTurboModule()) {
                return true;
            }
        }
        return false;
    }

    public NativeModule getLegacyModule(String str) {
        NativeModule module;
        if (!unstable_shouldEnableLegacyModuleInterop()) {
            return null;
        }
        NativeModule nativeModule = null;
        for (ModuleProvider moduleProvider : this.mModuleProviders) {
            try {
                ReactModuleInfo reactModuleInfo = (ReactModuleInfo) ((Map) this.mPackageModuleInfos.get(moduleProvider)).get(str);
                if (reactModuleInfo != null && !reactModuleInfo.isTurboModule()) {
                    if ((nativeModule == null || reactModuleInfo.canOverrideExistingModule()) && (module = moduleProvider.getModule(str)) != null) {
                        nativeModule = module;
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        if (!(!(nativeModule instanceof TurboModule))) {
            return null;
        }
        return nativeModule;
    }

    public List getEagerInitModuleNames() {
        ArrayList arrayList = new ArrayList();
        for (ModuleProvider moduleProvider : this.mModuleProviders) {
            for (ReactModuleInfo reactModuleInfo : ((Map) this.mPackageModuleInfos.get(moduleProvider)).values()) {
                if (reactModuleInfo.isTurboModule() && reactModuleInfo.needsEagerInit()) {
                    arrayList.add(reactModuleInfo.name());
                }
            }
        }
        return arrayList;
    }

    private boolean shouldSupportLegacyPackages() {
        return unstable_shouldEnableLegacyModuleInterop();
    }

    public static abstract class Builder {
        private ReactApplicationContext mContext;
        private List mPackages;

        /* access modifiers changed from: protected */
        public abstract ReactPackageTurboModuleManagerDelegate build(ReactApplicationContext reactApplicationContext, List list);

        public Builder setPackages(List list) {
            this.mPackages = new ArrayList(list);
            return this;
        }

        public Builder setReactApplicationContext(ReactApplicationContext reactApplicationContext) {
            this.mContext = reactApplicationContext;
            return this;
        }

        public ReactPackageTurboModuleManagerDelegate build() {
            Assertions.assertNotNull(this.mContext, "The ReactApplicationContext must be provided to create ReactPackageTurboModuleManagerDelegate");
            Assertions.assertNotNull(this.mPackages, "A set of ReactPackages must be provided to create ReactPackageTurboModuleManagerDelegate");
            return build(this.mContext, this.mPackages);
        }
    }
}
