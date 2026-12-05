package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zv3 extends qb4 {
    public static final Object m = new Object();
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final Object j;
    public final tc2 k;
    public final nc2 l;

    static {
        hc2 hc2Var = new hc2();
        kc2 kc2Var = new kc2();
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var = dj3.V;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        Uri uri = Uri.EMPTY;
        r26.g(((Uri) kc2Var.e) == null || ((UUID) kc2Var.d) != null);
        if (uri != null) {
            new oc2(uri, null, ((UUID) kc2Var.d) != null ? new lc2(kc2Var) : null, null, list, null, dj3Var, -9223372036854775807L);
        }
        new jc2(hc2Var);
        new nc2(mc2Var);
        bd2 bd2Var = bd2.J;
    }

    public zv3(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, hl0 hl0Var, tc2 tc2Var, nc2 nc2Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = hl0Var;
        tc2Var.getClass();
        this.k = tc2Var;
        this.l = nc2Var;
    }

    @Override // defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        return m.equals(obj) ? 0 : -1;
    }

    @Override // defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        r26.d(i, 1);
        Object obj = z ? m : null;
        long j = -this.e;
        nb4Var.getClass();
        nb4Var.g(null, obj, 0, this.c, j, d7.g, false);
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final int getPeriodCount() {
        return 1;
    }

    @Override // defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        r26.d(i, 1);
        return m;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
  0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        long j2;
        r26.d(i, 1);
        long j3 = this.f;
        boolean z = this.h;
        if (!z || this.i || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.d;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        pb4Var.b(pb4.q, this.k, this.j, this.a, this.b, -9223372036854775807L, this.g, z, this.l, j2, this.d, 0, 0, this.e);
        return pb4Var;
    }

    @Override // defpackage.qb4
    public final int getWindowCount() {
        return 1;
    }
}
