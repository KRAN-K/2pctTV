package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cg0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(cg0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(cg0.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public cg0(dr3 dr3Var) {
        this._prev$volatile = dr3Var;
    }

    public final void a() {
        b.set(this, null);
    }

    public final cg0 c() {
        Object obj = a.get(this);
        if (obj == bv2.a) {
            return null;
        }
        return (cg0) obj;
    }

    public abstract boolean d();

    public final void e() {
        cg0 cg0VarC;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            cg0 cg0Var = (cg0) atomicReferenceFieldUpdater.get(this);
            while (cg0Var != null && cg0Var.d()) {
                cg0Var = (cg0) atomicReferenceFieldUpdater.get(cg0Var);
            }
            cg0 cg0VarC2 = c();
            xv1.c(cg0VarC2);
            while (cg0VarC2.d() && (cg0VarC = cg0VarC2.c()) != null) {
                cg0VarC2 = cg0VarC;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(cg0VarC2);
                cg0 cg0Var2 = ((cg0) obj) == null ? null : cg0Var;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(cg0VarC2, obj, cg0Var2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(cg0VarC2) != obj) {
                    }
                }
            }
            if (cg0Var != null) {
                a.set(cg0Var, cg0VarC2);
            }
            if (!cg0VarC2.d() || cg0VarC2.c() == null) {
                if (cg0Var == null || !cg0Var.d()) {
                    return;
                }
            }
        }
    }
}
