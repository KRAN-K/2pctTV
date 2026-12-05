package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t31 implements x31, z31 {
    public static final boolean h = Log.isLoggable("Engine", 2);
    public final qd1 a;
    public final im0 b;
    public final q72 c;
    public final qi4 d;
    public final ka e;
    public final ne1 f;
    public final r74 g;

    public t31(q72 q72Var, ze1 ze1Var, vh1 vh1Var, vh1 vh1Var2, vh1 vh1Var3, vh1 vh1Var4) {
        this.c = q72Var;
        fj0 fj0Var = new fj0(ze1Var);
        r74 r74Var = new r74(5);
        this.g = r74Var;
        synchronized (this) {
            synchronized (r74Var) {
                r74Var.V = this;
            }
        }
        this.b = new im0(6);
        this.a = new qd1(6);
        qi4 qi4Var = new qi4();
        qi4Var.X = uh5.b(150, new m35(qi4Var, 27));
        qi4Var.R = vh1Var;
        qi4Var.S = vh1Var2;
        qi4Var.T = vh1Var3;
        qi4Var.U = vh1Var4;
        qi4Var.V = this;
        qi4Var.W = this;
        this.d = qi4Var;
        this.f = new ne1(fj0Var);
        this.e = new ka(5);
        q72Var.d = this;
    }

    public static void e(al3 al3Var) {
        if (!(al3Var instanceof a41)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((a41) al3Var).e();
    }

    public final ah2 a(qh1 qh1Var, Object obj, h02 h02Var, int i, int i2, Class cls, Class cls2, sa3 sa3Var, uv0 uv0Var, hz hzVar, boolean z, boolean z2, lv2 lv2Var, boolean z3, boolean z4, aw3 aw3Var, Executor executor) {
        long jElapsedRealtimeNanos;
        if (h) {
            int i3 = x62.a;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        this.b.getClass();
        y31 y31Var = new y31(obj, h02Var, i, i2, hzVar, cls, cls2, lv2Var);
        synchronized (this) {
            try {
                a41 a41VarB = b(y31Var, z3, jElapsedRealtimeNanos);
                if (a41VarB == null) {
                    return f(qh1Var, obj, h02Var, i, i2, cls, cls2, sa3Var, uv0Var, hzVar, z, z2, lv2Var, z3, z4, aw3Var, executor, y31Var, jElapsedRealtimeNanos);
                }
                aw3Var.h(a41VarB, 5);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final a41 b(y31 y31Var, boolean z, long j) throws Throwable {
        Throwable th;
        a41 a41Var;
        Throwable th2;
        t31 t31Var;
        y31 y31Var2;
        a41 a41Var2;
        if (z) {
            r74 r74Var = this.g;
            synchronized (r74Var) {
                try {
                    t4 t4Var = (t4) ((HashMap) r74Var.T).get(y31Var);
                    if (t4Var == null) {
                        a41Var = null;
                    } else {
                        a41Var = (a41) t4Var.get();
                        if (a41Var == null) {
                            try {
                                r74Var.C(t4Var);
                            } catch (Throwable th3) {
                                th = th3;
                                while (true) {
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                    th = th4;
                                }
                            }
                        }
                    }
                    if (a41Var != null) {
                        a41Var.a();
                    }
                    if (a41Var != null) {
                        if (h) {
                            int i = x62.a;
                            SystemClock.elapsedRealtimeNanos();
                            Objects.toString(y31Var);
                        }
                        return a41Var;
                    }
                    q72 q72Var = this.c;
                    synchronized (q72Var) {
                        try {
                            Object objRemove = ((LinkedHashMap) q72Var.c).remove(y31Var);
                            if (objRemove != null) {
                                try {
                                    q72Var.b -= (long) q72Var.d(objRemove);
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    while (true) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th6) {
                                            th2 = th6;
                                        }
                                        th2 = th6;
                                    }
                                }
                            }
                            al3 al3Var = (al3) objRemove;
                            if (al3Var == null) {
                                t31Var = this;
                                y31Var2 = y31Var;
                                a41Var2 = null;
                            } else if (al3Var instanceof a41) {
                                a41Var2 = (a41) al3Var;
                                t31Var = this;
                                y31Var2 = y31Var;
                            } else {
                                t31Var = this;
                                y31Var2 = y31Var;
                                a41Var2 = new a41(al3Var, true, true, y31Var2, t31Var);
                            }
                            if (a41Var2 != null) {
                                a41Var2.a();
                                t31Var.g.b(y31Var2, a41Var2);
                            }
                            if (a41Var2 != null) {
                                if (h) {
                                    int i2 = x62.a;
                                    SystemClock.elapsedRealtimeNanos();
                                    Objects.toString(y31Var2);
                                }
                                return a41Var2;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            }
        }
        return null;
    }

    public final synchronized void c(w31 w31Var, h02 h02Var, a41 a41Var) {
        if (a41Var != null) {
            try {
                if (a41Var.R) {
                    this.g.b(h02Var, a41Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        qd1 qd1Var = this.a;
        qd1Var.getClass();
        w31Var.getClass();
        HashMap map = (HashMap) qd1Var.S;
        if (w31Var.equals(map.get(h02Var))) {
            map.remove(h02Var);
        }
    }

    public final void d(h02 h02Var, a41 a41Var) {
        r74 r74Var = this.g;
        synchronized (r74Var) {
            t4 t4Var = (t4) ((HashMap) r74Var.T).remove(h02Var);
            if (t4Var != null) {
                t4Var.c = null;
                t4Var.clear();
            }
        }
        if (a41Var.R) {
        } else {
            this.e.i(a41Var, false);
        }
    }

    public final ah2 f(qh1 qh1Var, Object obj, h02 h02Var, int i, int i2, Class cls, Class cls2, sa3 sa3Var, uv0 uv0Var, Map map, boolean z, boolean z2, lv2 lv2Var, boolean z3, boolean z4, aw3 aw3Var, Executor executor, y31 y31Var, long j) {
        vh1 vh1Var;
        w31 w31Var = (w31) ((HashMap) this.a.S).get(y31Var);
        if (w31Var != null) {
            w31Var.b(aw3Var, executor);
            if (h) {
                int i3 = x62.a;
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(y31Var);
            }
            return new ah2(this, aw3Var, w31Var);
        }
        w31 w31Var2 = (w31) ((l65) this.d.X).c();
        synchronized (w31Var2) {
            w31Var2.b0 = y31Var;
            w31Var2.c0 = z3;
            w31Var2.d0 = z4;
        }
        ne1 ne1Var = this.f;
        wn0 wn0Var = (wn0) ((l65) ne1Var.U).c();
        int i4 = ne1Var.S;
        ne1Var.S = i4 + 1;
        un0 un0Var = wn0Var.R;
        fj0 fj0Var = wn0Var.U;
        un0Var.c = qh1Var;
        un0Var.d = obj;
        un0Var.n = h02Var;
        un0Var.e = i;
        un0Var.f = i2;
        un0Var.p = uv0Var;
        un0Var.g = cls;
        un0Var.h = fj0Var;
        un0Var.k = cls2;
        un0Var.o = sa3Var;
        un0Var.i = lv2Var;
        un0Var.j = map;
        un0Var.q = z;
        un0Var.r = z2;
        wn0Var.Y = qh1Var;
        wn0Var.Z = h02Var;
        wn0Var.a0 = sa3Var;
        wn0Var.b0 = y31Var;
        wn0Var.c0 = i;
        wn0Var.d0 = i2;
        wn0Var.e0 = uv0Var;
        wn0Var.f0 = lv2Var;
        wn0Var.g0 = w31Var2;
        wn0Var.h0 = i4;
        wn0Var.s0 = 1;
        wn0Var.i0 = obj;
        qd1 qd1Var = this.a;
        qd1Var.getClass();
        ((HashMap) qd1Var.S).put(y31Var, w31Var2);
        w31Var2.b(aw3Var, executor);
        synchronized (w31Var2) {
            w31Var2.k0 = wn0Var;
            int iH = wn0Var.h(1);
            if (iH == 2 || iH == 3) {
                vh1Var = w31Var2.X;
            } else {
                vh1Var = w31Var2.d0 ? w31Var2.Z : w31Var2.Y;
            }
            vh1Var.execute(wn0Var);
        }
        if (h) {
            int i5 = x62.a;
            SystemClock.elapsedRealtimeNanos();
            Objects.toString(y31Var);
        }
        return new ah2(this, aw3Var, w31Var2);
    }
}
