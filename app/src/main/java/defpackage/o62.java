package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class o62 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(o62.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new q62(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            q62 q62Var = (q62) atomicReferenceFieldUpdater.get(this);
            int iA = q62Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                q62 q62VarC = q62Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, q62Var, q62VarC) && atomicReferenceFieldUpdater.get(this) == q62Var) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            q62 q62Var = (q62) atomicReferenceFieldUpdater.get(this);
            if (q62Var.b()) {
                return;
            }
            q62 q62VarC = q62Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, q62Var, q62VarC) && atomicReferenceFieldUpdater.get(this) == q62Var) {
            }
        }
    }

    public final int c() {
        q62 q62Var = (q62) a.get(this);
        q62Var.getClass();
        long j = q62.f.get(q62Var);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            q62 q62Var = (q62) atomicReferenceFieldUpdater.get(this);
            Object objD = q62Var.d();
            if (objD != q62.g) {
                return objD;
            }
            q62 q62VarC = q62Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, q62Var, q62VarC) && atomicReferenceFieldUpdater.get(this) == q62Var) {
            }
        }
    }
}
