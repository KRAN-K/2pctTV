package defpackage;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.work.OverwritingInputMerger;
import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q65 {
    public final String a;
    public int b;
    public final String c;
    public final String d;
    public final mm0 e;
    public final mm0 f;
    public final long g;
    public long h;
    public long i;
    public li0 j;
    public final int k;
    public int l;
    public long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final int r;
    public final int s;
    public final int t;
    public final long u;
    public final int v;
    public final int w;

    static {
        xv1.e(z62.e("WorkSpec"), "tagWithPrefix(\"WorkSpec\")");
    }

    public q65(String str, int i, String str2, String str3, mm0 mm0Var, mm0 mm0Var2, long j, long j2, long j3, li0 li0Var, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6, long j8, int i7, int i8) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        sc0.o(i, "state");
        xv1.f(str2, "workerClassName");
        xv1.f(str3, "inputMergerClassName");
        xv1.f(mm0Var, "input");
        xv1.f(mm0Var2, "output");
        xv1.f(li0Var, "constraints");
        sc0.o(i3, "backoffPolicy");
        sc0.o(i4, "outOfQuotaPolicy");
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = mm0Var;
        this.f = mm0Var2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = li0Var;
        this.k = i2;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = i4;
        this.s = i5;
        this.t = i6;
        this.u = j8;
        this.v = i7;
        this.w = i8;
    }

    public final long a() {
        int i = this.b;
        int i2 = this.k;
        boolean z = i == 1 && i2 > 0;
        int i3 = this.l;
        long j = this.m;
        long j2 = this.n;
        boolean zC = c();
        long j3 = this.i;
        long j4 = this.h;
        sc0.o(i3, "backoffPolicy");
        long j5 = this.u;
        int i4 = this.s;
        if (j5 != Long.MAX_VALUE && zC) {
            if (i4 != 0) {
                long j6 = j2 + 900000;
                if (j5 < j6) {
                    return j6;
                }
            }
            return j5;
        }
        if (z) {
            long jScalb = i3 == 2 ? j * ((long) i2) : (long) Math.scalb(j, i2 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j2 + jScalb;
        }
        long j7 = this.g;
        if (zC) {
            long j8 = i4 == 0 ? j2 + j7 : j2 + j4;
            return (j3 == j4 || i4 != 0) ? j8 : (j4 - j3) + j8;
        }
        if (j2 == -1) {
            return Long.MAX_VALUE;
        }
        return j2 + j7;
    }

    public final boolean b() {
        return !xv1.a(li0.i, this.j);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q65)) {
            return false;
        }
        q65 q65Var = (q65) obj;
        return xv1.a(this.a, q65Var.a) && this.b == q65Var.b && xv1.a(this.c, q65Var.c) && xv1.a(this.d, q65Var.d) && xv1.a(this.e, q65Var.e) && xv1.a(this.f, q65Var.f) && this.g == q65Var.g && this.h == q65Var.h && this.i == q65Var.i && xv1.a(this.j, q65Var.j) && this.k == q65Var.k && this.l == q65Var.l && this.m == q65Var.m && this.n == q65Var.n && this.o == q65Var.o && this.p == q65Var.p && this.q == q65Var.q && this.r == q65Var.r && this.s == q65Var.s && this.t == q65Var.t && this.u == q65Var.u && this.v == q65Var.v && this.w == q65Var.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    public final int hashCode() {
        int iH = cd2.h(this.p, cd2.h(this.o, cd2.h(this.n, cd2.h(this.m, (t00.B(this.l) + cd2.e(this.k, (this.j.hashCode() + cd2.h(this.i, cd2.h(this.h, cd2.h(this.g, (this.f.hashCode() + ((this.e.hashCode() + sc0.c(sc0.c((t00.B(this.b) + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31), 31), 31)) * 31, 31)) * 31, 31), 31), 31), 31);
        boolean z = this.q;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Integer.hashCode(this.w) + cd2.e(this.v, cd2.h(this.u, cd2.e(this.t, cd2.e(this.s, (t00.B(this.r) + ((iH + r2) * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "{WorkSpec: " + this.a + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q65(String str, int i, String str2, String str3, mm0 mm0Var, mm0 mm0Var2, long j, long j2, long j3, li0 li0Var, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, long j8, int i6, int i7, int i8) {
        mm0 mm0Var3;
        mm0 mm0Var4;
        int i9 = (i8 & 2) != 0 ? 1 : i;
        String name = (i8 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3;
        if ((i8 & 16) != 0) {
            mm0 mm0Var5 = mm0.c;
            xv1.e(mm0Var5, "EMPTY");
            mm0Var3 = mm0Var5;
        } else {
            mm0Var3 = mm0Var;
        }
        if ((i8 & 32) != 0) {
            mm0 mm0Var6 = mm0.c;
            xv1.e(mm0Var6, "EMPTY");
            mm0Var4 = mm0Var6;
        } else {
            mm0Var4 = mm0Var2;
        }
        this(str, i9, str2, name, mm0Var3, mm0Var4, (i8 & 64) != 0 ? 0L : j, (i8 & 128) != 0 ? 0L : j2, (i8 & 256) != 0 ? 0L : j3, (i8 & 512) != 0 ? li0.i : li0Var, (i8 & 1024) != 0 ? 0 : i2, (i8 & 2048) != 0 ? 1 : i3, (i8 & 4096) != 0 ? 30000L : j4, (i8 & 8192) != 0 ? -1L : j5, (i8 & 16384) == 0 ? j6 : 0L, (32768 & i8) != 0 ? -1L : j7, (65536 & i8) != 0 ? false : z, (131072 & i8) != 0 ? 1 : i4, (262144 & i8) != 0 ? 0 : i5, 0, (1048576 & i8) != 0 ? Long.MAX_VALUE : j8, (2097152 & i8) != 0 ? 0 : i6, (i8 & AccessibilityEventCompat.TYPE_WINDOWS_CHANGED) != 0 ? -256 : i7);
    }
}
