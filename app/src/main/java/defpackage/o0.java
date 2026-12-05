package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends p16 {
    @Override // defpackage.p16
    public final boolean a(z0 z0Var, i0 i0Var, i0 i0Var2) {
        synchronized (z0Var) {
            try {
                if (z0Var.S != i0Var) {
                    return false;
                }
                z0Var.S = i0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p16
    public final boolean b(z0 z0Var, Object obj, Object obj2) {
        synchronized (z0Var) {
            try {
                if (z0Var.R != obj) {
                    return false;
                }
                z0Var.R = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p16
    public final boolean c(z0 z0Var, x0 x0Var, x0 x0Var2) {
        synchronized (z0Var) {
            try {
                if (z0Var.T != x0Var) {
                    return false;
                }
                z0Var.T = x0Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.p16
    public final i0 d(z0 z0Var) {
        i0 i0Var;
        i0 i0Var2 = i0.d;
        synchronized (z0Var) {
            try {
                i0Var = z0Var.S;
                if (i0Var != i0Var2) {
                    z0Var.S = i0Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i0Var;
    }

    @Override // defpackage.p16
    public final x0 e(z0 z0Var) {
        x0 x0Var;
        x0 x0Var2 = x0.c;
        synchronized (z0Var) {
            try {
                x0Var = z0Var.T;
                if (x0Var != x0Var2) {
                    z0Var.T = x0Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return x0Var;
    }

    @Override // defpackage.p16
    public final void f(x0 x0Var, x0 x0Var2) {
        x0Var.b = x0Var2;
    }

    @Override // defpackage.p16
    public final void g(x0 x0Var, Thread thread) {
        x0Var.a = thread;
    }
}
