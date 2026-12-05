package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r84 implements Comparable {
    public final int R;
    public final int S;
    public final String T;
    public final String U;

    public r84(int i, int i2, String str, String str2) {
        this.R = i;
        this.S = i2;
        this.T = str;
        this.U = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r84 r84Var = (r84) obj;
        xv1.f(r84Var, "other");
        int i = this.R - r84Var.R;
        return i == 0 ? this.S - r84Var.S : i;
    }
}
