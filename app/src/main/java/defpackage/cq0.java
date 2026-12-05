package defpackage;

import android.media.DeniedByServerException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cq0 implements ny0 {
    public final List a;
    public final p61 b;
    public final v06 c;
    public final hn3 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final gk0 h;
    public final q52 i;
    public final c73 j;
    public final qa1 k;
    public final UUID l;
    public final Looper m;
    public final sh n;
    public int o;
    public int p;
    public HandlerThread q;
    public aq0 r;
    public dl0 s;
    public my0 t;
    public byte[] u;
    public byte[] v;
    public n61 w;
    public o61 x;

    public cq0(UUID uuid, p61 p61Var, v06 v06Var, hn3 hn3Var, List list, boolean z, boolean z2, byte[] bArr, HashMap map, qa1 qa1Var, Looper looper, im0 im0Var, c73 c73Var) {
        this.l = uuid;
        this.c = v06Var;
        this.d = hn3Var;
        this.b = p61Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.v = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = Collections.unmodifiableList(list);
        }
        this.g = map;
        this.k = qa1Var;
        this.h = new gk0();
        this.i = im0Var;
        this.j = c73Var;
        this.o = 2;
        this.m = looper;
        this.n = new sh(this, looper, 1);
    }

    @Override // defpackage.ny0
    public final UUID a() {
        n();
        return this.l;
    }

    @Override // defpackage.ny0
    public final boolean c() {
        n();
        return this.e;
    }

    @Override // defpackage.ny0
    public final void d(qy0 qy0Var) {
        n();
        int i = this.p;
        if (i <= 0) {
            qi5.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.p = i2;
        if (i2 == 0) {
            this.o = 0;
            sh shVar = this.n;
            int i3 = lw4.a;
            shVar.removeCallbacksAndMessages(null);
            aq0 aq0Var = this.r;
            synchronized (aq0Var) {
                aq0Var.removeCallbacksAndMessages(null);
                aq0Var.b = true;
            }
            this.r = null;
            this.q.quit();
            this.q = null;
            this.s = null;
            this.t = null;
            this.w = null;
            this.x = null;
            byte[] bArr = this.u;
            if (bArr != null) {
                this.b.l(bArr);
                this.u = null;
            }
        }
        if (qy0Var != null) {
            gk0 gk0Var = this.h;
            synchronized (gk0Var.R) {
                try {
                    Integer num = (Integer) gk0Var.S.get(qy0Var);
                    if (num != null) {
                        ArrayList arrayList = new ArrayList(gk0Var.U);
                        arrayList.remove(qy0Var);
                        gk0Var.U = Collections.unmodifiableList(arrayList);
                        if (num.intValue() == 1) {
                            gk0Var.S.remove(qy0Var);
                            HashSet hashSet = new HashSet(gk0Var.T);
                            hashSet.remove(qy0Var);
                            gk0Var.T = Collections.unmodifiableSet(hashSet);
                        } else {
                            gk0Var.S.put(qy0Var, Integer.valueOf(num.intValue() - 1));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.h.d(qy0Var) == 0) {
                qy0Var.e();
            }
        }
        hn3 hn3Var = this.d;
        int i4 = this.p;
        fq0 fq0Var = (fq0) hn3Var.S;
        if (i4 == 1 && fq0Var.p > 0 && fq0Var.l != -9223372036854775807L) {
            fq0Var.o.add(this);
            Handler handler = fq0Var.u;
            handler.getClass();
            handler.postAtTime(new dp0(this, 2), this, SystemClock.uptimeMillis() + fq0Var.l);
        } else if (i4 == 0) {
            fq0Var.m.remove(this);
            if (fq0Var.r == this) {
                fq0Var.r = null;
            }
            if (fq0Var.s == this) {
                fq0Var.s = null;
            }
            v06 v06Var = fq0Var.i;
            HashSet hashSet2 = (HashSet) v06Var.S;
            hashSet2.remove(this);
            if (((cq0) v06Var.T) == this) {
                v06Var.T = null;
                if (!hashSet2.isEmpty()) {
                    cq0 cq0Var = (cq0) hashSet2.iterator().next();
                    v06Var.T = cq0Var;
                    o61 o61VarD = cq0Var.b.d();
                    cq0Var.x = o61VarD;
                    aq0 aq0Var2 = cq0Var.r;
                    int i5 = lw4.a;
                    o61VarD.getClass();
                    aq0Var2.getClass();
                    aq0Var2.obtainMessage(1, new bq0(r52.f.getAndIncrement(), true, SystemClock.elapsedRealtime(), o61VarD)).sendToTarget();
                }
            }
            if (fq0Var.l != -9223372036854775807L) {
                Handler handler2 = fq0Var.u;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                fq0Var.o.remove(this);
            }
        }
        fq0Var.k();
    }

    @Override // defpackage.ny0
    public final void e(qy0 qy0Var) {
        n();
        if (this.p < 0) {
            qi5.d("DefaultDrmSession", "Session reference count less than zero: " + this.p);
            this.p = 0;
        }
        if (qy0Var != null) {
            gk0 gk0Var = this.h;
            synchronized (gk0Var.R) {
                try {
                    ArrayList arrayList = new ArrayList(gk0Var.U);
                    arrayList.add(qy0Var);
                    gk0Var.U = Collections.unmodifiableList(arrayList);
                    Integer num = (Integer) gk0Var.S.get(qy0Var);
                    if (num == null) {
                        HashSet hashSet = new HashSet(gk0Var.T);
                        hashSet.add(qy0Var);
                        gk0Var.T = Collections.unmodifiableSet(hashSet);
                    }
                    gk0Var.S.put(qy0Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = this.p + 1;
        this.p = i;
        if (i == 1) {
            r26.g(this.o == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.q = handlerThread;
            handlerThread.start();
            this.r = new aq0(this, this.q.getLooper());
            if (l()) {
                h(true);
            }
        } else if (qy0Var != null && i() && this.h.d(qy0Var) == 1) {
            qy0Var.c(this.o);
        }
        fq0 fq0Var = (fq0) this.d.S;
        if (fq0Var.l != -9223372036854775807L) {
            fq0Var.o.remove(this);
            Handler handler = fq0Var.u;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // defpackage.ny0
    public final boolean f(String str) {
        n();
        byte[] bArr = this.u;
        r26.h(bArr);
        return this.b.v(str, bArr);
    }

    @Override // defpackage.ny0
    public final dl0 g() {
        n();
        return this.s;
    }

    @Override // defpackage.ny0
    public final my0 getError() {
        n();
        if (this.o == 1) {
            return this.t;
        }
        return null;
    }

    @Override // defpackage.ny0
    public final int getState() {
        n();
        return this.o;
    }

    public final void h(boolean z) {
        long jMin;
        long j;
        Set set;
        if (this.f) {
            return;
        }
        byte[] bArr = this.u;
        int i = lw4.a;
        boolean z2 = true;
        if (this.v == null) {
            m(1, z, bArr);
            return;
        }
        if (this.o != 4) {
            try {
                this.b.j(this.u, this.v);
            } catch (Exception | NoSuchMethodError e) {
                j(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (wy.d.equals(this.l)) {
            n();
            byte[] bArr2 = this.u;
            Pair pair = null;
            Map mapC = bArr2 == null ? null : this.b.c(bArr2);
            if (mapC != null) {
                long j2 = -9223372036854775807L;
                try {
                    String str = (String) mapC.get("LicenseDurationRemaining");
                    j = str != null ? Long.parseLong(str) : -9223372036854775807L;
                } catch (NumberFormatException unused) {
                }
                Long lValueOf = Long.valueOf(j);
                try {
                    String str2 = (String) mapC.get("PlaybackDurationRemaining");
                    if (str2 != null) {
                        j2 = Long.parseLong(str2);
                    }
                } catch (NumberFormatException unused2) {
                }
                pair = new Pair(lValueOf, Long.valueOf(j2));
            }
            pair.getClass();
            jMin = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            jMin = Long.MAX_VALUE;
        }
        if (jMin <= 60) {
            qi5.c("Offline license has expired or will expire soon. Remaining seconds: " + jMin);
            m(2, z, bArr);
            return;
        }
        if (jMin <= 0) {
            j(2, new m02());
            return;
        }
        this.o = 4;
        gk0 gk0Var = this.h;
        synchronized (gk0Var.R) {
            set = gk0Var.T;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((qy0) it.next()).b();
        }
    }

    public final boolean i() {
        int i = this.o;
        return i == 3 || i == 4;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    public final void j(int i, Throwable th) {
        int iB;
        Set set;
        int i2 = lw4.a;
        if (i2 >= 21 && wy0.a(th)) {
            iB = wy0.b(th);
        } else if (i2 >= 23 && xy0.a(th)) {
            iB = 6006;
        } else if ((th instanceof NotProvisionedException) || v96.a(th)) {
            iB = 6002;
        } else if (th instanceof DeniedByServerException) {
            iB = 6007;
        } else if (th instanceof ev4) {
            iB = 6001;
        } else if (th instanceof dq0) {
            iB = 6003;
        } else if (th instanceof m02) {
            iB = 6008;
        } else if (i == 1) {
            iB = 6006;
        } else if (i == 2) {
            iB = 6004;
        } else {
            if (i != 3) {
                throw new IllegalArgumentException();
            }
            iB = 6002;
        }
        this.t = new my0(iB, th);
        qi5.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            gk0 gk0Var = this.h;
            synchronized (gk0Var.R) {
                set = gk0Var.T;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((qy0) it.next()).d((Exception) th);
            }
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!v96.b(th) && !v96.a(th)) {
                throw ((Error) th);
            }
        }
        if (this.o != 4) {
            this.o = 1;
        }
    }

    public final void k(boolean z, Throwable th) {
        if ((th instanceof NotProvisionedException) || v96.a(th)) {
            this.c.y(this);
        } else {
            j(z ? 1 : 2, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    public final boolean l() {
        Set set;
        if (i()) {
            return true;
        }
        try {
            byte[] bArrI = this.b.i();
            this.u = bArrI;
            this.b.s(bArrI, this.j);
            this.s = this.b.f(this.u);
            this.o = 3;
            gk0 gk0Var = this.h;
            synchronized (gk0Var.R) {
                set = gk0Var.T;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((qy0) it.next()).c(3);
            }
            this.u.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.y(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (v96.a(e)) {
                this.c.y(this);
                return false;
            }
            j(1, e);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (v96.a(e)) {
                this.c.y(this);
                return false;
            }
            j(1, e);
            return false;
        }
    }

    public final void m(int i, boolean z, byte[] bArr) {
        try {
            n61 n61VarQ = this.b.q(bArr, this.a, i, this.g);
            this.w = n61VarQ;
            aq0 aq0Var = this.r;
            int i2 = lw4.a;
            n61VarQ.getClass();
            aq0Var.getClass();
            aq0Var.obtainMessage(2, new bq0(r52.f.getAndIncrement(), z, SystemClock.elapsedRealtime(), n61VarQ)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            k(true, e);
        }
    }

    public final void n() {
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.m;
        if (threadCurrentThread != looper.getThread()) {
            qi5.h("DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
