package defpackage;

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fq0 implements uy0 {
    public final UUID b;
    public final y61 c;
    public final qa1 d;
    public final HashMap e;
    public final boolean f;
    public final int[] g;
    public final boolean h;
    public final v06 i;
    public final im0 j;
    public final hn3 k;
    public final long l;
    public final ArrayList m;
    public final Set n;
    public final Set o;
    public int p;
    public p61 q;
    public cq0 r;
    public cq0 s;
    public Looper t;
    public Handler u;
    public byte[] v;
    public c73 w;
    public volatile sh x;

    public fq0(UUID uuid, qa1 qa1Var, HashMap map, boolean z, int[] iArr, boolean z2, im0 im0Var) {
        uuid.getClass();
        r26.b("Use C.CLEARKEY_UUID instead", !wy.b.equals(uuid));
        this.b = uuid;
        this.c = ne1.V;
        this.d = qa1Var;
        this.e = map;
        this.f = z;
        this.g = iArr;
        this.h = z2;
        this.j = im0Var;
        this.i = new v06(6);
        this.k = new hn3(this, 25);
        this.m = new ArrayList();
        this.n = Collections.newSetFromMap(new IdentityHashMap());
        this.o = Collections.newSetFromMap(new IdentityHashMap());
        this.l = 300000L;
    }

    public static boolean g(cq0 cq0Var) {
        cq0Var.n();
        if (cq0Var.o != 1) {
            return false;
        }
        my0 error = cq0Var.getError();
        error.getClass();
        Throwable cause = error.getCause();
        return (cause instanceof ResourceBusyException) || v96.b(cause);
    }

    public static ArrayList j(ly0 ly0Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(ly0Var.U);
        for (int i = 0; i < ly0Var.U; i++) {
            ky0 ky0Var = ly0Var.R[i];
            if ((ky0Var.d(uuid) || (wy.c.equals(uuid) && ky0Var.d(wy.b))) && (ky0Var.V != null || z)) {
                arrayList.add(ky0Var);
            }
        }
        return arrayList;
    }

    @Override // defpackage.uy0
    public final void a() {
        p61 hl0Var;
        l(true);
        int i = this.p;
        this.p = i + 1;
        if (i != 0) {
            return;
        }
        if (this.q == null) {
            UUID uuid = this.b;
            this.c.getClass();
            try {
                try {
                    try {
                        hl0Var = new ne1(uuid);
                    } catch (Exception e) {
                        throw new ev4(e);
                    }
                } catch (UnsupportedSchemeException e2) {
                    throw new ev4(e2);
                }
            } catch (ev4 unused) {
                qi5.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                hl0Var = new hl0(4);
            }
            this.q = hl0Var;
            hl0Var.o(new qk5(this, 20));
            return;
        }
        if (this.l == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.m;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((cq0) arrayList.get(i2)).e(null);
            i2++;
        }
    }

    @Override // defpackage.uy0
    public final ny0 b(qy0 qy0Var, mc1 mc1Var) {
        l(false);
        r26.g(this.p > 0);
        r26.h(this.t);
        return f(this.t, qy0Var, mc1Var, true);
    }

    @Override // defpackage.uy0
    public final ty0 c(qy0 qy0Var, mc1 mc1Var) {
        r26.g(this.p > 0);
        r26.h(this.t);
        eq0 eq0Var = new eq0(this, qy0Var);
        Handler handler = this.u;
        handler.getClass();
        handler.post(new g(eq0Var, mc1Var, 22));
        return eq0Var;
    }

    @Override // defpackage.uy0
    public final void d(Looper looper, c73 c73Var) {
        synchronized (this) {
            try {
                Looper looper2 = this.t;
                if (looper2 == null) {
                    this.t = looper;
                    this.u = new Handler(looper);
                } else {
                    r26.g(looper2 == looper);
                    this.u.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.w = c73Var;
    }

    @Override // defpackage.uy0
    public final int e(mc1 mc1Var) {
        l(false);
        p61 p61Var = this.q;
        p61Var.getClass();
        int iR = p61Var.r();
        ly0 ly0Var = mc1Var.q;
        if (ly0Var == null) {
            int iH = nl2.h(mc1Var.m);
            int i = 0;
            while (true) {
                int[] iArr = this.g;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == iH) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.v == null) {
            UUID uuid = this.b;
            if (j(ly0Var, uuid, true).isEmpty()) {
                if (ly0Var.U == 1 && ly0Var.R[0].d(wy.b)) {
                    qi5.g("DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = ly0Var.T;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : lw4.a < 25)) {
                return 1;
            }
        }
        return iR;
    }

    public final ny0 f(Looper looper, qy0 qy0Var, mc1 mc1Var, boolean z) {
        ArrayList arrayListJ;
        if (this.x == null) {
            this.x = new sh(this, looper, 2);
        }
        ly0 ly0Var = mc1Var.q;
        int i = 0;
        cq0 cq0Var = null;
        if (ly0Var == null) {
            int iH = nl2.h(mc1Var.m);
            p61 p61Var = this.q;
            p61Var.getClass();
            if (p61Var.r() != 2 || !ke1.c) {
                int[] iArr = this.g;
                while (true) {
                    if (i >= iArr.length) {
                        i = -1;
                        break;
                    }
                    if (iArr[i] == iH) {
                        break;
                    }
                    i++;
                }
                if (i != -1 && p61Var.r() != 1) {
                    cq0 cq0Var2 = this.r;
                    if (cq0Var2 == null) {
                        qt1 qt1Var = st1.S;
                        cq0 cq0VarI = i(dj3.V, true, null, z);
                        this.m.add(cq0VarI);
                        this.r = cq0VarI;
                    } else {
                        cq0Var2.e(null);
                    }
                    return this.r;
                }
            }
            return null;
        }
        if (this.v == null) {
            arrayListJ = j(ly0Var, this.b, false);
            if (arrayListJ.isEmpty()) {
                dq0 dq0Var = new dq0("Media does not support uuid: " + this.b);
                qi5.e("DefaultDrmSessionMgr", "DRM error", dq0Var);
                if (qy0Var != null) {
                    qy0Var.d(dq0Var);
                }
                return new s41(new my0(6003, dq0Var));
            }
        } else {
            arrayListJ = null;
        }
        if (this.f) {
            ArrayList arrayList = this.m;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                cq0 cq0Var3 = (cq0) obj;
                if (lw4.a(cq0Var3.a, arrayListJ)) {
                    cq0Var = cq0Var3;
                    break;
                }
            }
        } else {
            cq0Var = this.s;
        }
        if (cq0Var != null) {
            cq0Var.e(qy0Var);
            return cq0Var;
        }
        cq0 cq0VarI2 = i(arrayListJ, false, qy0Var, z);
        if (!this.f) {
            this.s = cq0VarI2;
        }
        this.m.add(cq0VarI2);
        return cq0VarI2;
    }

    public final cq0 h(List list, boolean z, qy0 qy0Var) {
        this.q.getClass();
        boolean z2 = this.h | z;
        p61 p61Var = this.q;
        byte[] bArr = this.v;
        Looper looper = this.t;
        looper.getClass();
        c73 c73Var = this.w;
        c73Var.getClass();
        cq0 cq0Var = new cq0(this.b, p61Var, this.i, this.k, list, z2, z, bArr, this.e, this.d, looper, this.j, c73Var);
        cq0Var.e(qy0Var);
        if (this.l != -9223372036854775807L) {
            cq0Var.e(null);
        }
        return cq0Var;
    }

    public final cq0 i(List list, boolean z, qy0 qy0Var, boolean z2) {
        cq0 cq0VarH = h(list, z, qy0Var);
        boolean zG = g(cq0VarH);
        long j = this.l;
        Set set = this.o;
        if (zG && !set.isEmpty()) {
            uu4 it = wt1.m(set).iterator();
            while (it.hasNext()) {
                ((ny0) it.next()).d(null);
            }
            cq0VarH.d(qy0Var);
            if (j != -9223372036854775807L) {
                cq0VarH.d(null);
            }
            cq0VarH = h(list, z, qy0Var);
        }
        if (g(cq0VarH) && z2) {
            Set set2 = this.n;
            if (!set2.isEmpty()) {
                uu4 it2 = wt1.m(set2).iterator();
                while (it2.hasNext()) {
                    ((eq0) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    uu4 it3 = wt1.m(set).iterator();
                    while (it3.hasNext()) {
                        ((ny0) it3.next()).d(null);
                    }
                }
                cq0VarH.d(qy0Var);
                if (j != -9223372036854775807L) {
                    cq0VarH.d(null);
                }
                return h(list, z, qy0Var);
            }
        }
        return cq0VarH;
    }

    public final void k() {
        if (this.q != null && this.p == 0 && this.m.isEmpty() && this.n.isEmpty()) {
            p61 p61Var = this.q;
            p61Var.getClass();
            p61Var.release();
            this.q = null;
        }
    }

    public final void l(boolean z) {
        if (z && this.t == null) {
            qi5.h("DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            qi5.h("DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.t.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // defpackage.uy0
    public final void release() {
        l(true);
        int i = this.p - 1;
        this.p = i;
        if (i != 0) {
            return;
        }
        if (this.l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.m);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((cq0) arrayList.get(i2)).d(null);
            }
        }
        uu4 it = wt1.m(this.n).iterator();
        while (it.hasNext()) {
            ((eq0) it.next()).release();
        }
        k();
    }
}
