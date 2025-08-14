package com.th3rdwave.safeareacontext;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SafeAreaViewEdges.kt */
public final class SafeAreaViewEdges {
    private final SafeAreaViewEdgeModes bottom;
    private final SafeAreaViewEdgeModes left;
    private final SafeAreaViewEdgeModes right;
    private final SafeAreaViewEdgeModes top;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SafeAreaViewEdges)) {
            return false;
        }
        SafeAreaViewEdges safeAreaViewEdges = (SafeAreaViewEdges) obj;
        return this.top == safeAreaViewEdges.top && this.right == safeAreaViewEdges.right && this.bottom == safeAreaViewEdges.bottom && this.left == safeAreaViewEdges.left;
    }

    public int hashCode() {
        return (((((this.top.hashCode() * 31) + this.right.hashCode()) * 31) + this.bottom.hashCode()) * 31) + this.left.hashCode();
    }

    public String toString() {
        SafeAreaViewEdgeModes safeAreaViewEdgeModes = this.top;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes2 = this.right;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes3 = this.bottom;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes4 = this.left;
        return "SafeAreaViewEdges(top=" + safeAreaViewEdgeModes + ", right=" + safeAreaViewEdgeModes2 + ", bottom=" + safeAreaViewEdgeModes3 + ", left=" + safeAreaViewEdgeModes4 + ")";
    }

    public SafeAreaViewEdges(SafeAreaViewEdgeModes safeAreaViewEdgeModes, SafeAreaViewEdgeModes safeAreaViewEdgeModes2, SafeAreaViewEdgeModes safeAreaViewEdgeModes3, SafeAreaViewEdgeModes safeAreaViewEdgeModes4) {
        Intrinsics.checkNotNullParameter(safeAreaViewEdgeModes, "top");
        Intrinsics.checkNotNullParameter(safeAreaViewEdgeModes2, "right");
        Intrinsics.checkNotNullParameter(safeAreaViewEdgeModes3, "bottom");
        Intrinsics.checkNotNullParameter(safeAreaViewEdgeModes4, "left");
        this.top = safeAreaViewEdgeModes;
        this.right = safeAreaViewEdgeModes2;
        this.bottom = safeAreaViewEdgeModes3;
        this.left = safeAreaViewEdgeModes4;
    }

    public final SafeAreaViewEdgeModes getTop() {
        return this.top;
    }

    public final SafeAreaViewEdgeModes getRight() {
        return this.right;
    }

    public final SafeAreaViewEdgeModes getBottom() {
        return this.bottom;
    }

    public final SafeAreaViewEdgeModes getLeft() {
        return this.left;
    }
}
