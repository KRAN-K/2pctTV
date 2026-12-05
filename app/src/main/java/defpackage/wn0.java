package defpackage;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wn0 implements rm0, Runnable, Comparable, a81 {
    public final fj0 U;
    public final l83 V;
    public qh1 Y;
    public h02 Z;
    public sa3 a0;
    public y31 b0;
    public int c0;
    public int d0;
    public uv0 e0;
    public lv2 f0;
    public w31 g0;
    public int h0;
    public Object i0;
    public Thread j0;
    public h02 k0;
    public h02 l0;
    public Object m0;
    public qm0 n0;
    public volatile sm0 o0;
    public volatile boolean p0;
    public volatile boolean q0;
    public int r0;
    public int s0;
    public int t0;
    public final un0 R = new un0();
    public final ArrayList S = new ArrayList();
    public final h04 T = new h04();
    public final l65 W = new l65(10, false);
    public final rj X = new rj();

    public wn0(fj0 fj0Var, l65 l65Var) {
        this.U = fj0Var;
        this.V = l65Var;
    }

    @Override // defpackage.a81
    public final h04 a() {
        return this.T;
    }

    @Override // defpackage.rm0
    public final void b(h02 h02Var, Object obj, qm0 qm0Var, int i, h02 h02Var2) {
        this.k0 = h02Var;
        this.m0 = obj;
        this.n0 = qm0Var;
        this.t0 = i;
        this.l0 = h02Var2;
        if (Thread.currentThread() == this.j0) {
            f();
            return;
        }
        this.s0 = 3;
        w31 w31Var = this.g0;
        (w31Var.d0 ? w31Var.Z : w31Var.Y).execute(this);
    }

    @Override // defpackage.rm0
    public final void c(h02 h02Var, Exception exc, qm0 qm0Var, int i) {
        qm0Var.c();
        sh1 sh1Var = new sh1("Fetching data failed", Collections.singletonList(exc));
        Class clsA = qm0Var.a();
        sh1Var.S = h02Var;
        sh1Var.T = i;
        sh1Var.U = clsA;
        this.S.add(sh1Var);
        if (Thread.currentThread() == this.j0) {
            l();
            return;
        }
        this.s0 = 2;
        w31 w31Var = this.g0;
        (w31Var.d0 ? w31Var.Z : w31Var.Y).execute(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wn0 wn0Var = (wn0) obj;
        int iOrdinal = this.a0.ordinal() - wn0Var.a0.ordinal();
        return iOrdinal == 0 ? this.h0 - wn0Var.h0 : iOrdinal;
    }

    public final al3 d(qm0 qm0Var, Object obj, int i) {
        if (obj == null) {
            qm0Var.c();
            return null;
        }
        try {
            int i2 = x62.a;
            SystemClock.elapsedRealtimeNanos();
            al3 al3VarE = e(i, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                al3VarE.toString();
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(this.b0);
                Thread.currentThread().getName();
            }
            return al3VarE;
        } finally {
            qm0Var.c();
        }
    }

    public final al3 e(int i, Object obj) {
        wm0 wm0VarB;
        s52 s52VarC = this.R.c(obj.getClass());
        lv2 lv2Var = this.f0;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z = i == 4 || this.R.r;
            hv2 hv2Var = lx0.i;
            Boolean bool = (Boolean) lv2Var.c(hv2Var);
            if (bool == null || (bool.booleanValue() && !z)) {
                lv2Var = new lv2();
                lv2Var.b.k(this.f0.b);
                lv2Var.b.put(hv2Var, Boolean.valueOf(z));
            }
        }
        lv2 lv2Var2 = lv2Var;
        m35 m35Var = (m35) this.Y.b.e;
        synchronized (m35Var) {
            try {
                vm0 vm0Var = (vm0) ((HashMap) m35Var.S).get(obj.getClass());
                if (vm0Var == null) {
                    for (vm0 vm0Var2 : ((HashMap) m35Var.S).values()) {
                        if (vm0Var2.a().isAssignableFrom(obj.getClass())) {
                            vm0Var = vm0Var2;
                            break;
                        }
                    }
                }
                if (vm0Var == null) {
                    vm0Var = m35.T;
                }
                wm0VarB = vm0Var.b(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return s52VarC.a(this.c0, this.d0, wm0VarB, lv2Var2, new jf4(this, i, 3));
        } finally {
            wm0VarB.c();
        }
    }

    public final void f() {
        al3 al3VarD;
        boolean zB;
        if (Log.isLoggable("DecodeJob", 2)) {
            String str = "data: " + this.m0 + ", cache key: " + this.k0 + ", fetcher: " + this.n0;
            int i = x62.a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(this.b0);
            if (str != null) {
                ", ".concat(str);
            }
            Thread.currentThread().getName();
        }
        r62 r62Var = null;
        try {
            al3VarD = d(this.n0, this.m0, this.t0);
        } catch (sh1 e) {
            h02 h02Var = this.l0;
            int i2 = this.t0;
            e.S = h02Var;
            e.T = i2;
            e.U = null;
            this.S.add(e);
            al3VarD = null;
        }
        if (al3VarD == null) {
            l();
            return;
        }
        int i3 = this.t0;
        if (al3VarD instanceof ju1) {
            ((ju1) al3VarD).a();
        }
        boolean z = false;
        if (((r62) this.W.U) != null) {
            r62Var = (r62) r62.V.c();
            r62Var.U = false;
            r62Var.T = true;
            r62Var.S = al3VarD;
            al3VarD = r62Var;
        }
        n();
        w31 w31Var = this.g0;
        synchronized (w31Var) {
            w31Var.e0 = al3VarD;
            w31Var.f0 = i3;
        }
        synchronized (w31Var) {
            try {
                w31Var.S.a();
                if (w31Var.l0) {
                    w31Var.e0.b();
                    w31Var.g();
                } else {
                    if (w31Var.R.R.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (w31Var.g0) {
                        throw new IllegalStateException("Already have resource");
                    }
                    hl0 hl0Var = w31Var.V;
                    al3 al3Var = w31Var.e0;
                    boolean z2 = w31Var.c0;
                    y31 y31Var = w31Var.b0;
                    z31 z31Var = w31Var.T;
                    hl0Var.getClass();
                    w31Var.j0 = new a41(al3Var, z2, true, y31Var, z31Var);
                    w31Var.g0 = true;
                    v31 v31Var = w31Var.R;
                    v31Var.getClass();
                    ArrayList arrayList = new ArrayList(v31Var.R);
                    w31Var.e(arrayList.size() + 1);
                    ((t31) w31Var.W).c(w31Var, w31Var.b0, w31Var.j0);
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        u31 u31Var = (u31) obj;
                        u31Var.b.execute(new kg1(6, w31Var, u31Var.a, z));
                    }
                    w31Var.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.r0 = 5;
        try {
            l65 l65Var = this.W;
            if (((r62) l65Var.U) != null) {
                fj0 fj0Var = this.U;
                lv2 lv2Var = this.f0;
                l65Var.getClass();
                try {
                    fj0Var.b().l((h02) l65Var.S, new l65((fl3) l65Var.T, (r62) l65Var.U, lv2Var, 9));
                    ((r62) l65Var.U).e();
                } catch (Throwable th2) {
                    ((r62) l65Var.U).e();
                    throw th2;
                }
            }
            if (r62Var != null) {
                r62Var.e();
            }
            rj rjVar = this.X;
            synchronized (rjVar) {
                rjVar.b = true;
                zB = rjVar.b();
            }
            if (zB) {
                j();
            }
        } catch (Throwable th3) {
            if (r62Var != null) {
                r62Var.e();
            }
            throw th3;
        }
    }

    public final sm0 g() {
        int iB = t00.B(this.r0);
        un0 un0Var = this.R;
        if (iB == 1) {
            return new bl3(un0Var, this);
        }
        if (iB == 2) {
            return new nm0(un0Var.a(), un0Var, this);
        }
        if (iB == 3) {
            return new sx3(un0Var, this);
        }
        if (iB == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(sc0.w(this.r0)));
    }

    public final int h(int i) {
        boolean z;
        boolean z2;
        int iB = t00.B(i);
        if (iB == 0) {
            switch (this.e0.a) {
                case 0:
                case 1:
                    z = false;
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                return 2;
            }
            return h(2);
        }
        if (iB != 1) {
            if (iB == 2) {
                return 4;
            }
            if (iB == 3 || iB == 5) {
                return 6;
            }
            throw new IllegalArgumentException("Unrecognized stage: ".concat(sc0.w(i)));
        }
        switch (this.e0.a) {
            case 0:
                z2 = false;
                break;
            case 1:
            default:
                z2 = true;
                break;
        }
        if (z2) {
            return 3;
        }
        return h(3);
    }

    public final void i() {
        boolean zB;
        n();
        sh1 sh1Var = new sh1("Failed to load resource", new ArrayList(this.S));
        w31 w31Var = this.g0;
        synchronized (w31Var) {
            w31Var.h0 = sh1Var;
        }
        synchronized (w31Var) {
            try {
                w31Var.S.a();
                if (w31Var.l0) {
                    w31Var.g();
                } else {
                    if (w31Var.R.R.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (w31Var.i0) {
                        throw new IllegalStateException("Already failed once");
                    }
                    w31Var.i0 = true;
                    y31 y31Var = w31Var.b0;
                    v31 v31Var = w31Var.R;
                    v31Var.getClass();
                    ArrayList arrayList = new ArrayList(v31Var.R);
                    w31Var.e(arrayList.size() + 1);
                    ((t31) w31Var.W).c(w31Var, y31Var, null);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        u31 u31Var = (u31) obj;
                        u31Var.b.execute(new lg1(7, w31Var, u31Var.a, false));
                    }
                    w31Var.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        rj rjVar = this.X;
        synchronized (rjVar) {
            rjVar.c = true;
            zB = rjVar.b();
        }
        if (zB) {
            j();
        }
    }

    public final void j() {
        rj rjVar = this.X;
        synchronized (rjVar) {
            rjVar.b = false;
            rjVar.a = false;
            rjVar.c = false;
        }
        l65 l65Var = this.W;
        l65Var.S = null;
        l65Var.T = null;
        l65Var.U = null;
        un0 un0Var = this.R;
        un0Var.c = null;
        un0Var.d = null;
        un0Var.n = null;
        un0Var.g = null;
        un0Var.k = null;
        un0Var.i = null;
        un0Var.o = null;
        un0Var.j = null;
        un0Var.p = null;
        un0Var.a.clear();
        un0Var.l = false;
        un0Var.b.clear();
        un0Var.m = false;
        this.p0 = false;
        this.Y = null;
        this.Z = null;
        this.f0 = null;
        this.a0 = null;
        this.b0 = null;
        this.g0 = null;
        this.r0 = 0;
        this.o0 = null;
        this.j0 = null;
        this.k0 = null;
        this.m0 = null;
        this.t0 = 0;
        this.n0 = null;
        this.q0 = false;
        this.i0 = null;
        this.S.clear();
        this.V.a(this);
    }

    public final void k() {
        this.s0 = 2;
        w31 w31Var = this.g0;
        (w31Var.d0 ? w31Var.Z : w31Var.Y).execute(this);
    }

    public final void l() {
        this.j0 = Thread.currentThread();
        int i = x62.a;
        SystemClock.elapsedRealtimeNanos();
        boolean zA = false;
        while (!this.q0 && this.o0 != null && !(zA = this.o0.a())) {
            this.r0 = h(this.r0);
            this.o0 = g();
            if (this.r0 == 4) {
                k();
                return;
            }
        }
        if ((this.r0 == 6 || this.q0) && !zA) {
            i();
        }
    }

    public final void m() {
        String str;
        int iB = t00.B(this.s0);
        if (iB == 0) {
            this.r0 = h(1);
            this.o0 = g();
            l();
        } else {
            if (iB == 1) {
                l();
                return;
            }
            if (iB == 2) {
                f();
                return;
            }
            int i = this.s0;
            if (i == 1) {
                str = "INITIALIZE";
            } else if (i != 2) {
                str = i != 3 ? "null" : "DECODE_DATA";
            } else {
                str = "SWITCH_TO_SOURCE_SERVICE";
            }
            throw new IllegalStateException("Unrecognized run reason: ".concat(str));
        }
    }

    public final void n() {
        this.T.a();
        if (this.p0) {
            throw new IllegalStateException("Already notified", this.S.isEmpty() ? null : (Throwable) t00.h(1, this.S));
        }
        this.p0 = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qm0 qm0Var = this.n0;
        try {
            try {
                try {
                    if (this.q0) {
                        i();
                        if (qm0Var != null) {
                            qm0Var.c();
                            return;
                        }
                        return;
                    }
                    m();
                    if (qm0Var != null) {
                        qm0Var.c();
                    }
                } catch (tz e) {
                    throw e;
                }
            } catch (Throwable th) {
                Log.isLoggable("DecodeJob", 3);
                if (this.r0 != 5) {
                    this.S.add(th);
                    i();
                }
                if (!this.q0) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (qm0Var != null) {
                qm0Var.c();
            }
            throw th2;
        }
    }
}
