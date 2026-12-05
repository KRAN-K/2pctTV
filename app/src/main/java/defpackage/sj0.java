package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sj0 extends nr {
    private final kk0 _context;
    private transient qj0<Object> intercepted;

    public sj0(qj0 qj0Var, kk0 kk0Var) {
        super(qj0Var);
        this._context = kk0Var;
    }

    @Override // defpackage.qj0
    public kk0 getContext() {
        kk0 kk0Var = this._context;
        xv1.c(kk0Var);
        return kk0Var;
    }

    public final qj0<Object> intercepted() {
        qj0<Object> qj0Var = this.intercepted;
        if (qj0Var != null) {
            return qj0Var;
        }
        tj0 tj0Var = (tj0) getContext().K(oi1.W);
        qj0<Object> gw0Var = tj0Var != null ? new gw0((mk0) tj0Var, this) : this;
        this.intercepted = gw0Var;
        return gw0Var;
    }

    @Override // defpackage.nr
    public void releaseIntercepted() {
        qj0<Object> qj0Var = this.intercepted;
        if (qj0Var != null && qj0Var != this) {
            ik0 ik0VarK = getContext().K(oi1.W);
            xv1.c(ik0VarK);
            gw0 gw0Var = (gw0) qj0Var;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gw0.Y;
            while (atomicReferenceFieldUpdater.get(gw0Var) == e65.b) {
            }
            Object obj = atomicReferenceFieldUpdater.get(gw0Var);
            f40 f40Var = obj instanceof f40 ? (f40) obj : null;
            if (f40Var != null) {
                f40Var.q();
            }
        }
        this.intercepted = he0.R;
    }

    public sj0(qj0 qj0Var) {
        this(qj0Var, qj0Var != null ? qj0Var.getContext() : null);
    }
}
