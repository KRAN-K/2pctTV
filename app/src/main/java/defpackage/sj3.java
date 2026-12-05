package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sj3 implements g50 {
    public static final a72 k = new a72("RemoteMediaClient", null);
    public final Object a;
    public final ui3 b;
    public final xe5 c;
    public final j45 d;
    public final gc2 e;
    public tb6 f;
    public i94 g;
    public final CopyOnWriteArrayList h = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList i = new CopyOnWriteArrayList();
    public final ConcurrentHashMap j;

    static {
        String str = xe5.v;
    }

    public sj3(xe5 xe5Var) {
        new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.a = new Object();
        this.b = new ui3(Looper.getMainLooper(), 4);
        j45 j45Var = new j45(this);
        this.d = j45Var;
        this.c = xe5Var;
        xe5Var.h = new f34(this, 14);
        xe5Var.c = j45Var;
        gc2 gc2Var = new gc2();
        gc2Var.m = Collections.synchronizedSet(new HashSet());
        gc2Var.b = new a72("MediaQueue", null);
        gc2Var.c = this;
        Math.max(20, 1);
        gc2Var.d = new ArrayList();
        gc2Var.e = new SparseIntArray();
        gc2Var.g = new ArrayList();
        gc2Var.h = new ArrayDeque(20);
        gc2Var.i = new ui3(Looper.getMainLooper(), 4);
        gc2Var.j = new u96(gc2Var);
        r(new ob6(gc2Var, 1));
        gc2Var.f = new pb6(gc2Var);
        gc2Var.a = gc2Var.f();
        gc2Var.e();
        this.e = gc2Var;
    }

    public static ch5 v() {
        ch5 ch5Var = new ch5();
        ch5Var.l(new ah5(new Status(17, null, null, null), 0));
        return ch5Var;
    }

    public static final void z(lh5 lh5Var) {
        try {
            lh5Var.r();
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Throwable unused) {
            lh5Var.l(new ah5(new Status(2100, null, null, null), 1));
        }
    }

    public final long a() {
        long jN;
        synchronized (this.a) {
            k26.c();
            jN = this.c.n();
        }
        return jN;
    }

    public final int b() {
        int i;
        synchronized (this.a) {
            try {
                k26.c();
                pj2 pj2VarE = e();
                i = pj2VarE != null ? pj2VarE.W : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final pd2 c() {
        k26.c();
        pj2 pj2VarE = e();
        if (pj2VarE == null) {
            return null;
        }
        Integer num = (Integer) pj2VarE.o0.get(pj2VarE.c0);
        if (num == null) {
            return null;
        }
        return (pd2) pj2VarE.h0.get(num.intValue());
    }

    public final MediaInfo d() {
        MediaInfo mediaInfo;
        synchronized (this.a) {
            k26.c();
            pj2 pj2Var = this.c.f;
            mediaInfo = pj2Var == null ? null : pj2Var.R;
        }
        return mediaInfo;
    }

    public final pj2 e() {
        pj2 pj2Var;
        synchronized (this.a) {
            k26.c();
            pj2Var = this.c.f;
        }
        return pj2Var;
    }

    public final int f() {
        int i;
        synchronized (this.a) {
            try {
                k26.c();
                pj2 pj2VarE = e();
                i = pj2VarE != null ? pj2VarE.V : 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final long g() {
        long j;
        synchronized (this.a) {
            k26.c();
            pj2 pj2Var = this.c.f;
            MediaInfo mediaInfo = pj2Var == null ? null : pj2Var.R;
            j = mediaInfo != null ? mediaInfo.V : 0L;
        }
        return j;
    }

    public final boolean h() {
        k26.c();
        if (i()) {
            return true;
        }
        k26.c();
        pj2 pj2VarE = e();
        return (pj2VarE != null && pj2VarE.V == 5) || m() || l() || k();
    }

    public final boolean i() {
        k26.c();
        pj2 pj2VarE = e();
        return pj2VarE != null && pj2VarE.V == 4;
    }

    public final boolean j() {
        k26.c();
        MediaInfo mediaInfoD = d();
        return mediaInfoD != null && mediaInfoD.S == 2;
    }

    public final boolean k() {
        k26.c();
        pj2 pj2VarE = e();
        return (pj2VarE == null || pj2VarE.c0 == 0) ? false : true;
    }

    public final boolean l() {
        k26.c();
        pj2 pj2VarE = e();
        if (pj2VarE == null) {
            return false;
        }
        if (pj2VarE.V != 3) {
            return j() && b() == 2;
        }
        return true;
    }

    public final boolean m() {
        k26.c();
        pj2 pj2VarE = e();
        return pj2VarE != null && pj2VarE.V == 2;
    }

    public final boolean n() {
        k26.c();
        pj2 pj2VarE = e();
        return pj2VarE != null && pj2VarE.i0;
    }

    public final void o(String str) {
        int iD;
        pj2 pj2Var;
        xe5 xe5Var = this.c;
        jf5 jf5Var = xe5Var.o;
        jf5 jf5Var2 = xe5Var.n;
        jf5 jf5Var3 = xe5Var.j;
        List list = xe5Var.d;
        a72 a72Var = xe5Var.a;
        a72Var.a("message received: %s", str);
        try {
            tw1 tw1Var = new tw1(str);
            String strK = tw1Var.k("type");
            long jU = tw1Var.u(-1L, "requestId");
            switch (strK) {
                case "LOAD_CANCELLED":
                    jf5Var3.b(jU, 2101, xe5.f(tw1Var));
                    return;
                case "QUEUE_ITEMS":
                    xe5Var.t.b(jU, 0, null);
                    xe5Var.h(tw1Var, "QUEUE_ITEMS");
                    if (xe5Var.h != null) {
                        rw1 rw1VarH = tw1Var.h("items");
                        ArrayList arrayList = rw1VarH.R;
                        pd2[] pd2VarArr = new pd2[arrayList.size()];
                        for (int i = 0; i < arrayList.size(); i++) {
                            pd2VarArr[i] = new qd1(rw1VarH.f(i)).T();
                        }
                        Iterator it = ((sj3) xe5Var.h.S).i.iterator();
                        while (it.hasNext()) {
                            ((rj3) it.next()).j(pd2VarArr);
                        }
                        return;
                    }
                    return;
                case "INVALID_REQUEST":
                    a72Var.d("received unexpected error: Invalid Request.", new Object[0]);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((jf5) it2.next()).b(jU, 2001, xe5.f(tw1Var));
                    }
                    return;
                case "LOAD_FAILED":
                    jf5Var3.b(jU, 2100, xe5.f(tw1Var));
                    return;
                case "ERROR":
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((jf5) it3.next()).b(jU, 2100, xe5.f(tw1Var));
                    }
                    if (xe5Var.h == null) {
                        return;
                    }
                    MediaError mediaErrorD = MediaError.d(tw1Var);
                    Iterator it4 = ((sj3) xe5Var.h.S).i.iterator();
                    while (it4.hasNext()) {
                        ((rj3) it4.next()).b(mediaErrorD);
                    }
                    return;
                case "QUEUE_CHANGE":
                    xe5Var.u.b(jU, 0, null);
                    xe5Var.h(tw1Var, "QUEUE_CHANGE");
                    if (xe5Var.h != null) {
                        String strK2 = tw1Var.k("changeType");
                        int[] iArrM = xe5.m(tw1Var.h("itemIds"));
                        int iR = tw1Var.r(0, "insertBefore");
                        switch (strK2) {
                            case "INSERT":
                                Iterator it5 = ((sj3) xe5Var.h.S).i.iterator();
                                while (it5.hasNext()) {
                                    ((rj3) it5.next()).i(iArrM, iR);
                                }
                                return;
                            case "REMOVE":
                                Iterator it6 = ((sj3) xe5Var.h.S).i.iterator();
                                while (it6.hasNext()) {
                                    ((rj3) it6.next()).k(iArrM);
                                }
                                return;
                            case "UPDATE":
                                int[] iArrM2 = xe5.m(tw1Var.h("itemIds"));
                                rw1 rw1VarS = tw1Var.s("reorderItemIds");
                                if (rw1VarS == null) {
                                    Iterator it7 = ((sj3) xe5Var.h.S).i.iterator();
                                    while (it7.hasNext()) {
                                        ((rj3) it7.next()).h(iArrM2);
                                    }
                                    return;
                                } else {
                                    ArrayList arrayListC = z50.c(iArrM2);
                                    int iR2 = tw1Var.r(0, "insertBefore");
                                    ArrayList arrayListC2 = z50.c(xe5.m(rw1VarS));
                                    Iterator it8 = ((sj3) xe5Var.h.S).i.iterator();
                                    while (it8.hasNext()) {
                                        ((rj3) it8.next()).l(arrayListC, arrayListC2, iR2);
                                    }
                                    return;
                                }
                            case "ITEMS_CHANGE":
                                Iterator it9 = ((sj3) xe5Var.h.S).i.iterator();
                                while (it9.hasNext()) {
                                    ((rj3) it9.next()).m(iArrM);
                                }
                                return;
                            default:
                                return;
                        }
                    }
                    return;
                case "INVALID_PLAYER_STATE":
                    a72Var.d("received unexpected error: Invalid Player State.", new Object[0]);
                    Iterator it10 = list.iterator();
                    while (it10.hasNext()) {
                        ((jf5) it10.next()).b(jU, 2100, xe5.f(tw1Var));
                    }
                    return;
                case "MEDIA_STATUS":
                    rw1 rw1VarH2 = tw1Var.h("status");
                    if (rw1VarH2.R.size() > 0) {
                        tw1 tw1VarF = rw1VarH2.f(0);
                        boolean zC = jf5Var3.c(jU);
                        int i2 = 1;
                        if ((!jf5Var2.d() || jf5Var2.c(jU)) && (!jf5Var.d() || jf5Var.c(jU))) {
                            i2 = 0;
                        }
                        if (zC || (pj2Var = xe5Var.f) == null) {
                            pj2 pj2Var2 = new pj2(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                            pj2Var2.d(tw1VarF, 0);
                            xe5Var.f = pj2Var2;
                            xe5Var.e = SystemClock.elapsedRealtime();
                            iD = 127;
                        } else {
                            iD = pj2Var.d(tw1VarF, i2);
                        }
                        if ((iD & 1) != 0) {
                            xe5Var.e = SystemClock.elapsedRealtime();
                            xe5Var.i = -1;
                            xe5Var.l();
                        }
                        if ((iD & 2) != 0) {
                            xe5Var.e = SystemClock.elapsedRealtime();
                            xe5Var.l();
                        }
                        if ((iD & 128) != 0) {
                            xe5Var.e = SystemClock.elapsedRealtime();
                        }
                        if ((iD & 4) != 0) {
                            xe5Var.i();
                        }
                        if ((iD & 8) != 0) {
                            xe5Var.k();
                        }
                        if ((iD & 16) != 0) {
                            xe5Var.j();
                        }
                        if ((iD & 32) != 0) {
                            xe5Var.e = SystemClock.elapsedRealtime();
                            f34 f34Var = xe5Var.h;
                            if (f34Var != null) {
                                sj3 sj3Var = (sj3) f34Var.S;
                                Iterator it11 = sj3Var.h.iterator();
                                if (it11.hasNext()) {
                                    throw cd2.k(it11);
                                }
                                Iterator it12 = sj3Var.i.iterator();
                                while (it12.hasNext()) {
                                    ((rj3) it12.next()).a();
                                }
                            }
                        }
                        if ((iD & 64) != 0) {
                            xe5Var.e = SystemClock.elapsedRealtime();
                            xe5Var.l();
                        }
                    } else {
                        xe5Var.f = null;
                        xe5Var.l();
                        xe5Var.i();
                        xe5Var.k();
                        xe5Var.j();
                    }
                    Iterator it13 = list.iterator();
                    while (it13.hasNext()) {
                        ((jf5) it13.next()).b(jU, 0, null);
                    }
                    return;
                case "QUEUE_ITEM_IDS":
                    xe5Var.s.b(jU, 0, null);
                    xe5Var.h(tw1Var, "QUEUE_ITEM_IDS");
                    if (xe5Var.h != null) {
                        int[] iArrM3 = xe5.m(tw1Var.h("itemIds"));
                        Iterator it14 = ((sj3) xe5Var.h.S).i.iterator();
                        while (it14.hasNext()) {
                            ((rj3) it14.next()).h(iArrM3);
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        } catch (sw1 e) {
            a72Var.d("Message is malformed (%s); ignoring: %s", e.getMessage(), str);
        }
    }

    public final void p() {
        k26.c();
        if (y()) {
            z(new wa5(this, 4));
        } else {
            v();
        }
    }

    public final void q() {
        k26.c();
        if (y()) {
            z(new wa5(this, 5));
        } else {
            v();
        }
    }

    public final void r(rj3 rj3Var) {
        k26.c();
        if (rj3Var != null) {
            this.i.add(rj3Var);
        }
    }

    public final BasePendingResult s(cg2 cg2Var) {
        k26.c();
        if (!y()) {
            return v();
        }
        ec5 ec5Var = new ec5(this, cg2Var, 3);
        z(ec5Var);
        return ec5Var;
    }

    public final void t() {
        k26.c();
        int iF = f();
        if (iF == 4 || iF == 2) {
            p();
        } else {
            q();
        }
    }

    public final int u() {
        pd2 pd2VarC;
        if (d() != null && h()) {
            if (i()) {
                return 6;
            }
            if (m()) {
                return 3;
            }
            if (l()) {
                return 2;
            }
            if (k() && (pd2VarC = c()) != null && pd2VarC.R != null) {
                return 6;
            }
        }
        return 0;
    }

    public final void w() {
        tb6 tb6Var = this.f;
        if (tb6Var == null) {
            return;
        }
        k26.c();
        String str = this.c.b;
        mi5 mi5Var = (mi5) tb6Var;
        z50.b(str);
        synchronized (mi5Var.s) {
            mi5Var.s.put(str, this);
        }
        cv cvVarA = h94.a();
        cvVarA.d = new og5(mi5Var, str, this);
        cvVarA.b = 8413;
        mi5Var.doWrite(cvVarA.a());
        k26.c();
        if (y()) {
            z(new wa5(this, 0));
        } else {
            v();
        }
    }

    public final void x(mi5 mi5Var) {
        g50 g50Var;
        tb6 tb6Var = this.f;
        if (tb6Var == mi5Var) {
            return;
        }
        if (tb6Var != null) {
            xe5 xe5Var = this.c;
            synchronized (xe5Var.d) {
                try {
                    Iterator it = xe5Var.d.iterator();
                    while (it.hasNext()) {
                        ((jf5) it.next()).f(2002);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            xe5Var.g();
            this.e.d();
            k26.c();
            String str = this.c.b;
            mi5 mi5Var2 = (mi5) tb6Var;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Channel namespace cannot be null or empty");
            }
            synchronized (mi5Var2.s) {
                g50Var = (g50) mi5Var2.s.remove(str);
            }
            cv cvVarA = h94.a();
            cvVarA.d = new og5(mi5Var2, g50Var, str);
            cvVarA.b = 8414;
            mi5Var2.doWrite(cvVarA.a());
            this.d.S = null;
            this.b.removeCallbacksAndMessages(null);
        }
        this.f = mi5Var;
        if (mi5Var != null) {
            this.d.S = mi5Var;
        }
    }

    public final boolean y() {
        return this.f != null;
    }
}
