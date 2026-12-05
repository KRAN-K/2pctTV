package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tr0 implements vq3 {
    public final /* synthetic */ ur0 a;

    public tr0(ur0 ur0Var) {
        this.a = ur0Var;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        ur0 ur0Var = this.a;
        long j2 = (((long) ur0Var.U.i) * j) / 1000000;
        long j3 = ur0Var.S;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j2);
        long j4 = ur0Var.T;
        xq3 xq3Var = new xq3(j, lw4.i((bigIntegerValueOf.multiply(BigInteger.valueOf(j4 - j3)).divide(BigInteger.valueOf(ur0Var.W)).longValue() + j3) - 30000, ur0Var.S, j4 - 1));
        return new uq3(xq3Var, xq3Var);
    }

    @Override // defpackage.vq3
    public final long k() {
        ur0 ur0Var = this.a;
        return (ur0Var.W * 1000000) / ((long) ur0Var.U.i);
    }
}
