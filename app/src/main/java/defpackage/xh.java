package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xh extends zh {
    public final long T;
    public final ArrayList U;
    public final ArrayList V;

    public xh(int i, long j) {
        super(i, 0);
        this.T = j;
        this.U = new ArrayList();
        this.V = new ArrayList();
    }

    @Override // defpackage.zh
    public final String toString() {
        return zh.b(this.S) + " leaves: " + Arrays.toString(this.U.toArray()) + " containers: " + Arrays.toString(this.V.toArray());
    }

    public final xh x(int i) {
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            xh xhVar = (xh) arrayList.get(i2);
            if (xhVar.S == i) {
                return xhVar;
            }
        }
        return null;
    }

    public final yh y(int i) {
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            yh yhVar = (yh) arrayList.get(i2);
            if (yhVar.S == i) {
                return yhVar;
            }
        }
        return null;
    }
}
