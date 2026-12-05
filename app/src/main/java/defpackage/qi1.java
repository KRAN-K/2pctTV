package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qi1 implements jp3, ou2, y51 {
    public final Context R;
    public final ht0 T;
    public boolean U;
    public final eb3 X;
    public final h93 Y;
    public final hg0 Z;
    public Boolean b0;
    public final yb4 c0;
    public final i65 d0;
    public final fw0 e0;
    public final HashMap S = new HashMap();
    public final Object V = new Object();
    public final t65 W = new t65(15);
    public final HashMap a0 = new HashMap();

    static {
        z62.e("GreedyScheduler");
    }

    public qi1(Context context, hg0 hg0Var, r74 r74Var, eb3 eb3Var, h93 h93Var, i65 i65Var) {
        this.R = context;
        qk5 qk5Var = (qk5) hg0Var.j;
        this.T = new ht0(this, qk5Var, (t14) hg0Var.g);
        xv1.f(qk5Var, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        fw0 fw0Var = new fw0();
        fw0Var.S = qk5Var;
        fw0Var.T = h93Var;
        fw0Var.R = millis;
        fw0Var.U = new Object();
        fw0Var.V = new LinkedHashMap();
        this.e0 = fw0Var;
        this.d0 = i65Var;
        this.c0 = new yb4(r74Var);
        this.Z = hg0Var;
        this.X = eb3Var;
        this.Y = h93Var;
    }

    @Override // defpackage.ou2
    public final void a(q65 q65Var, qi0 qi0Var) {
        d65 d65VarA = wv1.a(q65Var);
        boolean z = qi0Var instanceof oi0;
        h93 h93Var = this.Y;
        fw0 fw0Var = this.e0;
        t65 t65Var = this.W;
        if (z) {
            if (t65Var.i(d65VarA)) {
                return;
            }
            z62 z62VarD = z62.d();
            d65VarA.toString();
            z62VarD.getClass();
            a04 a04VarY = t65Var.y(d65VarA);
            fw0Var.u(a04VarY);
            ((i65) h93Var.T).a(new xh0((eb3) h93Var.S, a04VarY, (k65) null));
            return;
        }
        z62 z62VarD2 = z62.d();
        d65VarA.toString();
        z62VarD2.getClass();
        a04 a04VarQ = t65Var.q(d65VarA);
        if (a04VarQ != null) {
            fw0Var.j(a04VarQ);
            int i = ((pi0) qi0Var).a;
            h93Var.getClass();
            h93Var.n(a04VarQ, i);
        }
    }

    @Override // defpackage.y51
    public final void b(d65 d65Var, boolean z) {
        dx1 dx1Var;
        a04 a04VarQ = this.W.q(d65Var);
        if (a04VarQ != null) {
            this.e0.j(a04VarQ);
        }
        synchronized (this.V) {
            dx1Var = (dx1) this.S.remove(d65Var);
        }
        if (dx1Var != null) {
            z62 z62VarD = z62.d();
            Objects.toString(d65Var);
            z62VarD.getClass();
            dx1Var.d(null);
        }
        if (z) {
            return;
        }
        synchronized (this.V) {
            this.a0.remove(d65Var);
        }
    }

    @Override // defpackage.jp3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.jp3
    public final void d(String str) {
        Runnable runnable;
        if (this.b0 == null) {
            this.b0 = Boolean.valueOf(cb3.a(this.R, this.Z));
        }
        if (!this.b0.booleanValue()) {
            z62.d().getClass();
            return;
        }
        if (!this.U) {
            this.X.a(this);
            this.U = true;
        }
        z62.d().getClass();
        ht0 ht0Var = this.T;
        if (ht0Var != null && (runnable = (Runnable) ht0Var.d.remove(str)) != null) {
            ((Handler) ht0Var.b.S).removeCallbacks(runnable);
        }
        for (a04 a04Var : this.W.s(str)) {
            this.e0.j(a04Var);
            h93 h93Var = this.Y;
            h93Var.getClass();
            h93Var.n(a04Var, -512);
        }
    }

    @Override // defpackage.jp3
    public final void e(q65... q65VarArr) {
        long jMax;
        if (this.b0 == null) {
            this.b0 = Boolean.valueOf(cb3.a(this.R, this.Z));
        }
        if (!this.b0.booleanValue()) {
            z62.d().getClass();
            return;
        }
        int i = 1;
        if (!this.U) {
            this.X.a(this);
            this.U = true;
        }
        HashSet<q65> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        int length = q65VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            q65 q65Var = q65VarArr[i2];
            if (!this.W.i(wv1.a(q65Var))) {
                synchronized (this.V) {
                    try {
                        d65 d65VarA = wv1.a(q65Var);
                        pi1 pi1Var = (pi1) this.a0.get(d65VarA);
                        if (pi1Var == null) {
                            int i3 = q65Var.k;
                            ((t14) this.Z.g).getClass();
                            pi1Var = new pi1(i3, System.currentTimeMillis());
                            this.a0.put(d65VarA, pi1Var);
                        }
                        jMax = (((long) Math.max((q65Var.k - pi1Var.a) - 5, 0)) * 30000) + pi1Var.b;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jMax2 = Math.max(q65Var.a(), jMax);
                ((t14) this.Z.g).getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (q65Var.b == i) {
                    if (jCurrentTimeMillis < jMax2) {
                        ht0 ht0Var = this.T;
                        if (ht0Var != null) {
                            qk5 qk5Var = ht0Var.b;
                            HashMap map = ht0Var.d;
                            Runnable runnable = (Runnable) map.remove(q65Var.a);
                            if (runnable != null) {
                                ((Handler) qk5Var.S).removeCallbacks(runnable);
                            }
                            kg1 kg1Var = new kg1(5, ht0Var, q65Var, false);
                            map.put(q65Var.a, kg1Var);
                            ht0Var.c.getClass();
                            ((Handler) qk5Var.S).postDelayed(kg1Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (q65Var.b()) {
                        li0 li0Var = q65Var.j;
                        if (li0Var.c) {
                            z62 z62VarD = z62.d();
                            q65Var.toString();
                            z62VarD.getClass();
                        } else if (li0Var.h.isEmpty()) {
                            hashSet.add(q65Var);
                            hashSet2.add(q65Var.a);
                        } else {
                            z62 z62VarD2 = z62.d();
                            q65Var.toString();
                            z62VarD2.getClass();
                        }
                    } else if (!this.W.i(wv1.a(q65Var))) {
                        z62.d().getClass();
                        t65 t65Var = this.W;
                        t65Var.getClass();
                        a04 a04VarY = t65Var.y(wv1.a(q65Var));
                        this.e0.u(a04VarY);
                        h93 h93Var = this.Y;
                        ((i65) h93Var.T).a(new xh0((eb3) h93Var.S, a04VarY, (k65) null));
                    }
                }
            }
            i2++;
            i = 1;
        }
        synchronized (this.V) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    z62.d().getClass();
                    for (q65 q65Var2 : hashSet) {
                        d65 d65VarA2 = wv1.a(q65Var2);
                        if (!this.S.containsKey(d65VarA2)) {
                            this.S.put(d65VarA2, w55.a(this.c0, q65Var2, (a61) this.d0.b, this));
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
