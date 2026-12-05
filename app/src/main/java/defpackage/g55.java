package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g55 extends j55 {
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;
    public static boolean h = false;
    public WindowInsets c;
    public bv1 d;

    public g55() {
        this.c = i();
    }

    private static WindowInsets i() {
        if (!f) {
            try {
                e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!h) {
            try {
                g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // defpackage.j55
    public r55 b() {
        a();
        r55 r55VarH = r55.h(null, this.c);
        bv1[] bv1VarArr = this.b;
        p55 p55Var = r55VarH.a;
        p55Var.p(bv1VarArr);
        p55Var.r(this.d);
        return r55VarH;
    }

    @Override // defpackage.j55
    public void e(bv1 bv1Var) {
        this.d = bv1Var;
    }

    @Override // defpackage.j55
    public void g(bv1 bv1Var) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(bv1Var.a, bv1Var.b, bv1Var.c, bv1Var.d);
        }
    }

    public g55(r55 r55Var) {
        super(r55Var);
        this.c = r55Var.g();
    }
}
