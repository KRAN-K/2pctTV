package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class us3 implements no3 {
    public final ts3 R;
    public final int S;

    public us3(ts3 ts3Var, int i) {
        this.R = ts3Var;
        this.S = i;
    }

    @Override // defpackage.no3
    public final void a() {
        ws3 ws3Var = this.R.R;
        no3 no3Var = ws3Var.a0[this.S];
        int i = lw4.a;
        no3Var.a();
    }

    @Override // defpackage.no3
    public final boolean f() {
        ws3 ws3Var = this.R.R;
        no3 no3Var = ws3Var.a0[this.S];
        int i = lw4.a;
        return no3Var.f();
    }

    @Override // defpackage.no3
    public final int k(long j) {
        ts3 ts3Var = this.R;
        ws3 ws3Var = ts3Var.R;
        ws3Var.getClass();
        long jG = r66.g(j, ts3Var.S, ws3Var.V);
        no3 no3Var = ws3Var.a0[this.S];
        int i = lw4.a;
        return no3Var.k(jG);
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        xc2 xc2Var;
        xc2 xc2Var2;
        ts3 ts3Var = this.R;
        fj2 fj2Var = ts3Var.T;
        ws3 ws3Var = ts3Var.R;
        long jA = ws3Var.a(ts3Var, ws3Var.R.q());
        no3[] no3VarArr = ws3Var.a0;
        int i2 = this.S;
        no3 no3Var = no3VarArr[i2];
        int i3 = lw4.a;
        int iL = no3Var.l(rt0Var, io0Var, i | 5);
        long jA2 = ws3Var.a(ts3Var, io0Var.X);
        if ((iL == -4 && jA2 == Long.MIN_VALUE) || (iL == -3 && jA == Long.MIN_VALUE && !io0Var.W)) {
            boolean[] zArr = ts3Var.X;
            if (!zArr[i2] && (xc2Var2 = ws3Var.b0[i2]) != null) {
                zArr[i2] = true;
                fj2Var.b(xs3.l(ts3Var, xc2Var2, ws3Var.V));
            }
            io0Var.x();
            io0Var.a(4);
            return -4;
        }
        if (iL == -4) {
            boolean[] zArr2 = ts3Var.X;
            if (!zArr2[i2] && (xc2Var = ws3Var.b0[i2]) != null) {
                zArr2[i2] = true;
                fj2Var.b(xs3.l(ts3Var, xc2Var, ws3Var.V));
            }
            ws3Var.a0[i2].l(rt0Var, io0Var, i);
            io0Var.X = jA2;
        }
        return iL;
    }
}
