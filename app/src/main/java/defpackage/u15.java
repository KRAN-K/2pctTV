package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u15 implements x20 {
    public final x20 R;
    public final w15 S;
    public final x15 T;
    public final v15 U;

    public u15(x20 x20Var, v15 v15Var, ki2 ki2Var) {
        this.R = x20Var;
        this.U = v15Var;
        this.S = new w15(x20Var.f());
        this.T = new x15(x20Var.n());
    }

    @Override // defpackage.tv4
    public final void b(uv4 uv4Var) {
        a96.a();
        this.U.b(uv4Var);
    }

    @Override // defpackage.tv4
    public final void d(uv4 uv4Var) {
        a96.a();
        this.U.d(uv4Var);
    }

    @Override // defpackage.x20
    public final ht2 e() {
        return this.R.e();
    }

    @Override // defpackage.x20
    public final k20 f() {
        return this.S;
    }

    @Override // defpackage.tv4
    public final void h(uv4 uv4Var) {
        a96.a();
        this.U.h(uv4Var);
    }

    @Override // defpackage.x20
    public final void j(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.x20
    public final void k(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.x20
    public final boolean l() {
        return false;
    }

    @Override // defpackage.x20
    public final v20 n() {
        return this.T;
    }

    @Override // defpackage.tv4
    public final void o(uv4 uv4Var) {
        a96.a();
        this.U.o(uv4Var);
    }
}
