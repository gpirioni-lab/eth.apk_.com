package okhttp3.tls.internal.der;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: certificates.kt */
public final class Extension {
    private final boolean critical;
    private final String id;
    private final Object value;

    public static /* synthetic */ Extension copy$default(Extension extension, String str, boolean z, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = extension.id;
        }
        if ((i & 2) != 0) {
            z = extension.critical;
        }
        if ((i & 4) != 0) {
            obj = extension.value;
        }
        return extension.copy(str, z, obj);
    }

    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.critical;
    }

    public final Object component3() {
        return this.value;
    }

    public final Extension copy(String str, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(str, "id");
        return new Extension(str, z, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Extension)) {
            return false;
        }
        Extension extension = (Extension) obj;
        return Intrinsics.areEqual(this.id, extension.id) && this.critical == extension.critical && Intrinsics.areEqual(this.value, extension.value);
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        boolean z = this.critical;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        Object obj = this.value;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "Extension(id=" + this.id + ", critical=" + this.critical + ", value=" + this.value + ')';
    }

    public Extension(String str, boolean z, Object obj) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.critical = z;
        this.value = obj;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getCritical() {
        return this.critical;
    }

    public final Object getValue() {
        return this.value;
    }
}
