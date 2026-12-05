package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class n62 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater R = AtomicReferenceFieldUpdater.newUpdater(n62.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater S = AtomicReferenceFieldUpdater.newUpdater(n62.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(n62.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final n62 f() {
        n62 n62Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = S;
            n62 n62Var2 = (n62) atomicReferenceFieldUpdater2.get(this);
            n62Var = n62Var2;
            while (true) {
                n62 n62Var3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = R;
                    obj = atomicReferenceFieldUpdater.get(n62Var);
                    if (obj == this) {
                        if (n62Var2 != n62Var) {
                            while (!atomicReferenceFieldUpdater2.compareAndSet(this, n62Var2, n62Var)) {
                                if (atomicReferenceFieldUpdater2.get(this) != n62Var2) {
                                    break;
                                }
                            }
                            break loop0;
                        }
                        break;
                    }
                    if (j()) {
                        return null;
                    }
                    if (obj == null) {
                        break loop0;
                    }
                    if (obj instanceof zu2) {
                        ((zu2) obj).a(n62Var);
                        break;
                    }
                    if (!(obj instanceof tj3)) {
                        xv1.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        n62Var3 = n62Var;
                        n62Var = (n62) obj;
                    } else {
                        if (n62Var3 != null) {
                            break;
                        }
                        n62Var = (n62) atomicReferenceFieldUpdater2.get(n62Var);
                    }
                }
                n62 n62Var4 = ((tj3) obj).a;
                while (!atomicReferenceFieldUpdater.compareAndSet(n62Var3, n62Var, n62Var4)) {
                    if (atomicReferenceFieldUpdater.get(n62Var3) != n62Var) {
                        break;
                    }
                }
                n62Var = n62Var3;
            }
        }
        return n62Var;
    }

    public final void g(n62 n62Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            n62 n62Var2 = (n62) atomicReferenceFieldUpdater.get(n62Var);
            if (h() != n62Var) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(n62Var, n62Var2, this)) {
                    if (j()) {
                        n62Var.f();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(n62Var) == n62Var2);
        }
    }

    public final Object h() {
        while (true) {
            Object obj = R.get(this);
            if (!(obj instanceof zu2)) {
                return obj;
            }
            ((zu2) obj).a(this);
        }
    }

    public final n62 i() {
        n62 n62Var;
        Object objH = h();
        tj3 tj3Var = objH instanceof tj3 ? (tj3) objH : null;
        if (tj3Var != null && (n62Var = tj3Var.a) != null) {
            return n62Var;
        }
        xv1.d(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (n62) objH;
    }

    public boolean j() {
        return h() instanceof tj3;
    }

    public String toString() {
        return new m62(this) + '@' + sn0.b(this);
    }
}
