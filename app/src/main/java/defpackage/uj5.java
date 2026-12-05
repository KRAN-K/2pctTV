package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class uj5 {
    public static final Object a = new Object();
    public static Method b;
    public static boolean c;

    public static w76 a(int i) {
        if (i != 0) {
            return i != 1 ? new mn3() : new ql0();
        }
        return new mn3();
    }

    public static void b(ViewGroup viewGroup, float f) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof da2) {
            ((da2) background).j(f);
        }
    }

    public static void c(View view, da2 da2Var) {
        g11 g11Var = da2Var.R.b;
        if (g11Var == null || !g11Var.a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = zz4.a;
            fI += nz4.i((View) parent);
        }
        ca2 ca2Var = da2Var.R;
        if (ca2Var.l != fI) {
            ca2Var.l = fI;
            da2Var.p();
        }
    }

    public static void d(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof da2) {
            c(viewGroup, (da2) background);
        }
    }

    public static final t65 e(byte[] bArr) throws GeneralSecurityException {
        try {
            si6 si6VarP = si6.p(bArr, bb5.a());
            for (qi6 qi6Var : si6VarP.q()) {
                if (qi6Var.n().n() == 1 || qi6Var.n().n() == 2 || qi6Var.n().n() == 3) {
                    throw new GeneralSecurityException("keyset contains secret key material");
                }
            }
            if (si6VarP.m() > 0) {
                return new t65(si6VarP);
            }
            throw new GeneralSecurityException("empty keyset");
        } catch (tb5 unused) {
            throw new GeneralSecurityException("invalid keyset");
        }
    }
}
