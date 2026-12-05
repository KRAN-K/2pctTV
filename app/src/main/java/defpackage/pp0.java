package defpackage;

import android.content.Context;
import android.os.Handler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pp0 implements ir, pj4 {
    public static final dj3 n = st1.p(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final dj3 o = st1.p(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final dj3 p = st1.p(2000000L, 1300000L, 1000000L, 860000L, 610000L);
    public static final dj3 q = st1.p(2500000L, 1700000L, 1200000L, 970000L, 680000L);
    public static final dj3 r = st1.p(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
    public static final dj3 s = st1.p(2700000L, 2000000L, 1600000L, 1300000L, 1000000L);
    public static pp0 t;
    public final ut1 a;
    public final hn3 b = new hn3(9);
    public final yb0 c;
    public final boolean d;
    public final xw3 e;
    public int f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public int m;

    public pp0(Context context, HashMap map, int i, i74 i74Var, boolean z) {
        this.a = ut1.a(map);
        this.e = new xw3(i);
        this.c = i74Var;
        this.d = z;
        if (context == null) {
            this.m = 0;
            this.k = a(0);
            return;
        }
        pq2 pq2VarC = pq2.c(context);
        int iD = pq2VarC.d();
        this.m = iD;
        this.k = a(iD);
        op0 op0Var = new op0(this);
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = (CopyOnWriteArrayList) pq2VarC.T;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        copyOnWriteArrayList.add(new WeakReference(op0Var));
        ((Handler) pq2VarC.S).post(new mz0(pq2VarC, op0Var, 18));
    }

    public final long a(int i) {
        Integer numValueOf = Integer.valueOf(i);
        ut1 ut1Var = this.a;
        Long l = (Long) ut1Var.get(numValueOf);
        if (l == null) {
            l = (Long) ut1Var.get(0);
        }
        if (l == null) {
            l = 1000000L;
        }
        return l.longValue();
    }

    public final void b(int i, long j, long j2) {
        int i2;
        long j3;
        long j4;
        if (i == 0 && j == 0 && j2 == this.l) {
            return;
        }
        this.l = j2;
        for (hr hrVar : (CopyOnWriteArrayList) this.b.S) {
            if (hrVar.c) {
                i2 = i;
                j3 = j;
                j4 = j2;
            } else {
                i2 = i;
                j3 = j;
                j4 = j2;
                hrVar.a.post(new ak(hrVar, i2, j3, j4, 1));
            }
            i = i2;
            j = j3;
            j2 = j4;
        }
    }
}
