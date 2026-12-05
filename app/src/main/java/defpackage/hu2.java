package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hu2 {
    public final Runnable a;
    public final kg b = new kg();
    public yt2 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public hu2(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackA;
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                onBackInvokedCallbackA = du2.a.a(new zt2(this, 0), new zt2(this, 1), new au2(this, 0), new au2(this, 1));
            } else {
                onBackInvokedCallbackA = bu2.a.a(new au2(this, 2));
            }
            this.d = onBackInvokedCallbackA;
        }
    }

    public final void a(d32 d32Var, yt2 yt2Var) {
        xv1.f(d32Var, "owner");
        xv1.f(yt2Var, "onBackPressedCallback");
        f32 f32VarE = d32Var.e();
        if (f32VarE.d == r22.R) {
            return;
        }
        yt2Var.b.add(new eu2(this, f32VarE, yt2Var));
        f();
        yt2Var.c = new gu2(0, this, hu2.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    public final fu2 b(yt2 yt2Var) {
        xv1.f(yt2Var, "onBackPressedCallback");
        this.b.addLast(yt2Var);
        fu2 fu2Var = new fu2(this, yt2Var);
        yt2Var.b.add(fu2Var);
        f();
        yt2Var.c = new gu2(0, this, hu2.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        return fu2Var;
    }

    public final void c() {
        Object objPrevious;
        if (this.c == null) {
            kg kgVar = this.b;
            ListIterator<E> listIterator = kgVar.listIterator(kgVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((yt2) objPrevious).a);
        }
        this.c = null;
    }

    public final void d() {
        Object objPrevious;
        yt2 yt2Var = this.c;
        if (yt2Var == null) {
            kg kgVar = this.b;
            ListIterator listIterator = kgVar.listIterator(kgVar.d());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((yt2) objPrevious).a);
            yt2Var = (yt2) objPrevious;
        }
        this.c = null;
        if (yt2Var != null) {
            yt2Var.a();
        } else {
            this.a.run();
        }
    }

    public final void e(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        bu2 bu2Var = bu2.a;
        if (z && !this.f) {
            bu2Var.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            bu2Var.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void f() {
        boolean z = this.g;
        boolean z2 = false;
        kg kgVar = this.b;
        if (kgVar == null || !kgVar.isEmpty()) {
            Iterator it = kgVar.iterator();
            while (it.hasNext()) {
                if (((yt2) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z2);
    }
}
