package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sb0 implements no3 {
    public final no3 R;
    public boolean S;
    public final /* synthetic */ tb0 T;

    public sb0(tb0 tb0Var, no3 no3Var) {
        this.T = tb0Var;
        this.R = no3Var;
    }

    @Override // defpackage.no3
    public final void a() {
        this.R.a();
    }

    @Override // defpackage.no3
    public final boolean f() {
        return !this.T.a() && this.R.f();
    }

    @Override // defpackage.no3
    public final int k(long j) {
        if (this.T.a()) {
            return -3;
        }
        return this.R.k(j);
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        tb0 tb0Var = this.T;
        if (tb0Var.a()) {
            return -3;
        }
        if (this.S) {
            io0Var.S = 4;
            return -4;
        }
        long jQ = tb0Var.q();
        int iL = this.R.l(rt0Var, io0Var, i);
        if (iL != -5) {
            long j = tb0Var.W;
            if (j == Long.MIN_VALUE || ((iL != -4 || io0Var.X < j) && !(iL == -3 && jQ == Long.MIN_VALUE && !io0Var.W))) {
                return iL;
            }
            io0Var.x();
            io0Var.S = 4;
            this.S = true;
            return -4;
        }
        mc1 mc1Var = (mc1) rt0Var.T;
        mc1Var.getClass();
        int i2 = mc1Var.E;
        int i3 = mc1Var.D;
        if (i3 == 0 && i2 == 0) {
            return -5;
        }
        if (tb0Var.V != 0) {
            i3 = 0;
        }
        if (tb0Var.W != Long.MIN_VALUE) {
            i2 = 0;
        }
        lc1 lc1VarA = mc1Var.a();
        lc1VarA.C = i3;
        lc1VarA.D = i2;
        rt0Var.T = new mc1(lc1VarA);
        return -5;
    }
}
