package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cw3 implements u71 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public int e;
    public w71 f;
    public dj4 g;

    public cw3(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        int i = this.e;
        if (i != 1) {
            if (i == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        dj4 dj4Var = this.g;
        dj4Var.getClass();
        int iC = dj4Var.c(v71Var, 1024, true);
        if (iC != -1) {
            this.d += iC;
            return 0;
        }
        this.e = 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        int i = this.b;
        int i2 = this.a;
        r26.g((i2 == -1 || i == -1) ? false : true);
        jx2 jx2Var = new jx2(i);
        ((mq0) v71Var).j(jx2Var.a, 0, i, false);
        return jx2Var.A() == i2;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = 1;
            this.d = 0;
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.f = w71Var;
        dj4 dj4VarZ = w71Var.z(1024, 4);
        this.g = dj4VarZ;
        lc1 lc1Var = new lc1();
        lc1Var.l = nl2.n(this.c);
        cd2.x(lc1Var, dj4VarZ);
        this.f.r();
        this.f.A(new iw3());
        this.e = 1;
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
