package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c2 extends y16 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public c2(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.y16
    public final boolean a(f2 f2Var, b2 b2Var, b2 b2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(f2Var, b2Var, b2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f2Var) == b2Var);
        return false;
    }

    @Override // defpackage.y16
    public final boolean b(f2 f2Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(f2Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f2Var) == obj);
        return false;
    }

    @Override // defpackage.y16
    public final boolean c(f2 f2Var, e2 e2Var, e2 e2Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(f2Var, e2Var, e2Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(f2Var) == e2Var);
        return false;
    }

    @Override // defpackage.y16
    public final void e(e2 e2Var, e2 e2Var2) {
        this.b.lazySet(e2Var, e2Var2);
    }

    @Override // defpackage.y16
    public final void f(e2 e2Var, Thread thread) {
        this.a.lazySet(e2Var, thread);
    }
}
