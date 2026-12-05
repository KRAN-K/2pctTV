package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ma2 extends o90 {
    public final long a0;

    public ma2(bn0 bn0Var, in0 in0Var, mc1 mc1Var, int i, Object obj, long j, long j2, long j3) {
        super(bn0Var, in0Var, 1, mc1Var, i, obj, j, j2);
        mc1Var.getClass();
        this.a0 = j3;
    }

    public long a() {
        long j = this.a0;
        if (j != -1) {
            return j + 1;
        }
        return -1L;
    }

    public abstract boolean b();
}
