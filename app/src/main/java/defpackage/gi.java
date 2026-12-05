package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gi extends zu2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(gi.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = wv1.a;

    @Override // defpackage.zu2
    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        y11 y11Var = wv1.a;
        if (obj2 == y11Var) {
            y11 y11VarC = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == y11Var) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, y11Var, y11VarC)) {
                    if (atomicReferenceFieldUpdater.get(this) != y11Var) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                    }
                }
                obj2 = y11VarC;
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract y11 c(Object obj);
}
