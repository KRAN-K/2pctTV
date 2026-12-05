package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends p16 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public k0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.p16
    public final boolean a(z0 z0Var, i0 i0Var, i0 i0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(z0Var, i0Var, i0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(z0Var) == i0Var);
        return false;
    }

    @Override // defpackage.p16
    public final boolean b(z0 z0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(z0Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(z0Var) == obj);
        return false;
    }

    @Override // defpackage.p16
    public final boolean c(z0 z0Var, x0 x0Var, x0 x0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(z0Var, x0Var, x0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(z0Var) == x0Var);
        return false;
    }

    @Override // defpackage.p16
    public final i0 d(z0 z0Var) {
        return (i0) this.d.getAndSet(z0Var, i0.d);
    }

    @Override // defpackage.p16
    public final x0 e(z0 z0Var) {
        return (x0) this.c.getAndSet(z0Var, x0.c);
    }

    @Override // defpackage.p16
    public final void f(x0 x0Var, x0 x0Var2) {
        this.b.lazySet(x0Var, x0Var2);
    }

    @Override // defpackage.p16
    public final void g(x0 x0Var, Thread thread) {
        this.a.lazySet(x0Var, thread);
    }
}
