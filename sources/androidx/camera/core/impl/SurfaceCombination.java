package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;

public final class SurfaceCombination {
    private final List mSurfaceConfigList = new ArrayList();

    private static void generateArrangements(List list, int i, int[] iArr, int i2) {
        boolean z;
        if (i2 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= i2) {
                    z = false;
                    break;
                } else if (i3 == iArr[i4]) {
                    z = true;
                    break;
                } else {
                    i4++;
                }
            }
            if (!z) {
                iArr[i2] = i3;
                generateArrangements(list, i, iArr, i2 + 1);
            }
        }
    }

    public boolean addSurfaceConfig(SurfaceConfig surfaceConfig) {
        return this.mSurfaceConfigList.add(surfaceConfig);
    }

    public boolean isSupported(List list) {
        if (list.isEmpty()) {
            return true;
        }
        if (list.size() > this.mSurfaceConfigList.size()) {
            return false;
        }
        for (int[] iArr : getElementsArrangements(this.mSurfaceConfigList.size())) {
            boolean z = true;
            int i = 0;
            while (i < this.mSurfaceConfigList.size() && (iArr[i] >= list.size() || ((z = z & ((SurfaceConfig) this.mSurfaceConfigList.get(i)).isSupported((SurfaceConfig) list.get(iArr[i])))))) {
                i++;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    private List getElementsArrangements(int i) {
        ArrayList arrayList = new ArrayList();
        generateArrangements(arrayList, i, new int[i], 0);
        return arrayList;
    }
}
