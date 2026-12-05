package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v70 extends bk4 {
    public boolean a = false;
    public final ViewGroup b;

    public v70(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.bk4, defpackage.zj4
    public final void b() {
        mc6.e(this.b, false);
    }

    @Override // defpackage.zj4
    public final void c(ak4 ak4Var) {
        if (!this.a) {
            mc6.e(this.b, false);
        }
        ak4Var.z(this);
    }

    @Override // defpackage.bk4, defpackage.zj4
    public final void e() {
        mc6.e(this.b, true);
    }

    @Override // defpackage.bk4, defpackage.zj4
    public final void f(ak4 ak4Var) {
        mc6.e(this.b, false);
        this.a = true;
    }
}
