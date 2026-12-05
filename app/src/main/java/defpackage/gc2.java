package defpackage;

import android.net.Uri;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gc2 {
    public long a;
    public Object b;
    public Object c;
    public Serializable d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    public static void b(gc2 gc2Var) {
        synchronized (((Set) gc2Var.m)) {
            try {
                Iterator it = ((Set) gc2Var.m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ void c(gc2 gc2Var) {
        SparseIntArray sparseIntArray = (SparseIntArray) gc2Var.e;
        sparseIntArray.clear();
        for (int i = 0; i < ((ArrayList) gc2Var.d).size(); i++) {
            sparseIntArray.put(((Integer) ((ArrayList) gc2Var.d).get(i)).intValue(), i);
        }
    }

    public tc2 a() {
        oc2 oc2Var;
        kc2 kc2Var = (kc2) this.g;
        r26.g(((Uri) kc2Var.e) == null || ((UUID) kc2Var.d) != null);
        Uri uri = (Uri) this.e;
        if (uri != null) {
            String str = (String) this.c;
            kc2 kc2Var2 = (kc2) this.g;
            oc2Var = new oc2(uri, str, ((UUID) kc2Var2.d) != null ? new lc2(kc2Var2) : null, (fc2) this.j, (List) this.h, (String) this.d, (st1) this.i, this.a);
        } else {
            oc2Var = null;
        }
        String str2 = (String) this.b;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        hc2 hc2Var = (hc2) this.f;
        hc2Var.getClass();
        jc2 jc2Var = new jc2(hc2Var);
        mc2 mc2Var = (mc2) this.l;
        mc2Var.getClass();
        nc2 nc2Var = new nc2(mc2Var);
        bd2 bd2Var = (bd2) this.k;
        if (bd2Var == null) {
            bd2Var = bd2.J;
        }
        return new tc2(str3, jc2Var, oc2Var, nc2Var, bd2Var, (pc2) this.m);
    }

    public void d() {
        i();
        ((ArrayList) this.d).clear();
        ((SparseIntArray) this.e).clear();
        ((pb6) this.f).evictAll();
        ((ArrayList) this.g).clear();
        ((ui3) this.i).removeCallbacks((u96) this.j);
        ((ArrayDeque) this.h).clear();
        BasePendingResult basePendingResult = (BasePendingResult) this.l;
        if (basePendingResult != null) {
            basePendingResult.h();
            this.l = null;
        }
        BasePendingResult basePendingResult2 = (BasePendingResult) this.k;
        if (basePendingResult2 != null) {
            basePendingResult2.h();
            this.k = null;
        }
        h();
        g();
    }

    public void e() {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResultV;
        k26.c();
        if (this.a != 0 && (basePendingResult = (BasePendingResult) this.l) == null) {
            if (basePendingResult != null) {
                basePendingResult.h();
                this.l = null;
            }
            BasePendingResult basePendingResult2 = (BasePendingResult) this.k;
            if (basePendingResult2 != null) {
                basePendingResult2.h();
                this.k = null;
            }
            sj3 sj3Var = (sj3) this.c;
            sj3Var.getClass();
            k26.c();
            if (sj3Var.y()) {
                wa5 wa5Var = new wa5(sj3Var);
                sj3.z(wa5Var);
                basePendingResultV = wa5Var;
            } else {
                basePendingResultV = sj3.v();
            }
            this.l = basePendingResultV;
            basePendingResultV.m(new v56(this, 0));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    public long f() {
        pj2 pj2VarE = ((sj3) this.c).e();
        if (pj2VarE == null) {
            return 0L;
        }
        MediaInfo mediaInfo = pj2VarE.R;
        int i = mediaInfo == null ? -1 : mediaInfo.S;
        int i2 = pj2VarE.V;
        int i3 = pj2VarE.W;
        int i4 = pj2VarE.c0;
        if (i2 == 1) {
            if (i3 == 1) {
                if (i4 == 0) {
                    return 0L;
                }
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return 0L;
                }
                if (i4 == 0) {
                    return 0L;
                }
            } else if (i != 2) {
                return 0L;
            }
        }
        return pj2VarE.S;
    }

    public void g() {
        synchronized (((Set) this.m)) {
            try {
                Iterator it = ((Set) this.m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h() {
        synchronized (((Set) this.m)) {
            try {
                Iterator it = ((Set) this.m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i() {
        synchronized (((Set) this.m)) {
            try {
                Iterator it = ((Set) this.m).iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
