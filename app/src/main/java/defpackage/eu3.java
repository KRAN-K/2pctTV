package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eu3 extends a1 {
    public final boolean i(Object obj) {
        if (obj == null) {
            obj = a1.X;
        }
        if (!a1.W.b(this, null, obj)) {
            return false;
        }
        a1.c(this);
        return true;
    }

    public final boolean j(Throwable th) {
        if (!a1.W.b(this, null, new h0(th))) {
            return false;
        }
        a1.c(this);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean k(s42 s42Var) {
        h0 h0Var;
        s42Var.getClass();
        Object obj = this.R;
        if (obj != null) {
            if (obj instanceof e0) {
                s42Var.cancel(((e0) obj).a);
            }
        } else if (s42Var.isDone()) {
            if (a1.W.b(this, null, a1.f(s42Var))) {
                a1.c(this);
                return true;
            }
        } else {
            n0 n0Var = new n0(this, s42Var);
            if (a1.W.b(this, null, n0Var)) {
                try {
                    s42Var.a(n0Var, pv0.R);
                    return true;
                } catch (Throwable th) {
                    try {
                        h0Var = new h0(th);
                    } catch (Throwable unused) {
                        h0Var = h0.b;
                    }
                    a1.W.b(this, n0Var, h0Var);
                    return true;
                }
            }
            obj = this.R;
            if (obj instanceof e0) {
                s42Var.cancel(((e0) obj).a);
            }
        }
        return false;
    }
}
