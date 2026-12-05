package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xt implements vq3 {
    public final zt a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public xt(zt ztVar, long j, long j2, long j3, long j4, long j5) {
        this.a = ztVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        xq3 xq3Var = new xq3(j, yt.a(this.a.b(j), 0L, this.c, this.d, this.e, this.f));
        return new uq3(xq3Var, xq3Var);
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.b;
    }
}
