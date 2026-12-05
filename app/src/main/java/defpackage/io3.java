package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class io3 implements x12, Serializable {
    public static final AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(io3.class, Object.class, "S");
    public volatile u02 R;
    public volatile Object S;

    /* JADX WARN: Type inference failed for: r0v1, types: [bf1, u02] */
    @Override // defpackage.x12
    public final Object getValue() {
        Object obj = this.S;
        v01 v01Var = v01.m0;
        if (obj != v01Var) {
            return obj;
        }
        ?? r0 = this.R;
        if (r0 != 0) {
            Object objInvoke = r0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, v01Var, objInvoke)) {
                if (atomicReferenceFieldUpdater.get(this) != v01Var) {
                }
            }
            this.R = null;
            return objInvoke;
        }
        return this.S;
    }

    public final String toString() {
        return this.S != v01.m0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
