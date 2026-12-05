package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mh0 implements zq3, vq3 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final int h;

    public mh0(long j, long j2, int i, int i2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / ((long) i);
        }
        this.h = i;
    }

    @Override // defpackage.zq3
    public final long a(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / ((long) this.e);
    }

    @Override // defpackage.zq3
    public final long c() {
        return -1L;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            xq3 xq3Var = new xq3(0L, j3);
            return new uq3(xq3Var, xq3Var);
        }
        int i = this.e;
        long j4 = this.c;
        long jMin = (((((long) i) * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = (Math.max(0L, jMax - j3) * 8000000) / ((long) i);
        xq3 xq3Var2 = new xq3(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new uq3(xq3Var2, new xq3((Math.max(0L, j5 - j3) * 8000000) / ((long) i), j5));
            }
        }
        return new uq3(xq3Var2, xq3Var2);
    }

    @Override // defpackage.zq3
    public final int j() {
        return this.h;
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.f;
    }
}
