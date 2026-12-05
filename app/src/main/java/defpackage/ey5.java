package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ey5 extends pj5 {
    @Override // defpackage.pj5
    public final cy5 o(jy5 jy5Var) {
        cy5 cy5Var;
        cy5 cy5Var2 = cy5.b;
        synchronized (jy5Var) {
            try {
                cy5Var = jy5Var.Z;
                if (cy5Var != cy5Var2) {
                    jy5Var.Z = cy5Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cy5Var;
    }

    @Override // defpackage.pj5
    public final hy5 p(jy5 jy5Var) {
        hy5 hy5Var;
        hy5 hy5Var2 = hy5.c;
        synchronized (jy5Var) {
            try {
                hy5Var = jy5Var.a0;
                if (hy5Var != hy5Var2) {
                    jy5Var.a0 = hy5Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hy5Var;
    }

    @Override // defpackage.pj5
    public final void q(hy5 hy5Var, hy5 hy5Var2) {
        hy5Var.b = hy5Var2;
    }

    @Override // defpackage.pj5
    public final void r(hy5 hy5Var, Thread thread) {
        hy5Var.a = thread;
    }

    @Override // defpackage.pj5
    public final boolean s(jy5 jy5Var, Object obj, Object obj2) {
        synchronized (jy5Var) {
            try {
                if (jy5Var.Y != obj) {
                    return false;
                }
                jy5Var.Y = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pj5
    public final boolean t(jy5 jy5Var, hy5 hy5Var, hy5 hy5Var2) {
        synchronized (jy5Var) {
            try {
                if (jy5Var.a0 != hy5Var) {
                    return false;
                }
                jy5Var.a0 = hy5Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
