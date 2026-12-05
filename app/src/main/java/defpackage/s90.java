package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s90 implements no3 {
    public final u90 R;
    public final mo3 S;
    public final int T;
    public boolean U;
    public final /* synthetic */ u90 V;

    public s90(u90 u90Var, u90 u90Var2, mo3 mo3Var, int i) {
        this.V = u90Var;
        this.R = u90Var2;
        this.S = mo3Var;
        this.T = i;
    }

    public final void b() {
        if (this.U) {
            return;
        }
        u90 u90Var = this.V;
        fj2 fj2Var = u90Var.X;
        int[] iArr = u90Var.S;
        int i = this.T;
        fj2Var.a(iArr[i], u90Var.T[i], 0, null, u90Var.k0);
        this.U = true;
    }

    @Override // defpackage.no3
    public final boolean f() {
        u90 u90Var = this.V;
        return !u90Var.v() && this.S.q(u90Var.n0);
    }

    @Override // defpackage.no3
    public final int k(long j) throws Throwable {
        u90 u90Var = this.V;
        if (u90Var.v()) {
            return 0;
        }
        boolean z = u90Var.n0;
        mo3 mo3Var = this.S;
        int iO = mo3Var.o(j, z);
        ds dsVar = u90Var.m0;
        if (dsVar != null) {
            iO = Math.min(iO, dsVar.c(this.T + 1) - mo3Var.m());
        }
        mo3Var.z(iO);
        if (iO > 0) {
            b();
        }
        return iO;
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        u90 u90Var = this.V;
        if (u90Var.v()) {
            return -3;
        }
        ds dsVar = u90Var.m0;
        mo3 mo3Var = this.S;
        if (dsVar != null && dsVar.c(this.T + 1) <= mo3Var.m()) {
            return -3;
        }
        b();
        return mo3Var.v(rt0Var, io0Var, i, u90Var.n0);
    }

    @Override // defpackage.no3
    public final void a() {
    }
}
