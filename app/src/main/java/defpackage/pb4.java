package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pb4 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final Object q = new Object();
    public static final Object r = new Object();
    public static final tc2 s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public Object b;
    public Object d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public nc2 j;
    public boolean k;
    public long l;
    public long m;
    public int n;
    public int o;
    public long p;
    public Object a = q;
    public tc2 c = s;

    static {
        oc2 oc2Var;
        hc2 hc2Var = new hc2();
        kc2 kc2Var = new kc2();
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var = dj3.V;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        Uri uri = Uri.EMPTY;
        r26.g(((Uri) kc2Var.e) == null || ((UUID) kc2Var.d) != null);
        lc2 lc2Var = null;
        if (uri != null) {
            if (((UUID) kc2Var.d) != null) {
                lc2Var = new lc2(kc2Var);
            }
            oc2Var = new oc2(uri, null, lc2Var, null, list, null, dj3Var, -9223372036854775807L);
        } else {
            oc2Var = null;
        }
        s = new tc2("androidx.media3.common.Timeline", new jc2(hc2Var), oc2Var, new nc2(mc2Var), bd2.J, pc2Var);
        t = Integer.toString(1, 36);
        u = Integer.toString(2, 36);
        v = Integer.toString(3, 36);
        w = Integer.toString(4, 36);
        x = Integer.toString(5, 36);
        y = Integer.toString(6, 36);
        z = Integer.toString(7, 36);
        A = Integer.toString(8, 36);
        B = Integer.toString(9, 36);
        C = Integer.toString(10, 36);
        D = Integer.toString(11, 36);
        E = Integer.toString(12, 36);
        F = Integer.toString(13, 36);
    }

    public final boolean a() {
        return this.j != null;
    }

    public final void b(Object obj, tc2 tc2Var, Object obj2, long j, long j2, long j3, boolean z2, boolean z3, nc2 nc2Var, long j4, long j5, int i, int i2, long j6) {
        this.a = obj;
        this.c = tc2Var != null ? tc2Var : s;
        if (tc2Var != null) {
            oc2 oc2Var = tc2Var.b;
        }
        this.b = null;
        this.d = obj2;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = z2;
        this.i = z3;
        this.j = nc2Var;
        this.l = j4;
        this.m = j5;
        this.n = i;
        this.o = i2;
        this.p = j6;
        this.k = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pb4.class.equals(obj.getClass())) {
            pb4 pb4Var = (pb4) obj;
            if (lw4.a(this.a, pb4Var.a) && lw4.a(this.c, pb4Var.c) && lw4.a(this.d, pb4Var.d) && lw4.a(this.j, pb4Var.j) && this.e == pb4Var.e && this.f == pb4Var.f && this.g == pb4Var.g && this.h == pb4Var.h && this.i == pb4Var.i && this.k == pb4Var.k && this.l == pb4Var.l && this.m == pb4Var.m && this.n == pb4Var.n && this.o == pb4Var.o && this.p == pb4Var.p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.a.hashCode() + 217) * 31)) * 31;
        Object obj = this.d;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        nc2 nc2Var = this.j;
        int iHashCode3 = (iHashCode2 + (nc2Var != null ? nc2Var.hashCode() : 0)) * 31;
        long j = this.e;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.g;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        long j4 = this.l;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.m;
        int i5 = (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.n) * 31) + this.o) * 31;
        long j6 = this.p;
        return i5 + ((int) (j6 ^ (j6 >>> 32)));
    }
}
