package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l70 extends k34 implements Comparable {
    public long c0;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l70 l70Var = (l70) obj;
        if (c(4) != l70Var.c(4)) {
            return c(4) ? 1 : -1;
        }
        long j = this.X - l70Var.X;
        if (j == 0) {
            j = this.c0 - l70Var.c0;
            if (j == 0) {
                return 0;
            }
        }
        return j > 0 ? 1 : -1;
    }
}
