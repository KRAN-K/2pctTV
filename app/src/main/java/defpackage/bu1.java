package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bu1 implements vq3 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final boolean d;

    public bu1(long[] jArr, long[] jArr2, long j) {
        r26.c(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.d = z;
        if (!z || jArr2[0] <= 0) {
            this.a = jArr;
            this.b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.a = jArr3;
            long[] jArr4 = new long[i];
            this.b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.c = j;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return this.d;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        if (!this.d) {
            xq3 xq3Var = xq3.c;
            return new uq3(xq3Var, xq3Var);
        }
        long[] jArr = this.b;
        int iE = lw4.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.a;
        xq3 xq3Var2 = new xq3(j2, jArr2[iE]);
        if (j2 == j || iE == jArr.length - 1) {
            return new uq3(xq3Var2, xq3Var2);
        }
        int i = iE + 1;
        return new uq3(xq3Var2, new xq3(jArr[i], jArr2[i]));
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.c;
    }
}
