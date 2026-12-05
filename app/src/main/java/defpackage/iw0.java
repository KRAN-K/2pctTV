package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iw0 extends e94 {
    public int T;

    public iw0(int i) {
        super(0L, n94.g);
        this.T = i;
    }

    public abstract void d(Object obj, CancellationException cancellationException);

    public abstract qj0 f();

    public Throwable g(Object obj) {
        ie0 ie0Var = obj instanceof ie0 ? (ie0) obj : null;
        if (ie0Var != null) {
            return ie0Var.a;
        }
        return null;
    }

    public final void j(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            pa6.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        xv1.c(th);
        d86.b(f().getContext(), new wk0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object k();

    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    @Override // java.lang.Runnable
    public final void run() {
        dx1 dx1Var;
        Object objA = pu4.a;
        z62 z62Var = this.S;
        try {
            qj0 qj0VarF = f();
            xv1.d(qj0VarF, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            gw0 gw0Var = (gw0) qj0VarF;
            sj0 sj0Var = gw0Var.V;
            Object obj = gw0Var.X;
            kk0 context = sj0Var.getContext();
            Object objD = nk5.d(context, obj);
            nu4 nu4VarD = objD != nk5.R ? a86.d(sj0Var, context, objD) : null;
            try {
                kk0 context2 = sj0Var.getContext();
                Object objK = k();
                Throwable thG = g(objK);
                if (thG == null) {
                    int i = this.T;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        dx1Var = (dx1) context2.K(df6.Y);
                    } else {
                        dx1Var = null;
                    }
                } else {
                    dx1Var = null;
                }
                if (dx1Var != null && !dx1Var.a()) {
                    CancellationException cancellationExceptionN = dx1Var.n();
                    d(objK, cancellationExceptionN);
                    sj0Var.resumeWith(o56.a(cancellationExceptionN));
                } else if (thG != null) {
                    sj0Var.resumeWith(o56.a(thG));
                } else {
                    sj0Var.resumeWith(h(objK));
                }
                if (nu4VarD == null || nu4VarD.f0()) {
                    nk5.c(context, objD);
                }
                try {
                    z62Var.getClass();
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                j(null, em3.a(objA));
            } catch (Throwable th2) {
                if (nu4VarD == null || nu4VarD.f0()) {
                    nk5.c(context, objD);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                z62Var.getClass();
            } catch (Throwable th4) {
                objA = o56.a(th4);
            }
            j(th3, em3.a(objA));
        }
    }

    public Object h(Object obj) {
        return obj;
    }
}
