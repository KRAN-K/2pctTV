package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ww4 implements zq3 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final int e;

    public ww4(long[] jArr, long[] jArr2, long j, long j2, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // defpackage.zq3
    public final long a(long j) {
        return this.a[lw4.e(this.b, j, true)];
    }

    @Override // defpackage.zq3
    public final long c() {
        return this.d;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        long[] jArr = this.a;
        int iE = lw4.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.b;
        xq3 xq3Var = new xq3(j2, jArr2[iE]);
        if (j2 >= j || iE == jArr.length - 1) {
            return new uq3(xq3Var, xq3Var);
        }
        int i = iE + 1;
        return new uq3(xq3Var, new xq3(jArr[i], jArr2[i]));
    }

    @Override // defpackage.zq3
    public final int j() {
        return this.e;
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.c;
    }
}
