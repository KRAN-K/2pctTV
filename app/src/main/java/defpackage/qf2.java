package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qf2 {
    public int A;
    public lg5 B;
    public rf2 C;
    public l65 D;
    public ah2 E;
    public final qd1 F;
    public final Context a;
    public boolean b;
    public x74 c;
    public pr0 d;
    public boolean e;
    public wd2 f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final HashMap i = new HashMap();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ei l;
    public final ze1 m;
    public final nf2 n;
    public final boolean o;
    public wf2 p;
    public bg2 q;
    public tf2 r;
    public tf2 s;
    public tf2 t;
    public gf2 u;
    public tf2 v;
    public ff2 w;
    public final HashMap x;
    public qe2 y;
    public qe2 z;

    public qf2(Context context) {
        ei eiVar = new ei();
        eiVar.U = 0;
        eiVar.V = 3;
        this.l = eiVar;
        this.m = new ze1(this, 8);
        this.n = new nf2(this);
        this.x = new HashMap();
        this.F = new qd1(this, 12);
        this.a = context;
        this.o = ((ActivityManager) context.getSystemService("activity")).isLowRamDevice();
    }

    public final void a(hf2 hf2Var, boolean z) {
        if (d(hf2Var) == null) {
            sf2 sf2Var = new sf2(hf2Var, z);
            this.j.add(sf2Var);
            qf2 qf2Var = vf2.c;
            this.n.b(513, sf2Var);
            n(sf2Var, hf2Var.X);
            vf2.b();
            hf2Var.U = this.m;
            hf2Var.h(this.y);
        }
    }

    public final String b(sf2 sf2Var, String str) {
        String strFlattenToShortString = ((ComponentName) sf2Var.d.S).flattenToShortString();
        boolean z = sf2Var.c;
        String strF = z ? str : sc0.f(strFlattenToShortString, ":", str);
        HashMap map = this.i;
        if (!z) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                if (((tf2) arrayList.get(i)).c.equals(strF)) {
                    break;
                }
                i++;
            }
            if (i >= 0) {
                int i2 = 2;
                while (true) {
                    Locale locale = Locale.US;
                    String strM = cd2.m(i2, strF, "_");
                    int size2 = arrayList.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            i3 = -1;
                            break;
                        }
                        if (((tf2) arrayList.get(i3)).c.equals(strM)) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < 0) {
                        map.put(new rw2(strFlattenToShortString, str), strM);
                        return strM;
                    }
                    i2++;
                }
            }
        }
        map.put(new rw2(strFlattenToShortString, str), strF);
        return strF;
    }

    public final tf2 c() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            tf2 tf2Var = (tf2) obj;
            if (tf2Var != this.r && tf2Var.c() == this.c && tf2Var.m("android.media.intent.category.LIVE_AUDIO") && !tf2Var.m("android.media.intent.category.LIVE_VIDEO") && tf2Var.f()) {
                return tf2Var;
            }
        }
        return this.r;
    }

    public final sf2 d(hf2 hf2Var) {
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((sf2) arrayList.get(i)).a == hf2Var) {
                return (sf2) arrayList.get(i);
            }
        }
        return null;
    }

    public final tf2 e() {
        tf2 tf2Var = this.t;
        if (tf2Var != null) {
            return tf2Var;
        }
        throw new IllegalStateException("There is no currently selected route.  The media router has not yet been fully initialized.");
    }

    public final boolean f() {
        if (!this.e) {
            return false;
        }
        bg2 bg2Var = this.q;
        return bg2Var == null || bg2Var.a;
    }

    public final void g() {
        if (this.t.e()) {
            List<tf2> listUnmodifiableList = Collections.unmodifiableList(this.t.u);
            HashSet hashSet = new HashSet();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                hashSet.add(((tf2) it.next()).c);
            }
            HashMap map = this.x;
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    gf2 gf2Var = (gf2) entry.getValue();
                    gf2Var.h(0);
                    gf2Var.d();
                    it2.remove();
                }
            }
            for (tf2 tf2Var : listUnmodifiableList) {
                if (!map.containsKey(tf2Var.c)) {
                    gf2 gf2VarE = tf2Var.c().e(tf2Var.b, this.t.b);
                    gf2VarE.e();
                    map.put(tf2Var.c, gf2VarE);
                }
            }
        }
    }

    public final void h(qf2 qf2Var, tf2 tf2Var, gf2 gf2Var, int i, tf2 tf2Var2, Collection collection) {
        lg5 lg5Var;
        rf2 rf2Var = this.C;
        if (rf2Var != null) {
            rf2Var.a();
            this.C = null;
        }
        rf2 rf2Var2 = new rf2(qf2Var, tf2Var, gf2Var, i, tf2Var2, collection);
        this.C = rf2Var2;
        if (rf2Var2.b != 3 || (lg5Var = this.B) == null) {
            rf2Var2.b();
            return;
        }
        tf2 tf2Var3 = this.t;
        a72 a72Var = lg5.c;
        tf2 tf2Var4 = rf2Var2.d;
        a72Var.a("Prepare transfer from Route(%s) to Route(%s)", tf2Var3, tf2Var4);
        zz zzVarA = f56.a(new z75(lg5Var, tf2Var3, tf2Var4));
        rf2 rf2Var3 = this.C;
        qf2 qf2Var2 = (qf2) rf2Var3.g.get();
        if (qf2Var2 == null || qf2Var2.C != rf2Var3) {
            rf2Var3.a();
            return;
        }
        if (rf2Var3.h != null) {
            throw new IllegalStateException("future is already set");
        }
        rf2Var3.h = zzVarA;
        dp0 dp0Var = new dp0(rf2Var3, 23);
        nf2 nf2Var = qf2Var2.n;
        Objects.requireNonNull(nf2Var);
        zzVarA.S.a(dp0Var, new kp0(nf2Var, 1));
    }

    public final void i(hf2 hf2Var) {
        sf2 sf2VarD = d(hf2Var);
        if (sf2VarD != null) {
            hf2Var.getClass();
            vf2.b();
            hf2Var.U = null;
            hf2Var.h(null);
            n(sf2VarD, null);
            this.n.b(514, sf2VarD);
            this.j.remove(sf2VarD);
        }
    }

    public final void j(tf2 tf2Var, int i) {
        if (!this.h.contains(tf2Var)) {
            Objects.toString(tf2Var);
            return;
        }
        if (!tf2Var.g) {
            tf2Var.toString();
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            hf2 hf2VarC = tf2Var.c();
            wd2 wd2Var = this.f;
            if (hf2VarC == wd2Var && this.t != tf2Var) {
                MediaRoute2Info mediaRoute2InfoI = wd2Var.i(tf2Var.b);
                if (mediaRoute2InfoI == null) {
                    return;
                }
                wd2Var.Z.transferTo(mediaRoute2InfoI);
                return;
            }
        }
        k(tf2Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:15:0x002e A[LOOP:0: B:13:0x002b->B:15:0x002e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0046  */
    public final void k(tf2 tf2Var, int i) {
        StackTraceElement[] stackTrace;
        int i2;
        if2 if2Var;
        if (vf2.c == null) {
            stackTrace = Thread.currentThread().getStackTrace();
            for (i2 = 3; i2 < stackTrace.length; i2++) {
                StackTraceElement stackTraceElement = stackTrace[i2];
                stackTraceElement.getClassName();
                stackTraceElement.getMethodName();
                stackTraceElement.getLineNumber();
            }
            if (vf2.c == null) {
                this.a.getPackageName();
            } else {
                this.a.getPackageName();
            }
        } else if (this.s != null) {
            tf2Var.getClass();
            vf2.b();
            tf2 tf2Var2 = vf2.c().r;
            if (tf2Var2 == null) {
                throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
            }
            if (tf2Var2 == tf2Var) {
                stackTrace = Thread.currentThread().getStackTrace();
                while (i2 < stackTrace.length) {
                    StackTraceElement stackTraceElement2 = stackTrace[i2];
                    stackTraceElement2.getClassName();
                    stackTraceElement2.getMethodName();
                    stackTraceElement2.getLineNumber();
                }
                if (vf2.c == null) {
                    this.a.getPackageName();
                } else {
                    this.a.getPackageName();
                }
            }
        }
        if (this.t == tf2Var) {
            return;
        }
        if (this.v != null) {
            this.v = null;
            ff2 ff2Var = this.w;
            if (ff2Var != null) {
                ff2Var.h(3);
                this.w.d();
                this.w = null;
            }
        }
        if (f() && (if2Var = tf2Var.a.e) != null && if2Var.b) {
            ff2 ff2VarC = tf2Var.c().c(tf2Var.b);
            if (ff2VarC != null) {
                Executor executorC = yf3.c(this.a);
                qd1 qd1Var = this.F;
                synchronized (ff2VarC.a) {
                    try {
                        if (executorC == null) {
                            throw new NullPointerException("Executor shouldn't be null");
                        }
                        if (qd1Var == null) {
                            throw new NullPointerException("Listener shouldn't be null");
                        }
                        ff2VarC.b = executorC;
                        ff2VarC.c = qd1Var;
                        ArrayList arrayList = ff2VarC.e;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            oe2 oe2Var = ff2VarC.d;
                            ArrayList arrayList2 = ff2VarC.e;
                            ff2VarC.d = null;
                            ff2VarC.e = null;
                            ff2VarC.b.execute(new c50(ff2VarC, qd1Var, oe2Var, arrayList2, 1));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.v = tf2Var;
                this.w = ff2VarC;
                ff2VarC.e();
                return;
            }
            tf2Var.toString();
        }
        gf2 gf2VarD = tf2Var.c().d(tf2Var.b);
        if (gf2VarD != null) {
            gf2VarD.e();
        }
        if (this.t != null) {
            h(this, tf2Var, gf2VarD, i, null, null);
            return;
        }
        this.t = tf2Var;
        this.u = gf2VarD;
        Message messageObtainMessage = this.n.obtainMessage(262, new rw2(null, tf2Var));
        messageObtainMessage.arg1 = i;
        messageObtainMessage.sendToTarget();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    public final void l() {
        int i;
        rk1 rk1Var = new rk1();
        wf2 wf2Var = this.p;
        long j = 0;
        wf2Var.S = 0L;
        int i2 = 0;
        wf2Var.R = false;
        wf2Var.T = SystemClock.elapsedRealtime();
        ((Handler) wf2Var.U).removeCallbacks((s4) wf2Var.V);
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i3 = 0;
        boolean z = false;
        while (true) {
            int i4 = size - 1;
            if (i4 < 0) {
                long j2 = j;
                wf2 wf2Var2 = this.p;
                if (wf2Var2.R) {
                    long j3 = wf2Var2.S;
                    if (j3 > j2) {
                        ((Handler) wf2Var2.U).postDelayed((s4) wf2Var2.V, j3);
                    }
                }
                boolean z2 = wf2Var2.R;
                this.A = i3;
                jf2 jf2VarF = z ? rk1Var.f() : jf2.c;
                jf2 jf2VarF2 = rk1Var.f();
                if (f()) {
                    qe2 qe2Var = this.z;
                    if (qe2Var != null) {
                        qe2Var.a();
                        if (!qe2Var.b.equals(jf2VarF2) || this.z.b() != z2) {
                            if (jf2VarF2.d() || z2) {
                                this.z = new qe2(jf2VarF2, z2);
                            } else if (this.z != null) {
                                this.z = null;
                            }
                            qf2 qf2Var = vf2.c;
                            this.f.h(this.z);
                        }
                    } else if (jf2VarF2.d()) {
                        this.z = new qe2(jf2VarF2, z2);
                        qf2 qf2Var2 = vf2.c;
                        this.f.h(this.z);
                    } else {
                        this.z = new qe2(jf2VarF2, z2);
                        qf2 qf2Var3 = vf2.c;
                        this.f.h(this.z);
                    }
                }
                qe2 qe2Var2 = this.y;
                if (qe2Var2 != null) {
                    qe2Var2.a();
                    if (qe2Var2.b.equals(jf2VarF) && this.y.b() == z2) {
                        return;
                    }
                }
                if (!jf2VarF.d() || z2) {
                    this.y = new qe2(jf2VarF, z2);
                } else if (this.y == null) {
                    return;
                } else {
                    this.y = null;
                }
                qf2 qf2Var4 = vf2.c;
                ArrayList arrayList2 = this.j;
                int size2 = arrayList2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    hf2 hf2Var = ((sf2) arrayList2.get(i5)).a;
                    if (hf2Var != this.f) {
                        hf2Var.h(this.y);
                    }
                }
                return;
            }
            vf2 vf2Var = (vf2) ((WeakReference) arrayList.get(i4)).get();
            if (vf2Var == null) {
                arrayList.remove(i4);
            } else {
                ArrayList arrayList3 = vf2Var.b;
                int size3 = arrayList3.size();
                i3 += size3;
                int i6 = i2;
                while (i6 < size3) {
                    lf2 lf2Var = (lf2) arrayList3.get(i6);
                    jf2 jf2Var = lf2Var.c;
                    if (jf2Var == null) {
                        throw new IllegalArgumentException("selector must not be null");
                    }
                    ArrayList arrayListC = jf2Var.c();
                    if (!arrayListC.isEmpty()) {
                        int size4 = arrayListC.size();
                        int i7 = i2;
                        while (i7 < size4) {
                            Object obj = arrayListC.get(i7);
                            i7++;
                            long j4 = j;
                            String str = (String) obj;
                            if (str == null) {
                                throw new IllegalArgumentException("category must not be null");
                            }
                            if (rk1Var.a == null) {
                                rk1Var.a = new ArrayList();
                            }
                            if (!rk1Var.a.contains(str)) {
                                rk1Var.a.add(str);
                            }
                            j = j4;
                        }
                    }
                    long j5 = j;
                    boolean z3 = true;
                    int i8 = (lf2Var.d & 1) != 0 ? 1 : i2;
                    wf2 wf2Var3 = this.p;
                    long j6 = lf2Var.e;
                    if (i8 == 0) {
                        wf2Var3.getClass();
                        i = i4;
                    } else {
                        i = i4;
                        long j7 = wf2Var3.T;
                        if (j7 - j6 < 30000) {
                            wf2Var3.S = Math.max(wf2Var3.S, (j6 + 30000) - j7);
                            z3 = true;
                            wf2Var3.R = true;
                        }
                    }
                    if (i8 != 0) {
                        z = z3;
                    }
                    int i9 = lf2Var.d;
                    if ((i9 & 4) != 0 && !this.o) {
                        z = z3;
                    }
                    if ((i9 & 8) != 0) {
                        z = z3;
                    }
                    i6++;
                    j = j5;
                    i4 = i;
                    i2 = 0;
                }
            }
            j = j;
            size = i4;
            i2 = 0;
        }
    }

    public final void m() {
        MediaRouter2.RoutingController routingController;
        tf2 tf2Var = this.t;
        if (tf2Var == null) {
            l65 l65Var = this.D;
            if (l65Var != null) {
                l65Var.f();
                return;
            }
            return;
        }
        int i = tf2Var.o;
        ei eiVar = this.l;
        eiVar.S = i;
        eiVar.T = tf2Var.p;
        eiVar.U = (!tf2Var.e() || vf2.h()) ? tf2Var.n : 0;
        eiVar.V = this.t.l;
        if (f() && this.t.c() == this.f) {
            gf2 gf2Var = this.u;
            int i2 = wd2.i0;
            eiVar.W = ((gf2Var instanceof sd2) && (routingController = ((sd2) gf2Var).g) != null) ? routingController.getId() : null;
        } else {
            eiVar.W = null;
        }
        ArrayList arrayList = this.k;
        if (arrayList.size() > 0) {
            ((pf2) arrayList.get(0)).getClass();
            throw null;
        }
        l65 l65Var2 = this.D;
        if (l65Var2 != null) {
            tf2 tf2Var2 = this.t;
            tf2 tf2Var3 = this.r;
            if (tf2Var3 == null) {
                throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
            }
            if (tf2Var2 == tf2Var3 || tf2Var2 == this.s) {
                l65Var2.f();
                return;
            }
            int i3 = eiVar.U == 1 ? 2 : 0;
            int i4 = eiVar.T;
            int i5 = eiVar.S;
            String str = (String) eiVar.W;
            ah2 ah2Var = (ah2) l65Var2.S;
            if (ah2Var != null) {
                z11 z11Var = (z11) l65Var2.T;
                if (z11Var != null && i3 == 0 && i4 == 0) {
                    z11Var.c = i5;
                    h25.a(z11Var.b(), i5);
                } else {
                    z11 z11Var2 = new z11(l65Var2, i3, i4, i5, str);
                    l65Var2.T = z11Var2;
                    ((pg2) ah2Var.R).a.setPlaybackToRemote(z11Var2.b());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    public final void n(sf2 sf2Var, if2 if2Var) {
        boolean z;
        int i;
        boolean z2;
        if2 if2Var2 = sf2Var.e;
        ArrayList arrayList = sf2Var.b;
        if (if2Var2 != if2Var) {
            sf2Var.e = if2Var;
            ArrayList arrayList2 = this.h;
            nf2 nf2Var = this.n;
            if (if2Var != null) {
                List<oe2> list = if2Var.c;
                int size = list.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        oe2 oe2Var = (oe2) list.get(i2);
                        if (oe2Var != null && oe2Var.e()) {
                            i2++;
                        } else if (if2Var != this.c.X) {
                            Objects.toString(if2Var);
                            z = false;
                            i = 0;
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    boolean z3 = false;
                    for (oe2 oe2Var2 : list) {
                        if (oe2Var2 == null || !oe2Var2.e()) {
                            Objects.toString(oe2Var2);
                        } else {
                            String strD = oe2Var2.d();
                            int size2 = arrayList.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    z2 = true;
                                    i4 = -1;
                                    break;
                                } else {
                                    z2 = true;
                                    if (((tf2) arrayList.get(i4)).b.equals(strD)) {
                                        break;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (i4 < 0) {
                                tf2 tf2Var = new tf2(sf2Var, strD, b(sf2Var, strD));
                                int i5 = i3 + 1;
                                arrayList.add(i3, tf2Var);
                                arrayList2.add(tf2Var);
                                if (oe2Var2.c().size() > 0) {
                                    arrayList3.add(new rw2(tf2Var, oe2Var2));
                                } else {
                                    tf2Var.i(oe2Var2);
                                    qf2 qf2Var = vf2.c;
                                    nf2Var.b(257, tf2Var);
                                }
                                i3 = i5;
                            } else if (i4 < i3) {
                                oe2Var2.toString();
                            } else {
                                tf2 tf2Var2 = (tf2) arrayList.get(i4);
                                int i6 = i3 + 1;
                                Collections.swap(arrayList, i4, i3);
                                if (oe2Var2.c().size() > 0) {
                                    arrayList4.add(new rw2(tf2Var2, oe2Var2));
                                } else if (o(tf2Var2, oe2Var2) != 0 && tf2Var2 == this.t) {
                                    i3 = i6;
                                    z3 = z2;
                                }
                                i3 = i6;
                            }
                        }
                    }
                    int size3 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj = arrayList3.get(i7);
                        i7++;
                        rw2 rw2Var = (rw2) obj;
                        tf2 tf2Var3 = (tf2) rw2Var.a;
                        tf2Var3.i((oe2) rw2Var.b);
                        qf2 qf2Var2 = vf2.c;
                        nf2Var.b(257, tf2Var3);
                    }
                    int size4 = arrayList4.size();
                    boolean z4 = z3;
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj2 = arrayList4.get(i8);
                        i8++;
                        rw2 rw2Var2 = (rw2) obj2;
                        tf2 tf2Var4 = (tf2) rw2Var2.a;
                        if (o(tf2Var4, (oe2) rw2Var2.b) != 0 && tf2Var4 == this.t) {
                            z4 = true;
                        }
                    }
                    z = z4;
                    i = i3;
                }
            } else {
                Objects.toString(if2Var);
                z = false;
                i = 0;
            }
            for (int size5 = arrayList.size() - 1; size5 >= i; size5--) {
                tf2 tf2Var5 = (tf2) arrayList.get(size5);
                tf2Var5.i(null);
                arrayList2.remove(tf2Var5);
            }
            p(z);
            for (int size6 = arrayList.size() - 1; size6 >= i; size6--) {
                tf2 tf2Var6 = (tf2) arrayList.remove(size6);
                qf2 qf2Var3 = vf2.c;
                nf2Var.b(258, tf2Var6);
            }
            qf2 qf2Var4 = vf2.c;
            nf2Var.b(515, sf2Var);
        }
    }

    public final int o(tf2 tf2Var, oe2 oe2Var) {
        int i = tf2Var.i(oe2Var);
        if (i != 0) {
            int i2 = i & 1;
            nf2 nf2Var = this.n;
            if (i2 != 0) {
                qf2 qf2Var = vf2.c;
                nf2Var.b(259, tf2Var);
            }
            if ((i & 2) != 0) {
                qf2 qf2Var2 = vf2.c;
                nf2Var.b(260, tf2Var);
            }
            if ((i & 4) != 0) {
                qf2 qf2Var3 = vf2.c;
                nf2Var.b(261, tf2Var);
            }
        }
        return i;
    }

    public final void p(boolean z) {
        tf2 tf2Var = this.r;
        if (tf2Var != null && !tf2Var.f()) {
            Objects.toString(this.r);
            this.r = null;
        }
        tf2 tf2Var2 = this.r;
        ArrayList arrayList = this.h;
        if (tf2Var2 == null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                tf2 tf2Var3 = (tf2) obj;
                if (tf2Var3.c() == this.c && tf2Var3.b.equals("DEFAULT_ROUTE") && tf2Var3.f()) {
                    this.r = tf2Var3;
                    Objects.toString(tf2Var3);
                    break;
                }
            }
        }
        tf2 tf2Var4 = this.s;
        if (tf2Var4 != null && !tf2Var4.f()) {
            Objects.toString(this.s);
            this.s = null;
        }
        if (this.s == null && !arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList.get(i2);
                i2++;
                tf2 tf2Var5 = (tf2) obj2;
                if (tf2Var5.c() == this.c && tf2Var5.m("android.media.intent.category.LIVE_AUDIO") && !tf2Var5.m("android.media.intent.category.LIVE_VIDEO") && tf2Var5.f()) {
                    this.s = tf2Var5;
                    Objects.toString(tf2Var5);
                    break;
                }
            }
        }
        tf2 tf2Var6 = this.t;
        if (tf2Var6 == null || !tf2Var6.g) {
            Objects.toString(tf2Var6);
            k(c(), 0);
        } else if (z) {
            g();
            m();
        }
    }
}
