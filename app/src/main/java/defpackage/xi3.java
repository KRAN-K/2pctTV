package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xi3 extends gf2 implements ti3 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public si3 f;
    public int g;
    public final /* synthetic */ yi3 h;

    public xi3(yi3 yi3Var, String str, String str2) {
        this.h = yi3Var;
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.ti3
    public final int a() {
        return this.g;
    }

    @Override // defpackage.ti3
    public final void b(si3 si3Var) {
        this.f = si3Var;
        int i = si3Var.e;
        si3Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = si3Var.d;
        si3Var.d = i2 + 1;
        si3Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            si3Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                si3Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                si3Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // defpackage.ti3
    public final void c() {
        si3 si3Var = this.f;
        if (si3Var != null) {
            int i = this.g;
            int i2 = si3Var.d;
            si3Var.d = i2 + 1;
            si3Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // defpackage.gf2
    public final void d() {
        yi3 yi3Var = this.h;
        yi3Var.b0.remove(this);
        c();
        yi3Var.m();
    }

    @Override // defpackage.gf2
    public final void e() {
        this.c = true;
        si3 si3Var = this.f;
        if (si3Var != null) {
            si3Var.a(this.g);
        }
    }

    @Override // defpackage.gf2
    public final void f(int i) {
        si3 si3Var = this.f;
        if (si3Var != null) {
            si3Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // defpackage.gf2
    public final void g() {
        h(0);
    }

    @Override // defpackage.gf2
    public final void h(int i) {
        this.c = false;
        si3 si3Var = this.f;
        if (si3Var != null) {
            int i2 = this.g;
            Bundle bundle = new Bundle();
            bundle.putInt("unselectReason", i);
            int i3 = si3Var.d;
            si3Var.d = i3 + 1;
            si3Var.b(6, i3, i2, null, bundle);
        }
    }

    @Override // defpackage.gf2
    public final void i(int i) {
        si3 si3Var = this.f;
        if (si3Var != null) {
            si3Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
