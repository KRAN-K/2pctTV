package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tq3 implements dl4 {
    public final sq3 a;
    public final jx2 b = new jx2(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public tq3(sq3 sq3Var) {
        this.a = sq3Var;
    }

    @Override // defpackage.dl4
    public final void a(int i, jx2 jx2Var) {
        int iU;
        boolean z = (i & 1) != 0;
        if (z) {
            iU = jx2Var.b + jx2Var.u();
        } else {
            iU = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            jx2Var.G(iU);
            this.d = 0;
        }
        while (jx2Var.a() > 0) {
            int i2 = this.d;
            jx2 jx2Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iU2 = jx2Var.u();
                    jx2Var.G(jx2Var.b - 1);
                    if (iU2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(jx2Var.a(), 3 - this.d);
                jx2Var.e(this.d, jx2Var2.a, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    jx2Var2.G(0);
                    jx2Var2.F(3);
                    jx2Var2.H(1);
                    int iU3 = jx2Var2.u();
                    int iU4 = jx2Var2.u();
                    this.e = (iU3 & 128) != 0;
                    int i4 = (((iU3 & 15) << 8) | iU4) + 3;
                    this.c = i4;
                    byte[] bArr = jx2Var2.a;
                    if (bArr.length < i4) {
                        jx2Var2.b(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(jx2Var.a(), this.c - this.d);
                jx2Var.e(this.d, jx2Var2.a, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        jx2Var2.F(i6);
                    } else {
                        if (lw4.k(0, jx2Var2.a, i6, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        jx2Var2.F(this.c - 4);
                    }
                    jx2Var2.G(0);
                    this.a.b(jx2Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.dl4
    public final void c(xb4 xb4Var, w71 w71Var, cl4 cl4Var) {
        this.a.c(xb4Var, w71Var, cl4Var);
        this.f = true;
    }

    @Override // defpackage.dl4
    public final void d() {
        this.f = true;
    }
}
