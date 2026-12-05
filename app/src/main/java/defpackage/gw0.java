package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gw0 extends iw0 implements uk0, qj0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(gw0.class, Object.class, "_reusableCancellableContinuation$volatile");
    public final mk0 U;
    public final sj0 V;
    public Object W;
    public final Object X;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public gw0(mk0 mk0Var, sj0 sj0Var) {
        super(-1);
        this.U = mk0Var;
        this.V = sj0Var;
        this.W = e65.a;
        Object objQ = sj0Var.getContext().q(0, jd0.Y);
        xv1.c(objQ);
        this.X = objQ;
    }

    @Override // defpackage.iw0
    public final void d(Object obj, CancellationException cancellationException) {
        if (obj instanceof je0) {
            throw null;
        }
    }

    @Override // defpackage.uk0
    public final uk0 getCallerFrame() {
        sj0 sj0Var = this.V;
        if (sj0Var != null) {
            return sj0Var;
        }
        return null;
    }

    @Override // defpackage.qj0
    public final kk0 getContext() {
        return this.V.getContext();
    }

    @Override // defpackage.iw0
    public final Object k() {
        Object obj = this.W;
        this.W = e65.a;
        return obj;
    }

    @Override // defpackage.qj0
    public final void resumeWith(Object obj) {
        sj0 sj0Var = this.V;
        kk0 context = sj0Var.getContext();
        Throwable thA = em3.a(obj);
        Object ie0Var = thA == null ? obj : new ie0(false, thA);
        mk0 mk0Var = this.U;
        if (mk0Var.V()) {
            this.W = ie0Var;
            this.T = 0;
            mk0Var.T(context, this);
            return;
        }
        m51 m51VarA = xa4.a();
        if (m51VarA.T >= 4294967296L) {
            this.W = ie0Var;
            this.T = 0;
            m51VarA.Y(this);
            return;
        }
        m51VarA.a0(true);
        try {
            kk0 context2 = sj0Var.getContext();
            Object objD = nk5.d(context2, this.X);
            try {
                sj0Var.resumeWith(obj);
                nk5.c(context2, objD);
                while (m51VarA.c0()) {
                }
            } catch (Throwable th) {
                nk5.c(context2, objD);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                j(th2, null);
            } finally {
                m51VarA.X(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.U + ", " + sn0.d(this.V) + ']';
    }

    @Override // defpackage.iw0
    public final qj0 f() {
        return this;
    }
}
