package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wi3 extends ff2 implements ti3 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public si3 l;
    public final /* synthetic */ yi3 n;
    public int j = -1;
    public int m = -1;

    public wi3(yi3 yi3Var, String str) {
        this.n = yi3Var;
        this.f = str;
    }

    @Override // defpackage.ti3
    public final int a() {
        return this.m;
    }

    @Override // defpackage.ti3
    public final void b(si3 si3Var) {
        vi3 vi3Var = new vi3(this);
        this.l = si3Var;
        int i = si3Var.e;
        si3Var.e = i + 1;
        int i2 = si3Var.d;
        si3Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        si3Var.b(11, i2, i, null, bundle);
        si3Var.h.put(i2, vi3Var);
        this.m = i;
        if (this.i) {
            si3Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                si3Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                si3Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // defpackage.ti3
    public final void c() {
        si3 si3Var = this.l;
        if (si3Var != null) {
            int i = this.m;
            int i2 = si3Var.d;
            si3Var.d = i2 + 1;
            si3Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // defpackage.gf2
    public final void d() {
        yi3 yi3Var = this.n;
        yi3Var.b0.remove(this);
        c();
        yi3Var.m();
    }

    @Override // defpackage.gf2
    public final void e() {
        this.i = true;
        si3 si3Var = this.l;
        if (si3Var != null) {
            si3Var.a(this.m);
        }
    }

    @Override // defpackage.gf2
    public final void f(int i) {
        si3 si3Var = this.l;
        if (si3Var != null) {
            si3Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // defpackage.gf2
    public final void g() {
        h(0);
    }

    @Override // defpackage.gf2
    public final void h(int i) {
        this.i = false;
        si3 si3Var = this.l;
        if (si3Var != null) {
            int i2 = this.m;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = si3Var.d;
            si3Var.d = i3 + 1;
            si3Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.gf2
    public final void i(int i) {
        si3 si3Var = this.l;
        if (si3Var != null) {
            si3Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // defpackage.ff2
    public final String j() {
        return this.g;
    }

    @Override // defpackage.ff2
    public final String k() {
        return this.h;
    }

    @Override // defpackage.ff2
    public final void m(String str) {
        si3 si3Var = this.l;
        if (si3Var != null) {
            int i = this.m;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = si3Var.d;
            si3Var.d = i2 + 1;
            si3Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // defpackage.ff2
    public final void n(String str) {
        si3 si3Var = this.l;
        if (si3Var != null) {
            int i = this.m;
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = si3Var.d;
            si3Var.d = i2 + 1;
            si3Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // defpackage.ff2
    public final void o(List list) {
        si3 si3Var = this.l;
        if (si3Var != null) {
            int i = this.m;
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = si3Var.d;
            si3Var.d = i2 + 1;
            si3Var.b(14, i2, i, null, bundle);
        }
    }
}
