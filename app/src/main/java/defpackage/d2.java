package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d2 extends y16 {
    @Override // defpackage.y16
    public final boolean a(f2 f2Var, b2 b2Var, b2 b2Var2) {
        synchronized (f2Var) {
            try {
                if (f2Var.S != b2Var) {
                    return false;
                }
                f2Var.S = b2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.y16
    public final boolean b(f2 f2Var, Object obj, Object obj2) {
        synchronized (f2Var) {
            try {
                if (f2Var.R != obj) {
                    return false;
                }
                f2Var.R = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.y16
    public final boolean c(f2 f2Var, e2 e2Var, e2 e2Var2) {
        synchronized (f2Var) {
            try {
                if (f2Var.T != e2Var) {
                    return false;
                }
                f2Var.T = e2Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.y16
    public final void e(e2 e2Var, e2 e2Var2) {
        e2Var.b = e2Var2;
    }

    @Override // defpackage.y16
    public final void f(e2 e2Var, Thread thread) {
        e2Var.a = thread;
    }
}
