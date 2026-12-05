package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hb3 extends b0 implements ib3, z70 {
    public final mx U;

    public hb3(kk0 kk0Var, mx mxVar) {
        super(kk0Var, true);
        this.U = mxVar;
    }

    @Override // defpackage.ng3
    public final Object b() {
        return this.U.b();
    }

    @Override // defpackage.b0
    public final void c0(boolean z, Throwable th) {
        if (this.U.g(false, th) || z) {
            return;
        }
        d86.b(this.T, th);
    }

    @Override // defpackage.nx1, defpackage.dx1, defpackage.ng3
    public final void d(CancellationException cancellationException) {
        Object objI = I();
        if (objI instanceof ie0) {
            return;
        }
        if ((objI instanceof lx1) && ((lx1) objI).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new ex1(y(), null, this);
        }
        w(cancellationException);
    }

    @Override // defpackage.b0
    public final void d0(Object obj) {
        k66.b(this.U);
    }

    public final void f0(gb3 gb3Var) {
        mx mxVar = this.U;
        mxVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = mx.a0;
        while (!atomicReferenceFieldUpdater.compareAndSet(mxVar, null, gb3Var)) {
            if (atomicReferenceFieldUpdater.get(mxVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(mxVar);
                    y11 y11Var = ox.q;
                    if (obj != y11Var) {
                        if (obj == ox.r) {
                            throw new IllegalStateException("Another handler was already registered and successfully invoked");
                        }
                        throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                    }
                    y11 y11Var2 = ox.r;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(mxVar, y11Var, y11Var2)) {
                            gb3Var.invoke(mxVar.o());
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(mxVar) == y11Var);
                }
            }
        }
    }

    @Override // defpackage.ur3
    public final Object h(du1 du1Var, gd0 gd0Var) {
        return this.U.h(du1Var, gd0Var);
    }

    @Override // defpackage.ur3
    public final Object j(Object obj) {
        return this.U.j(obj);
    }

    @Override // defpackage.ng3
    public final Object l(id0 id0Var) {
        mx mxVar = this.U;
        mxVar.getClass();
        Object objB = mx.B(mxVar, id0Var);
        tk0 tk0Var = tk0.R;
        return objB;
    }

    @Override // defpackage.nx1
    public final void w(CancellationException cancellationException) {
        this.U.g(true, cancellationException);
        u(cancellationException);
    }
}
