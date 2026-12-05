package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hc6 extends jk5 {
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;

    public hc6(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.b = atomicReferenceFieldUpdater;
        this.c = atomicReferenceFieldUpdater2;
        this.d = atomicReferenceFieldUpdater3;
        this.e = atomicReferenceFieldUpdater4;
        this.f = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.jk5
    public final gc6 e(oc6 oc6Var) {
        return (gc6) this.e.getAndSet(oc6Var, gc6.d);
    }

    @Override // defpackage.jk5
    public final lc6 f(oc6 oc6Var) {
        return (lc6) this.d.getAndSet(oc6Var, lc6.c);
    }

    @Override // defpackage.jk5
    public final void g(lc6 lc6Var, lc6 lc6Var2) {
        this.c.lazySet(lc6Var, lc6Var2);
    }

    @Override // defpackage.jk5
    public final void h(lc6 lc6Var, Thread thread) {
        this.b.lazySet(lc6Var, thread);
    }

    @Override // defpackage.jk5
    public final boolean i(oc6 oc6Var, gc6 gc6Var, gc6 gc6Var2) {
        return kk5.n(this.e, oc6Var, gc6Var, gc6Var2);
    }

    @Override // defpackage.jk5
    public final boolean j(oc6 oc6Var, Object obj, Object obj2) {
        return kk5.n(this.f, oc6Var, obj, obj2);
    }

    @Override // defpackage.jk5
    public final boolean k(oc6 oc6Var, lc6 lc6Var, lc6 lc6Var2) {
        return kk5.n(this.d, oc6Var, lc6Var, lc6Var2);
    }
}
