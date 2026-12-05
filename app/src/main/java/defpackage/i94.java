package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i94 {
    public final pi6 a = new pi6();

    public i94() {
    }

    public final void a(Exception exc) {
        this.a.m(exc);
    }

    public final void b(Object obj) {
        this.a.n(obj);
    }

    public final boolean c(Exception exc) {
        pi6 pi6Var = this.a;
        pi6Var.getClass();
        k26.i(exc, "Exception must not be null");
        synchronized (pi6Var.a) {
            try {
                if (pi6Var.c) {
                    return false;
                }
                pi6Var.c = true;
                pi6Var.f = exc;
                pi6Var.b.t(pi6Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.a.p(obj);
    }

    public i94(eg5 eg5Var) {
        j85 j85Var = new j85(this, 9);
        eg5Var.getClass();
        eg5Var.a.f(j94.a, new j85(j85Var, 2));
    }
}
