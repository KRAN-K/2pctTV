package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends u16 {
    @Override // defpackage.u16
    public final boolean a(a1 a1Var, j0 j0Var, j0 j0Var2) {
        synchronized (a1Var) {
            try {
                if (a1Var.S != j0Var) {
                    return false;
                }
                a1Var.S = j0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.u16
    public final boolean b(a1 a1Var, Object obj, Object obj2) {
        synchronized (a1Var) {
            try {
                if (a1Var.R != obj) {
                    return false;
                }
                a1Var.R = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.u16
    public final boolean c(a1 a1Var, y0 y0Var, y0 y0Var2) {
        synchronized (a1Var) {
            try {
                if (a1Var.T != y0Var) {
                    return false;
                }
                a1Var.T = y0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.u16
    public final void e(y0 y0Var, y0 y0Var2) {
        y0Var.b = y0Var2;
    }

    @Override // defpackage.u16
    public final void f(y0 y0Var, Thread thread) {
        y0Var.a = thread;
    }
}
