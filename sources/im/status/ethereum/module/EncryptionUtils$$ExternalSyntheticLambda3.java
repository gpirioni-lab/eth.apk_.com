package im.status.ethereum.module;

import java.util.function.Supplier;

/* compiled from: R8$$SyntheticClass */
public final /* synthetic */ class EncryptionUtils$$ExternalSyntheticLambda3 implements Supplier {
    public final /* synthetic */ String f$0;
    public final /* synthetic */ String f$1;
    public final /* synthetic */ String f$2;

    public /* synthetic */ EncryptionUtils$$ExternalSyntheticLambda3(String str, String str2, String str3) {
        this.f$0 = str;
        this.f$1 = str2;
        this.f$2 = str3;
    }

    public final Object get() {
        return EncryptionUtils.signTypedDataV4$lambda$8(this.f$0, this.f$1, this.f$2);
    }
}
