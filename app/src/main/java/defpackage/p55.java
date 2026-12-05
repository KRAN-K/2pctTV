package defpackage;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class p55 {
    public static final r55 b;
    public final r55 a;

    static {
        j55 h55Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            h55Var = new i55();
        } else {
            h55Var = i >= 29 ? new h55() : new g55();
        }
        b = h55Var.b().a.a().a.b().a.c();
    }

    public p55(r55 r55Var) {
        this.a = r55Var;
    }

    public r55 a() {
        return this.a;
    }

    public r55 b() {
        return this.a;
    }

    public r55 c() {
        return this.a;
    }

    public lw0 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p55)) {
            return false;
        }
        p55 p55Var = (p55) obj;
        return n() == p55Var.n() && m() == p55Var.m() && Objects.equals(j(), p55Var.j()) && Objects.equals(h(), p55Var.h()) && Objects.equals(e(), p55Var.e());
    }

    public bv1 f(int i) {
        return bv1.e;
    }

    public bv1 g() {
        return j();
    }

    public bv1 h() {
        return bv1.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public bv1 i() {
        return j();
    }

    public bv1 j() {
        return bv1.e;
    }

    public bv1 k() {
        return j();
    }

    public r55 l(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public boolean o(int i) {
        return true;
    }

    public void d(View view) {
    }

    public void p(bv1[] bv1VarArr) {
    }

    public void q(r55 r55Var) {
    }

    public void r(bv1 bv1Var) {
    }
}
