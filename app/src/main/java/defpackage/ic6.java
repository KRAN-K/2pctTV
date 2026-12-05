package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ic6 extends jk5 {
    @Override // defpackage.jk5
    public final gc6 e(oc6 oc6Var) {
        gc6 gc6Var;
        gc6 gc6Var2 = gc6.d;
        synchronized (oc6Var) {
            try {
                gc6Var = oc6Var.T;
                if (gc6Var != gc6Var2) {
                    oc6Var.T = gc6Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return gc6Var;
    }

    @Override // defpackage.jk5
    public final lc6 f(oc6 oc6Var) {
        lc6 lc6Var;
        lc6 lc6Var2 = lc6.c;
        synchronized (oc6Var) {
            try {
                lc6Var = oc6Var.U;
                if (lc6Var != lc6Var2) {
                    oc6Var.U = lc6Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lc6Var;
    }

    @Override // defpackage.jk5
    public final void g(lc6 lc6Var, lc6 lc6Var2) {
        lc6Var.b = lc6Var2;
    }

    @Override // defpackage.jk5
    public final void h(lc6 lc6Var, Thread thread) {
        lc6Var.a = thread;
    }

    @Override // defpackage.jk5
    public final boolean i(oc6 oc6Var, gc6 gc6Var, gc6 gc6Var2) {
        synchronized (oc6Var) {
            try {
                if (oc6Var.T != gc6Var) {
                    return false;
                }
                oc6Var.T = gc6Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jk5
    public final boolean j(oc6 oc6Var, Object obj, Object obj2) {
        synchronized (oc6Var) {
            try {
                if (oc6Var.S != obj) {
                    return false;
                }
                oc6Var.S = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jk5
    public final boolean k(oc6 oc6Var, lc6 lc6Var, lc6 lc6Var2) {
        synchronized (oc6Var) {
            try {
                if (oc6Var.U != lc6Var) {
                    return false;
                }
                oc6Var.U = lc6Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
