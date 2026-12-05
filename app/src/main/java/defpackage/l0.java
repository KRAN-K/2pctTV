package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends u16 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public l0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.u16
    public final boolean a(a1 a1Var, j0 j0Var, j0 j0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(a1Var, j0Var, j0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(a1Var) == j0Var);
        return false;
    }

    @Override // defpackage.u16
    public final boolean b(a1 a1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(a1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(a1Var) == obj);
        return false;
    }

    @Override // defpackage.u16
    public final boolean c(a1 a1Var, y0 y0Var, y0 y0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(a1Var, y0Var, y0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(a1Var) == y0Var);
        return false;
    }

    @Override // defpackage.u16
    public final void e(y0 y0Var, y0 y0Var2) {
        this.b.lazySet(y0Var, y0Var2);
    }

    @Override // defpackage.u16
    public final void f(y0 y0Var, Thread thread) {
        this.a.lazySet(y0Var, thread);
    }
}
