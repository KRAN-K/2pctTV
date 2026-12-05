package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w31 implements a81 {
    public static final hl0 m0 = new hl0(6);
    public final z31 T;
    public final l83 U;
    public final x31 W;
    public final vh1 X;
    public final vh1 Y;
    public final vh1 Z;
    public y31 b0;
    public boolean c0;
    public boolean d0;
    public al3 e0;
    public int f0;
    public boolean g0;
    public sh1 h0;
    public boolean i0;
    public a41 j0;
    public wn0 k0;
    public volatile boolean l0;
    public final v31 R = new v31(new ArrayList(2));
    public final h04 S = new h04();
    public final AtomicInteger a0 = new AtomicInteger();
    public final hl0 V = m0;

    public w31(vh1 vh1Var, vh1 vh1Var2, vh1 vh1Var3, vh1 vh1Var4, t31 t31Var, t31 t31Var2, l65 l65Var) {
        this.X = vh1Var;
        this.Y = vh1Var2;
        this.Z = vh1Var4;
        this.W = t31Var;
        this.T = t31Var2;
        this.U = l65Var;
    }

    @Override // defpackage.a81
    public final h04 a() {
        return this.S;
    }

    public final synchronized void b(aw3 aw3Var, Executor executor) {
        try {
            this.S.a();
            this.R.R.add(new u31(aw3Var, executor));
            if (this.g0) {
                e(1);
                executor.execute(new kg1(6, this, aw3Var, false));
            } else if (this.i0) {
                e(1);
                executor.execute(new lg1(7, this, aw3Var, false));
            } else {
                j26.a("Cannot add callbacks to a cancelled EngineJob", !this.l0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c() {
        if (f()) {
            return;
        }
        this.l0 = true;
        wn0 wn0Var = this.k0;
        wn0Var.q0 = true;
        sm0 sm0Var = wn0Var.o0;
        if (sm0Var != null) {
            sm0Var.cancel();
        }
        x31 x31Var = this.W;
        y31 y31Var = this.b0;
        t31 t31Var = (t31) x31Var;
        synchronized (t31Var) {
            qd1 qd1Var = t31Var.a;
            qd1Var.getClass();
            HashMap map = (HashMap) qd1Var.S;
            if (equals(map.get(y31Var))) {
                map.remove(y31Var);
            }
        }
    }

    public final void d() {
        a41 a41Var;
        synchronized (this) {
            try {
                this.S.a();
                j26.a("Not yet complete!", f());
                int iDecrementAndGet = this.a0.decrementAndGet();
                j26.a("Can't decrement below 0", iDecrementAndGet >= 0);
                if (iDecrementAndGet == 0) {
                    a41Var = this.j0;
                    g();
                } else {
                    a41Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (a41Var != null) {
            a41Var.e();
        }
    }

    public final synchronized void e(int i) {
        a41 a41Var;
        j26.a("Not yet complete!", f());
        if (this.a0.getAndAdd(i) == 0 && (a41Var = this.j0) != null) {
            a41Var.a();
        }
    }

    public final boolean f() {
        return this.i0 || this.g0 || this.l0;
    }

    public final synchronized void g() {
        boolean zB;
        if (this.b0 == null) {
            throw new IllegalArgumentException();
        }
        this.R.R.clear();
        this.b0 = null;
        this.j0 = null;
        this.e0 = null;
        this.i0 = false;
        this.l0 = false;
        this.g0 = false;
        wn0 wn0Var = this.k0;
        rj rjVar = wn0Var.X;
        synchronized (rjVar) {
            rjVar.a = true;
            zB = rjVar.b();
        }
        if (zB) {
            wn0Var.j();
        }
        this.k0 = null;
        this.h0 = null;
        this.f0 = 0;
        this.U.a(this);
    }

    public final synchronized void h(aw3 aw3Var) {
        try {
            this.S.a();
            this.R.R.remove(new u31(aw3Var, b61.b));
            if (this.R.R.isEmpty()) {
                c();
                if (this.g0 || this.i0) {
                    if (this.a0.get() == 0) {
                        g();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
