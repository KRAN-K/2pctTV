package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vk2 implements p71 {
    public final p71 a;
    public final aj4 b;

    public vk2(p71 p71Var, aj4 aj4Var) {
        this.a = p71Var;
        this.b = aj4Var;
    }

    @Override // defpackage.p71
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // defpackage.p71
    public final void b(long j, long j2, long j3, List list, na2[] na2VarArr) {
        this.a.b(j, j2, j3, list, na2VarArr);
    }

    @Override // defpackage.p71
    public final aj4 c() {
        return this.b;
    }

    @Override // defpackage.p71
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.p71
    public final int e(mc1 mc1Var) {
        return this.a.u(this.b.a(mc1Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk2)) {
            return false;
        }
        vk2 vk2Var = (vk2) obj;
        return this.a.equals(vk2Var.a) && this.b.equals(vk2Var.b);
    }

    @Override // defpackage.p71
    public final boolean f(long j, o90 o90Var, List list) {
        return this.a.f(j, o90Var, list);
    }

    @Override // defpackage.p71
    public final void g(boolean z) {
        this.a.g(z);
    }

    @Override // defpackage.p71
    public final mc1 h(int i) {
        return this.b.d[this.a.j(i)];
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.p71
    public final void i() {
        this.a.i();
    }

    @Override // defpackage.p71
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // defpackage.p71
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // defpackage.p71
    public final void l() {
        this.a.l();
    }

    @Override // defpackage.p71
    public final int length() {
        return this.a.length();
    }

    @Override // defpackage.p71
    public final int m() {
        return this.a.m();
    }

    @Override // defpackage.p71
    public final mc1 n() {
        return this.b.d[this.a.m()];
    }

    @Override // defpackage.p71
    public final int o() {
        return this.a.o();
    }

    @Override // defpackage.p71
    public final boolean p(int i, long j) {
        return this.a.p(i, j);
    }

    @Override // defpackage.p71
    public final void q(float f) {
        this.a.q(f);
    }

    @Override // defpackage.p71
    public final Object r() {
        return this.a.r();
    }

    @Override // defpackage.p71
    public final void s() {
        this.a.s();
    }

    @Override // defpackage.p71
    public final void t() {
        this.a.t();
    }

    @Override // defpackage.p71
    public final int u(int i) {
        return this.a.u(i);
    }
}
