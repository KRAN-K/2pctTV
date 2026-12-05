package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m04 implements Runnable {
    public final eb3 R;
    public final a04 S;
    public final boolean T;
    public final int U;

    public m04(eb3 eb3Var, a04 a04Var, boolean z, int i) {
        xv1.f(eb3Var, "processor");
        xv1.f(a04Var, "token");
        this.R = eb3Var;
        this.S = a04Var;
        this.T = z;
        this.U = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y65 y65VarB;
        if (this.T) {
            eb3 eb3Var = this.R;
            a04 a04Var = this.S;
            int i = this.U;
            eb3Var.getClass();
            String str = a04Var.a.a;
            synchronized (eb3Var.k) {
                y65VarB = eb3Var.b(str);
            }
            eb3.d(y65VarB, i);
        } else {
            eb3 eb3Var2 = this.R;
            a04 a04Var2 = this.S;
            int i2 = this.U;
            eb3Var2.getClass();
            String str2 = a04Var2.a.a;
            synchronized (eb3Var2.k) {
                try {
                    if (eb3Var2.f.get(str2) != null) {
                        z62.d().getClass();
                    } else {
                        Set set = (Set) eb3Var2.h.get(str2);
                        if (set != null && set.contains(a04Var2)) {
                            eb3.d(eb3Var2.b(str2), i2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        z62 z62VarD = z62.d();
        z62.e("StopWorkRunnable");
        d65 d65Var = this.S.a;
        z62VarD.getClass();
    }
}
