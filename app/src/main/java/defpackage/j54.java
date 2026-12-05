package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j54 extends zs0 {
    public final zz o;
    public wz p;
    public zs0 q;
    public l54 r;

    public j54(Size size, int i) {
        super(size, i);
        this.o = f56.a(new li2(this, 15));
    }

    @Override // defpackage.zs0
    public final void a() {
        super.a();
        a96.d(new g54(this, 2));
    }

    @Override // defpackage.zs0
    public final s42 f() {
        return this.o;
    }

    public final boolean g(zs0 zs0Var, Runnable runnable) {
        boolean z;
        Size size = this.h;
        a96.a();
        zs0Var.getClass();
        int i = zs0Var.i;
        Size size2 = zs0Var.h;
        zs0 zs0Var2 = this.q;
        if (zs0Var2 == zs0Var) {
            return false;
        }
        n26.f("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", zs0Var2 == null);
        n26.a("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i2 = this.i;
        n26.a("The provider's format(" + i2 + ") must match the parent(" + i + ")", i2 == i);
        synchronized (this.a) {
            z = this.c;
        }
        n26.f("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.q = zs0Var;
        di5.g(true, zs0Var.c(), this.p, a66.a());
        zs0Var.d();
        di5.f(this.e).a(new h54(zs0Var, 1), a66.a());
        di5.f(zs0Var.g).a(runnable, a66.d());
        return true;
    }
}
