package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qc3 implements no3 {
    public final int R;
    public final /* synthetic */ sc3 S;

    public qc3(sc3 sc3Var, int i) {
        this.S = sc3Var;
        this.R = i;
    }

    @Override // defpackage.no3
    public final void a() throws IOException {
        int i = this.R;
        sc3 sc3Var = this.S;
        sc3Var.k0[i].s();
        a62 a62Var = sc3Var.c0;
        int iM = sc3Var.U.m(sc3Var.u0);
        IOException iOException = a62Var.c;
        if (iOException != null) {
            throw iOException;
        }
        w52 w52Var = a62Var.b;
        if (w52Var != null) {
            if (iM == Integer.MIN_VALUE) {
                iM = w52Var.R;
            }
            IOException iOException2 = w52Var.V;
            if (iOException2 != null && w52Var.W > iM) {
                throw iOException2;
            }
        }
    }

    @Override // defpackage.no3
    public final boolean f() {
        sc3 sc3Var = this.S;
        return !sc3Var.B() && sc3Var.k0[this.R].q(sc3Var.D0);
    }

    @Override // defpackage.no3
    public final int k(long j) throws Throwable {
        sc3 sc3Var = this.S;
        if (sc3Var.B()) {
            return 0;
        }
        int i = this.R;
        sc3Var.v(i);
        mo3 mo3Var = sc3Var.k0[i];
        int iO = mo3Var.o(j, sc3Var.D0);
        mo3Var.z(iO);
        if (iO == 0) {
            sc3Var.w(i);
        }
        return iO;
    }

    @Override // defpackage.no3
    public final int l(rt0 rt0Var, io0 io0Var, int i) {
        sc3 sc3Var = this.S;
        if (sc3Var.B()) {
            return -3;
        }
        int i2 = this.R;
        sc3Var.v(i2);
        int iV = sc3Var.k0[i2].v(rt0Var, io0Var, i, sc3Var.D0);
        if (iV == -3) {
            sc3Var.w(i2);
        }
        return iV;
    }
}
