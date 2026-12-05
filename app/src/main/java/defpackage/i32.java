package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i32 extends mk0 implements et0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Y = AtomicIntegerFieldUpdater.newUpdater(i32.class, "runningWorkers$volatile");
    public final mk0 T;
    public final int U;
    public final /* synthetic */ et0 V;
    public final o62 W;
    public final Object X;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public i32(mk0 mk0Var, int i) {
        this.T = mk0Var;
        this.U = i;
        et0 et0Var = mk0Var instanceof et0 ? (et0) mk0Var : null;
        this.V = et0Var == null ? lq0.a : et0Var;
        this.W = new o62();
        this.X = new Object();
    }

    @Override // defpackage.et0
    public final ow0 E(long j, ub4 ub4Var, kk0 kk0Var) {
        return this.V.E(j, ub4Var, kk0Var);
    }

    @Override // defpackage.et0
    public final void G(long j, f40 f40Var) {
        this.V.G(j, f40Var);
    }

    @Override // defpackage.mk0
    public final void T(kk0 kk0Var, Runnable runnable) {
        Runnable runnableX;
        this.W.a(runnable);
        if (Y.get(this) >= this.U || !Y() || (runnableX = X()) == null) {
            return;
        }
        this.T.T(this, new lg1(9, this, runnableX, false));
    }

    @Override // defpackage.mk0
    public final void U(kk0 kk0Var, Runnable runnable) {
        Runnable runnableX;
        this.W.a(runnable);
        if (Y.get(this) >= this.U || !Y() || (runnableX = X()) == null) {
            return;
        }
        this.T.U(this, new lg1(9, this, runnableX, false));
    }

    public final Runnable X() {
        while (true) {
            Runnable runnable = (Runnable) this.W.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.X) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Y;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.W.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean Y() {
        synchronized (this.X) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Y;
            if (atomicIntegerFieldUpdater.get(this) >= this.U) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
