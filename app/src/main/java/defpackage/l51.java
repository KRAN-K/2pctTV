package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l51 extends m51 implements et0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(l51.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(l51.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater Z = AtomicIntegerFieldUpdater.newUpdater(l51.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    public ow0 E(long j, ub4 ub4Var, kk0 kk0Var) {
        return lq0.a.E(j, ub4Var, kk0Var);
    }

    @Override // defpackage.et0
    public final void G(long j, f40 f40Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            h51 h51Var = new h51(this, j2 + jNanoTime, f40Var);
            h0(jNanoTime, h51Var);
            f40Var.x(new z30(h51Var, 2));
        }
    }

    @Override // defpackage.mk0
    public final void T(kk0 kk0Var, Runnable runnable) {
        e0(runnable);
    }

    @Override // defpackage.m51
    public final long b0() {
        Runnable runnable;
        j51 j51Var;
        j51 j51VarB;
        if (!c0()) {
            k51 k51Var = (k51) Y.get(this);
            if (k51Var != null && ya4.b.get(k51Var) != 0) {
                long jNanoTime = System.nanoTime();
                do {
                    synchronized (k51Var) {
                        try {
                            j51[] j51VarArr = k51Var.a;
                            j51 j51Var2 = j51VarArr != null ? j51VarArr[0] : null;
                            if (j51Var2 == null) {
                                j51VarB = null;
                            } else {
                                j51VarB = ((jNanoTime - j51Var2.R) > 0L ? 1 : ((jNanoTime - j51Var2.R) == 0L ? 0 : -1)) >= 0 ? f0(j51Var2) : false ? k51Var.b(0) : null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } while (j51VarB != null);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            loop1: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj != null) {
                    if (obj instanceof q62) {
                        q62 q62Var = (q62) obj;
                        Object objD = q62Var.d();
                        if (objD != q62.g) {
                            runnable = (Runnable) objD;
                            break;
                        }
                        q62 q62VarC = q62Var.c();
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, q62VarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                        }
                    } else if (obj != ph5.b) {
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                                runnable = (Runnable) obj;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == obj);
                    }
                }
                runnable = null;
                break;
            }
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            kg kgVar = this.V;
            if (((kgVar == null || kgVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = X.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof q62) {
                        long j = q62.f.get((q62) obj2);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                        }
                    } else if (obj2 == ph5.b) {
                        return Long.MAX_VALUE;
                    }
                }
                k51 k51Var2 = (k51) Y.get(this);
                if (k51Var2 != null) {
                    synchronized (k51Var2) {
                        j51[] j51VarArr2 = k51Var2.a;
                        j51Var = j51VarArr2 != null ? j51VarArr2[0] : null;
                    }
                    if (j51Var != null) {
                        long jNanoTime2 = j51Var.R - System.nanoTime();
                        if (jNanoTime2 >= 0) {
                            return jNanoTime2;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void e0(Runnable runnable) {
        if (!f0(runnable)) {
            kq0.a0.e0(runnable);
            return;
        }
        Thread threadZ = Z();
        if (Thread.currentThread() != threadZ) {
            LockSupport.unpark(threadZ);
        }
    }

    public final boolean f0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (Z.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof q62)) {
                if (obj == ph5.b) {
                    return false;
                }
                q62 q62Var = new q62(8, true);
                q62Var.a((Runnable) obj);
                q62Var.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, q62Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            q62 q62Var2 = (q62) obj;
            int iA = q62Var2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                q62 q62VarC = q62Var2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, q62VarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    public final boolean g0() {
        Object obj;
        long j;
        kg kgVar = this.V;
        if (kgVar != null ? kgVar.isEmpty() : true) {
            k51 k51Var = (k51) Y.get(this);
            if (k51Var == null) {
                obj = X.get(this);
                if (obj != null) {
                    if (obj instanceof q62) {
                        j = q62.f.get((q62) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == ph5.b) {
                    }
                }
                return true;
            }
            if (ya4.b.get(k51Var) == 0) {
                obj = X.get(this);
                if (obj != null) {
                    if (obj instanceof q62) {
                        j = q62.f.get((q62) obj);
                        if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                            return true;
                        }
                        return false;
                    }
                    if (obj == ph5.b) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void h0(long j, j51 j51Var) {
        int iA;
        Thread threadZ;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        j51 j51Var2 = null;
        if (Z.get(this) != 0) {
            iA = 1;
        } else {
            k51 k51Var = (k51) atomicReferenceFieldUpdater.get(this);
            if (k51Var == null) {
                k51 k51Var2 = new k51();
                k51Var2.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, k51Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                xv1.c(obj);
                k51Var = (k51) obj;
            }
            iA = j51Var.a(j, k51Var, this);
        }
        if (iA != 0) {
            if (iA == 1) {
                d0(j, j51Var);
                return;
            } else {
                if (iA != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        k51 k51Var3 = (k51) atomicReferenceFieldUpdater.get(this);
        if (k51Var3 != null) {
            synchronized (k51Var3) {
                j51[] j51VarArr = k51Var3.a;
                j51Var2 = j51VarArr != null ? j51VarArr[0] : null;
            }
        }
        if (j51Var2 != j51Var || Thread.currentThread() == (threadZ = Z())) {
            return;
        }
        LockSupport.unpark(threadZ);
    }

    @Override // defpackage.m51
    public void shutdown() {
        j51 j51VarB;
        xa4.a.set(null);
        Z.set(this, 1);
        y11 y11Var = ph5.b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, y11Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof q62) {
                ((q62) obj).b();
                break;
            } else {
                if (obj == y11Var) {
                    break;
                }
                q62 q62Var = new q62(8, true);
                q62Var.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, q62Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (b0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            k51 k51Var = (k51) Y.get(this);
            if (k51Var == null) {
                return;
            }
            synchronized (k51Var) {
                j51VarB = ya4.b.get(k51Var) > 0 ? k51Var.b(0) : null;
            }
            if (j51VarB == null) {
                return;
            } else {
                d0(jNanoTime, j51VarB);
            }
        }
    }
}
