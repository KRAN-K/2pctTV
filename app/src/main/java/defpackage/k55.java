package defpackage;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class k55 extends p55 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public bv1[] d;
    public bv1 e;
    public r55 f;
    public bv1 g;

    public k55(r55 r55Var, WindowInsets windowInsets) {
        super(r55Var);
        this.e = null;
        this.c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private bv1 s(int i2, boolean z) {
        bv1 bv1VarA = bv1.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                bv1VarA = bv1.a(bv1VarA, t(i3, z));
            }
        }
        return bv1VarA;
    }

    private bv1 u() {
        r55 r55Var = this.f;
        return r55Var != null ? r55Var.a.h() : bv1.e;
    }

    private bv1 v(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            x();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke != null) {
                    Rect rect = (Rect) k.get(l.get(objInvoke));
                    if (rect != null) {
                        return bv1.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void x() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        h = true;
    }

    @Override // defpackage.p55
    public void d(View view) {
        bv1 bv1VarV = v(view);
        if (bv1VarV == null) {
            bv1VarV = bv1.e;
        }
        y(bv1VarV);
    }

    @Override // defpackage.p55
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((k55) obj).g);
        }
        return false;
    }

    @Override // defpackage.p55
    public bv1 f(int i2) {
        return s(i2, false);
    }

    @Override // defpackage.p55
    public final bv1 j() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = bv1.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.p55
    public r55 l(int i2, int i3, int i4, int i5) {
        j55 h55Var;
        r55 r55VarH = r55.h(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            h55Var = new i55(r55VarH);
        } else {
            h55Var = i6 >= 29 ? new h55(r55VarH) : new g55(r55VarH);
        }
        h55Var.g(r55.e(j(), i2, i3, i4, i5));
        h55Var.e(r55.e(h(), i2, i3, i4, i5));
        return h55Var.b();
    }

    @Override // defpackage.p55
    public boolean n() {
        return this.c.isRound();
    }

    @Override // defpackage.p55
    @SuppressLint({"WrongConstant"})
    public boolean o(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !w(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.p55
    public void p(bv1[] bv1VarArr) {
        this.d = bv1VarArr;
    }

    @Override // defpackage.p55
    public void q(r55 r55Var) {
        this.f = r55Var;
    }

    public bv1 t(int i2, boolean z) {
        bv1 bv1VarH;
        int i3;
        if (i2 == 1) {
            return z ? bv1.b(0, Math.max(u().b, j().b), 0, 0) : bv1.b(0, j().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                bv1 bv1VarU = u();
                bv1 bv1VarH2 = h();
                return bv1.b(Math.max(bv1VarU.a, bv1VarH2.a), 0, Math.max(bv1VarU.c, bv1VarH2.c), Math.max(bv1VarU.d, bv1VarH2.d));
            }
            bv1 bv1VarJ = j();
            r55 r55Var = this.f;
            bv1VarH = r55Var != null ? r55Var.a.h() : null;
            int iMin = bv1VarJ.d;
            if (bv1VarH != null) {
                iMin = Math.min(iMin, bv1VarH.d);
            }
            return bv1.b(bv1VarJ.a, 0, bv1VarJ.c, iMin);
        }
        bv1 bv1Var = bv1.e;
        if (i2 == 8) {
            bv1[] bv1VarArr = this.d;
            bv1VarH = bv1VarArr != null ? bv1VarArr[ah.b(8)] : null;
            if (bv1VarH != null) {
                return bv1VarH;
            }
            bv1 bv1VarJ2 = j();
            bv1 bv1VarU2 = u();
            int i4 = bv1VarJ2.d;
            if (i4 > bv1VarU2.d) {
                return bv1.b(0, 0, 0, i4);
            }
            bv1 bv1Var2 = this.g;
            return (bv1Var2 == null || bv1Var2.equals(bv1Var) || (i3 = this.g.d) <= bv1VarU2.d) ? bv1Var : bv1.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return i();
        }
        if (i2 == 32) {
            return g();
        }
        if (i2 == 64) {
            return k();
        }
        if (i2 != 128) {
            return bv1Var;
        }
        r55 r55Var2 = this.f;
        lw0 lw0VarE = r55Var2 != null ? r55Var2.a.e() : e();
        if (lw0VarE == null) {
            return bv1Var;
        }
        int i5 = Build.VERSION.SDK_INT;
        return bv1.b(i5 >= 28 ? kw0.d(lw0VarE.a) : 0, i5 >= 28 ? kw0.f(lw0VarE.a) : 0, i5 >= 28 ? kw0.e(lw0VarE.a) : 0, i5 >= 28 ? kw0.c(lw0VarE.a) : 0);
    }

    public boolean w(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !t(i2, false).equals(bv1.e);
    }

    public void y(bv1 bv1Var) {
        this.g = bv1Var;
    }
}
