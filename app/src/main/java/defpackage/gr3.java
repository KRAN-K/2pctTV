package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gr3 extends er3 {
    public final l65 j;
    public final l65 k;
    public final long l;

    public gr3(sf3 sf3Var, long j, long j2, long j3, long j4, long j5, List list, long j6, l65 l65Var, l65 l65Var2, long j7, long j8) {
        super(sf3Var, j, j2, j3, j5, list, j6, j7, j8);
        this.j = l65Var;
        this.k = l65Var2;
        this.l = j4;
    }

    @Override // defpackage.jr3
    public final sf3 a(bk3 bk3Var) {
        l65 l65Var = this.j;
        if (l65Var == null) {
            return this.a;
        }
        mc1 mc1Var = bk3Var.R;
        return new sf3(0L, -1L, l65Var.e(mc1Var.i, mc1Var.a, 0L, 0L));
    }

    @Override // defpackage.er3
    public final long d(long j) {
        List list = this.f;
        if (list != null) {
            return list.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == -9223372036854775807L) {
            return -1L;
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i = vt.a;
        return new BigDecimal(bigIntegerMultiply).divide(new BigDecimal(bigIntegerMultiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // defpackage.er3
    public final sf3 h(zj3 zj3Var, long j) {
        long j2 = this.d;
        List list = this.f;
        long j3 = list != null ? ((hr3) list.get((int) (j - j2))).a : (j - j2) * this.e;
        mc1 mc1Var = zj3Var.R;
        return new sf3(0L, -1L, this.k.e(mc1Var.i, mc1Var.a, j, j3));
    }
}
