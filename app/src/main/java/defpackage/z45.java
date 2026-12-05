package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z45 implements View.OnApplyWindowInsetsListener {
    public final zi0 a;
    public r55 b;

    public z45(View view, zi0 zi0Var) {
        r55 r55VarB;
        this.a = zi0Var;
        WeakHashMap weakHashMap = zz4.a;
        r55 r55VarA = oz4.a(view);
        if (r55VarA != null) {
            int i = Build.VERSION.SDK_INT;
            r55VarB = (i >= 30 ? new i55(r55VarA) : i >= 29 ? new h55(r55VarA) : new g55(r55VarA)).b();
        } else {
            r55VarB = null;
        }
        this.b = r55VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (!view.isLaidOut()) {
            this.b = r55.h(view, windowInsets);
            return a55.i(view, windowInsets);
        }
        r55 r55VarH = r55.h(view, windowInsets);
        p55 p55Var = r55VarH.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = zz4.a;
            this.b = oz4.a(view);
        }
        if (this.b == null) {
            this.b = r55VarH;
            return a55.i(view, windowInsets);
        }
        zi0 zi0VarJ = a55.j(view);
        if (zi0VarJ != null && Objects.equals((WindowInsets) zi0VarJ.S, windowInsets)) {
            return a55.i(view, windowInsets);
        }
        r55 r55Var = this.b;
        int i = 0;
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if (!p55Var.f(i2).equals(r55Var.a.f(i2))) {
                i |= i2;
            }
        }
        if (i == 0) {
            return a55.i(view, windowInsets);
        }
        r55 r55Var2 = this.b;
        e55 e55Var = new e55(i, (i & 8) != 0 ? p55Var.f(8).d > r55Var2.a.f(8).d ? a55.e : a55.f : a55.g, 160L);
        e55Var.a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(e55Var.a.a());
        bv1 bv1VarF = p55Var.f(i);
        bv1 bv1VarF2 = r55Var2.a.f(i);
        int iMin = Math.min(bv1VarF.a, bv1VarF2.a);
        int i3 = bv1VarF.b;
        int i4 = bv1VarF2.b;
        int iMin2 = Math.min(i3, i4);
        int i5 = bv1VarF.c;
        int i6 = bv1VarF2.c;
        int iMin3 = Math.min(i5, i6);
        int i7 = bv1VarF.d;
        int i8 = i;
        int i9 = bv1VarF2.d;
        rt0 rt0Var = new rt0(bv1.b(iMin, iMin2, iMin3, Math.min(i7, i9)), bv1.b(Math.max(bv1VarF.a, bv1VarF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)), 18);
        a55.f(view, windowInsets, false);
        duration.addUpdateListener(new y45(e55Var, r55VarH, r55Var2, i8, view));
        duration.addListener(new gy0(e55Var, view, 4));
        wu2.a(view, new xh0(view, e55Var, rt0Var, duration));
        this.b = r55VarH;
        return a55.i(view, windowInsets);
    }
}
