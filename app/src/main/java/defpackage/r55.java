package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r55 {
    public static final r55 b;
    public final p55 a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = o55.q;
        } else {
            b = p55.b;
        }
    }

    public r55(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new o55(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new n55(this, windowInsets);
        } else if (i >= 28) {
            this.a = new m55(this, windowInsets);
        } else {
            this.a = new l55(this, windowInsets);
        }
    }

    public static bv1 e(bv1 bv1Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, bv1Var.a - i);
        int iMax2 = Math.max(0, bv1Var.b - i2);
        int iMax3 = Math.max(0, bv1Var.c - i3);
        int iMax4 = Math.max(0, bv1Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? bv1Var : bv1.b(iMax, iMax2, iMax3, iMax4);
    }

    public static r55 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        r55 r55Var = new r55(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = zz4.a;
            r55 r55VarA = oz4.a(view);
            p55 p55Var = r55Var.a;
            p55Var.q(r55VarA);
            p55Var.d(view.getRootView());
        }
        return r55Var;
    }

    public final int a() {
        return this.a.j().d;
    }

    public final int b() {
        return this.a.j().a;
    }

    public final int c() {
        return this.a.j().c;
    }

    public final int d() {
        return this.a.j().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r55) {
            return Objects.equals(this.a, ((r55) obj).a);
        }
        return false;
    }

    public final r55 f(int i, int i2, int i3, int i4) {
        j55 h55Var;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            h55Var = new i55(this);
        } else {
            h55Var = i5 >= 29 ? new h55(this) : new g55(this);
        }
        h55Var.g(bv1.b(i, i2, i3, i4));
        return h55Var.b();
    }

    public final WindowInsets g() {
        p55 p55Var = this.a;
        if (p55Var instanceof k55) {
            return ((k55) p55Var).c;
        }
        return null;
    }

    public final int hashCode() {
        p55 p55Var = this.a;
        if (p55Var == null) {
            return 0;
        }
        return p55Var.hashCode();
    }

    public r55() {
        this.a = new p55(this);
    }
}
