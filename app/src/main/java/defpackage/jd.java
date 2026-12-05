package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd {
    public static final id R = new id(new rv0(2));
    public static int S = -100;
    public static j62 T = null;
    public static j62 U = null;
    public static Boolean V = null;
    public static boolean W = false;
    public static final vg X = new vg(0);
    public static final Object Y = new Object();
    public static final Object Z = new Object();

    public static void a() {
        j62 j62Var;
        vg vgVar = X;
        vgVar.getClass();
        pg pgVar = new pg(vgVar);
        while (pgVar.hasNext()) {
            jd jdVar = (jd) ((WeakReference) pgVar.next()).get();
            if (jdVar != null) {
                xd xdVar = (xd) jdVar;
                Context context = xdVar.b0;
                if (d(context) && (j62Var = T) != null && !j62Var.equals(U)) {
                    R.execute(new fd(context, 1));
                }
                xdVar.p(true, true);
            }
        }
    }

    public static Object b() {
        Context context;
        vg vgVar = X;
        vgVar.getClass();
        pg pgVar = new pg(vgVar);
        while (pgVar.hasNext()) {
            jd jdVar = (jd) ((WeakReference) pgVar.next()).get();
            if (jdVar != null && (context = ((xd) jdVar).b0) != null) {
                return context.getSystemService("locale");
            }
        }
        return null;
    }

    public static boolean d(Context context) {
        if (V == null) {
            try {
                int i = AppLocalesMetadataHolderService.R;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), xf.a() | 128).metaData;
                if (bundle != null) {
                    V = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                V = Boolean.FALSE;
            }
        }
        return V.booleanValue();
    }

    public static void g(xd xdVar) {
        synchronized (Y) {
            try {
                vg vgVar = X;
                vgVar.getClass();
                pg pgVar = new pg(vgVar);
                while (pgVar.hasNext()) {
                    jd jdVar = (jd) ((WeakReference) pgVar.next()).get();
                    if (jdVar == xdVar || jdVar == null) {
                        pgVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(j62 j62Var) {
        Objects.requireNonNull(j62Var);
        if (Build.VERSION.SDK_INT >= 33) {
            Object objB = b();
            if (objB != null) {
                hd.b(objB, gd.a(j62Var.a.a.toLanguageTags()));
                return;
            }
            return;
        }
        if (j62Var.equals(T)) {
            return;
        }
        synchronized (Y) {
            T = j62Var;
            a();
        }
    }

    public static void o(Context context) {
        if (d(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (W) {
                    return;
                }
                R.execute(new fd(context, 0));
                return;
            }
            synchronized (Z) {
                try {
                    j62 j62Var = T;
                    if (j62Var == null) {
                        if (U == null) {
                            U = j62.a(gv1.e(context));
                        }
                        if (U.a.a.isEmpty()) {
                        } else {
                            T = U;
                        }
                    } else if (!j62Var.equals(U)) {
                        j62 j62Var2 = T;
                        U = j62Var2;
                        gv1.d(context, j62Var2.a.a.toLanguageTags());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void c();

    public abstract void e();

    public abstract void f();

    public abstract boolean h(int i);

    public abstract void k(int i);

    public abstract void l(View view);

    public abstract void m(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void n(CharSequence charSequence);
}
