package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dy5 extends pj5 {
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;
    public final AtomicReferenceFieldUpdater f;
    public final AtomicReferenceFieldUpdater g;

    public dy5(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.c = atomicReferenceFieldUpdater;
        this.d = atomicReferenceFieldUpdater2;
        this.e = atomicReferenceFieldUpdater3;
        this.f = atomicReferenceFieldUpdater4;
        this.g = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.pj5
    public final cy5 o(jy5 jy5Var) {
        return (cy5) this.f.getAndSet(jy5Var, cy5.b);
    }

    @Override // defpackage.pj5
    public final hy5 p(jy5 jy5Var) {
        return (hy5) this.e.getAndSet(jy5Var, hy5.c);
    }

    @Override // defpackage.pj5
    public final void q(hy5 hy5Var, hy5 hy5Var2) {
        this.d.lazySet(hy5Var, hy5Var2);
    }

    @Override // defpackage.pj5
    public final void r(hy5 hy5Var, Thread thread) {
        this.c.lazySet(hy5Var, thread);
    }

    @Override // defpackage.pj5
    public final boolean s(jy5 jy5Var, Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.g;
            if (atomicReferenceFieldUpdater.compareAndSet(jy5Var, obj, obj2)) {
                return true;
            }
            if (atomicReferenceFieldUpdater.get(jy5Var) != obj && atomicReferenceFieldUpdater.get(jy5Var) != obj) {
                return false;
            }
        }
    }

    @Override // defpackage.pj5
    public final boolean t(jy5 jy5Var, hy5 hy5Var, hy5 hy5Var2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(jy5Var, hy5Var, hy5Var2)) {
                return true;
            }
            if (atomicReferenceFieldUpdater.get(jy5Var) != hy5Var && atomicReferenceFieldUpdater.get(jy5Var) != hy5Var) {
                return false;
            }
        }
    }
}
