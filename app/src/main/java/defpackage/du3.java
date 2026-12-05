package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class du3 extends r0 {
    public final boolean l(Object obj) {
        if (obj == null) {
            obj = z0.X;
        }
        if (!z0.W.b(this, null, obj)) {
            return false;
        }
        z0.e(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean m(s42 s42Var) {
        g0 g0Var;
        s42Var.getClass();
        Object obj = this.R;
        if (obj != null) {
            if (obj instanceof d0) {
                s42Var.cancel(((d0) obj).a);
            }
        } else if (s42Var.isDone()) {
            if (z0.W.b(this, null, z0.h(s42Var))) {
                z0.e(this, false);
                return true;
            }
        } else {
            m0 m0Var = new m0(this, s42Var);
            if (z0.W.b(this, null, m0Var)) {
                try {
                    s42Var.a(m0Var, qv0.R);
                    return true;
                } catch (Throwable th) {
                    try {
                        g0Var = new g0(th);
                    } catch (Error | Exception unused) {
                        g0Var = g0.b;
                    }
                    z0.W.b(this, m0Var, g0Var);
                    return true;
                }
            }
            obj = this.R;
            if (obj instanceof d0) {
                s42Var.cancel(((d0) obj).a);
            }
        }
        return false;
    }
}
