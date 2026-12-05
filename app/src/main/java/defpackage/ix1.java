package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ix1 extends n62 implements sv1, ow0, yt1 {
    public nx1 U;

    @Override // defpackage.yt1
    public final boolean a() {
        return true;
    }

    @Override // defpackage.yt1
    public final tq2 d() {
        return null;
    }

    @Override // defpackage.ow0
    public final void e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        nx1 nx1VarK = k();
        while (true) {
            Object objI = nx1VarK.I();
            if (objI instanceof ix1) {
                if (objI != this) {
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = nx1.R;
                while (!atomicReferenceFieldUpdater2.compareAndSet(nx1VarK, objI, ki5.g)) {
                    if (atomicReferenceFieldUpdater2.get(nx1VarK) != objI) {
                    }
                }
                return;
            }
            if (!(objI instanceof yt1) || ((yt1) objI).d() == null) {
                return;
            }
            while (true) {
                Object objH = h();
                if (objH instanceof tj3) {
                    return;
                }
                if (objH == this) {
                    return;
                }
                xv1.d(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                n62 n62Var = (n62) objH;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = n62.T;
                tj3 tj3Var = (tj3) atomicReferenceFieldUpdater3.get(n62Var);
                if (tj3Var == null) {
                    tj3Var = new tj3(n62Var);
                    atomicReferenceFieldUpdater3.set(n62Var, tj3Var);
                }
                do {
                    atomicReferenceFieldUpdater = n62.R;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, objH, tj3Var)) {
                        n62Var.f();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == objH);
            }
        }
    }

    public final nx1 k() {
        nx1 nx1Var = this.U;
        if (nx1Var != null) {
            return nx1Var;
        }
        xv1.q("job");
        throw null;
    }

    @Override // defpackage.n62
    public final String toString() {
        return getClass().getSimpleName() + '@' + sn0.b(this) + "[job@" + sn0.b(k()) + ']';
    }
}
