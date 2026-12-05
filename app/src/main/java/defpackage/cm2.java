package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cm2 implements zq3 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public cm2(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? lw4.Q(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair b(long[] jArr, long[] jArr2, long j) {
        int iE = lw4.e(jArr, j, true);
        long j2 = jArr[iE];
        long j3 = jArr2[iE];
        int i = iE + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.zq3
    public final long a(long j) {
        return lw4.Q(((Long) b(this.a, this.b, j).second).longValue());
    }

    @Override // defpackage.zq3
    public final long c() {
        return -1L;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        Pair pairB = b(this.b, this.a, lw4.e0(lw4.i(j, 0L, this.c)));
        xq3 xq3Var = new xq3(lw4.Q(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue());
        return new uq3(xq3Var, xq3Var);
    }

    @Override // defpackage.zq3
    public final int j() {
        return -2147483647;
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.c;
    }
}
