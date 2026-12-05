package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class bo2 extends k52 {
    @Override // defpackage.k52
    public final void h(Object obj) {
        k52.a("setValue");
        this.g++;
        this.e = obj;
        b(null);
    }

    public final void i(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k52.k;
            this.f = obj;
        }
        if (z) {
            cg cgVarB = cg.b();
            s4 s4Var = this.j;
            js0 js0Var = cgVarB.a;
            if (js0Var.c == null) {
                synchronized (js0Var.a) {
                    try {
                        if (js0Var.c == null) {
                            js0Var.c = js0.b(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            js0Var.c.post(s4Var);
        }
    }
}
