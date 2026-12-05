package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ds extends ma2 {
    public final long b0;
    public final long c0;
    public sp5 d0;
    public int[] e0;

    public ds(bn0 bn0Var, in0 in0Var, mc1 mc1Var, int i, Object obj, long j, long j2, long j3, long j4, long j5) {
        super(bn0Var, in0Var, mc1Var, i, obj, j, j2, j5);
        this.b0 = j3;
        this.c0 = j4;
    }

    public final int c(int i) {
        int[] iArr = this.e0;
        r26.h(iArr);
        return iArr[i];
    }
}
