package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p52 {
    public final int a;
    public final long b;

    public p52(long j, int i, int i2) {
        switch (i2) {
            case 1:
                this.a = i;
                this.b = j;
                break;
            default:
                r26.c(j >= 0);
                this.a = i;
                this.b = j;
                break;
        }
    }

    public static p52 a(v71 v71Var, jx2 jx2Var) {
        v71Var.d(0, jx2Var.a, 8);
        jx2Var.G(0);
        return new p52(jx2Var.l(), jx2Var.g(), 1);
    }
}
