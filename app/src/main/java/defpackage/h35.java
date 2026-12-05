package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h35 implements vq3 {
    public final ei a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public h35(ei eiVar, int i, long j, long j2) {
        this.a = eiVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) eiVar.U);
        this.d = j3;
        this.e = b(j3);
    }

    public final long b(long j) {
        long j2 = j * ((long) this.b);
        long j3 = this.a.T;
        int i = lw4.a;
        return lw4.Y(j2, 1000000L, j3, RoundingMode.FLOOR);
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        ei eiVar = this.a;
        long j2 = (((long) eiVar.T) * j) / (((long) this.b) * 1000000);
        long j3 = this.d;
        long jI = lw4.i(j2, 0L, j3 - 1);
        long j4 = ((long) eiVar.U) * jI;
        long j5 = this.c;
        long jB = b(jI);
        xq3 xq3Var = new xq3(jB, j4 + j5);
        if (jB >= j || jI == j3 - 1) {
            return new uq3(xq3Var, xq3Var);
        }
        long j6 = jI + 1;
        return new uq3(xq3Var, new xq3(b(j6), (((long) eiVar.U) * j6) + j5));
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.e;
    }
}
