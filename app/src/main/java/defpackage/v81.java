package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v81 implements Comparator {
    public final /* synthetic */ be2 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ boolean U;

    public v81(be2 be2Var, int i, int i2, boolean z) {
        this.R = be2Var;
        this.S = i;
        this.T = i2;
        this.U = z;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.R.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        int i = this.T;
        boolean z = this.U;
        int iC = z81.c(i, z, (h81) obj2);
        int i2 = this.S;
        return d76.b(Integer.valueOf(Math.min(iC, i2)), Integer.valueOf(Math.min(z81.c(i, z, (h81) obj), i2)));
    }
}
