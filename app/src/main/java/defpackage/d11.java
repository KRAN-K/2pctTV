package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d11 {
    public static final long[] e = new long[0];
    public final es3 a;
    public final my1 b;
    public long c;
    public final long[] d;

    public d11(es3 es3Var, my1 my1Var) {
        xv1.f(es3Var, "descriptor");
        this.a = es3Var;
        this.b = my1Var;
        int iE = es3Var.e();
        if (iE <= 64) {
            this.c = iE != 64 ? (-1) << iE : 0L;
            this.d = e;
            return;
        }
        this.c = 0L;
        int i = (iE - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iE & 63) != 0) {
            jArr[i - 1] = (-1) << iE;
        }
        this.d = jArr;
    }
}
