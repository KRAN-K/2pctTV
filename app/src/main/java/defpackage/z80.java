package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z80 extends fx1 {
    public final f40 V;

    public z80(f40 f40Var) {
        this.V = f40Var;
    }

    @Override // defpackage.sv1
    public final void b(Throwable th) {
        nx1 nx1VarK = k();
        f40 f40Var = this.V;
        Throwable thS = f40Var.s(nx1VarK);
        if (f40Var.y()) {
            qj0 qj0Var = f40Var.U;
            xv1.d(qj0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            gw0 gw0Var = (gw0) qj0Var;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gw0.Y;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gw0Var);
                y11 y11Var = e65.b;
                if (xv1.a(obj, y11Var)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gw0Var, y11Var, thS)) {
                        if (atomicReferenceFieldUpdater.get(gw0Var) != y11Var) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(gw0Var, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(gw0Var) == obj);
                }
            }
        }
        f40Var.p(thS);
        if (f40Var.y()) {
            return;
        }
        f40Var.q();
    }
}
