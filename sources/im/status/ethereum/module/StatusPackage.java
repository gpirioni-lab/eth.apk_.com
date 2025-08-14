package im.status.ethereum.module;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StatusPackage.kt */
public final class StatusPackage implements ReactPackage {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private final boolean rootedDevice;

    public StatusPackage(boolean z) {
        this.rootedDevice = z;
    }

    /* compiled from: StatusPackage.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getImageTLSCert() {
            return StatusBackendClient.Companion.executeStatusGoRequestWithResult("ImageServerTLSCert", "", StatusPackage$Companion$getImageTLSCert$1.INSTANCE);
        }
    }

    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new StatusModule(reactApplicationContext, this.rootedDevice));
        arrayList.add(new AccountManager(reactApplicationContext));
        arrayList.add(new EncryptionUtils(reactApplicationContext));
        arrayList.add(new DatabaseManager(reactApplicationContext));
        arrayList.add(new UIHelper(reactApplicationContext));
        arrayList.add(new LogManager(reactApplicationContext));
        arrayList.add(new Utils(reactApplicationContext));
        arrayList.add(new NetworkManager(reactApplicationContext));
        arrayList.add(new MailManager(reactApplicationContext));
        arrayList.add(new RNSelectableTextInputModule(reactApplicationContext));
        arrayList.add(new StatusBackendClient(reactApplicationContext));
        return arrayList;
    }

    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        return CollectionsKt__CollectionsJVMKt.listOf(new RNSelectableTextInputViewManager());
    }
}
