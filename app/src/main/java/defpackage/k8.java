package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k8 extends us {
    public final ir g;
    public final long h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final st1 o;
    public final i74 p;
    public float q;
    public int r;
    public int s;
    public long t;
    public ma2 u;

    public k8(aj4 aj4Var, int[] iArr, ir irVar, long j, long j2, long j3, st1 st1Var) {
        super(aj4Var, iArr);
        if (j3 < j) {
            qi5.g("Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j3 = j;
        }
        this.g = irVar;
        this.h = j * 1000;
        this.i = j2 * 1000;
        this.j = j3 * 1000;
        this.k = 1279;
        this.l = 719;
        this.m = 0.7f;
        this.n = 0.75f;
        this.o = st1.m(st1Var);
        this.p = yb0.a;
        this.q = 1.0f;
        this.s = 0;
        this.t = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j = 0;
        for (long j2 : jArr) {
            j += j2;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            pt1 pt1Var = (pt1) arrayList.get(i);
            if (pt1Var != null) {
                pt1Var.a(new j8(j, jArr[i]));
            }
        }
    }

    public static long x(List list) {
        if (!list.isEmpty()) {
            ma2 ma2Var = (ma2) ft4.e(list);
            long j = ma2Var.X;
            if (j != -9223372036854775807L) {
                long j2 = ma2Var.Y;
                if (j2 != -9223372036854775807L) {
                    return j2 - j;
                }
            }
        }
        return -9223372036854775807L;
    }

    @Override // defpackage.p71
    public final void b(long j, long j2, long j3, List list, na2[] na2VarArr) {
        long jX;
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.r;
        if (i >= na2VarArr.length || !na2VarArr[i].next()) {
            int length = na2VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    jX = x(list);
                    break;
                }
                na2 na2Var = na2VarArr[i2];
                if (na2Var.next()) {
                    jX = na2Var.g() - na2Var.b();
                    break;
                }
                i2++;
            }
        } else {
            na2 na2Var2 = na2VarArr[this.r];
            jX = na2Var2.g() - na2Var2.b();
        }
        int i3 = this.s;
        if (i3 == 0) {
            this.s = 1;
            this.r = w(jElapsedRealtime);
            return;
        }
        int i4 = this.r;
        int iE = list.isEmpty() ? -1 : e(((ma2) ft4.e(list)).U);
        if (iE != -1) {
            i3 = ((ma2) ft4.e(list)).V;
            i4 = iE;
        }
        int iW = w(jElapsedRealtime);
        if (iW != i4 && !a(i4, jElapsedRealtime)) {
            mc1[] mc1VarArr = this.d;
            mc1 mc1Var = mc1VarArr[i4];
            mc1 mc1Var2 = mc1VarArr[iW];
            long jMin = this.h;
            if (j3 != -9223372036854775807L) {
                jMin = Math.min((long) ((jX != -9223372036854775807L ? j3 - jX : j3) * this.n), jMin);
            }
            int i5 = mc1Var2.i;
            int i6 = mc1Var.i;
            if ((i5 > i6 && j2 < jMin) || (i5 < i6 && j2 >= this.i)) {
                iW = i4;
            }
        }
        if (iW != i4) {
            i3 = 3;
        }
        this.s = i3;
        this.r = iW;
    }

    @Override // defpackage.p71
    public final int d() {
        return this.r;
    }

    @Override // defpackage.us, defpackage.p71
    public final void i() {
        this.t = -9223372036854775807L;
        this.u = null;
    }

    @Override // defpackage.us, defpackage.p71
    public final int k(long j, List list) {
        int i;
        int i2;
        this.p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.t;
        if (j2 != -9223372036854775807L && jElapsedRealtime - j2 < 1000 && (list.isEmpty() || ((ma2) ft4.e(list)).equals(this.u))) {
            return list.size();
        }
        this.t = jElapsedRealtime;
        this.u = list.isEmpty() ? null : (ma2) ft4.e(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jB = lw4.B(((ma2) list.get(size - 1)).X - j, this.q);
        long j3 = this.j;
        if (jB >= j3) {
            x(list);
            mc1 mc1Var = this.d[w(jElapsedRealtime)];
            for (int i3 = 0; i3 < size; i3++) {
                ma2 ma2Var = (ma2) list.get(i3);
                mc1 mc1Var2 = ma2Var.U;
                if (lw4.B(ma2Var.X - j, this.q) >= j3 && mc1Var2.i < mc1Var.i && (i = mc1Var2.t) != -1 && i <= this.l && (i2 = mc1Var2.s) != -1 && i2 <= this.k && i < mc1Var.t) {
                    return i3;
                }
            }
        }
        return size;
    }

    @Override // defpackage.us, defpackage.p71
    public final void l() {
        this.u = null;
    }

    @Override // defpackage.p71
    public final int o() {
        return this.s;
    }

    @Override // defpackage.us, defpackage.p71
    public final void q(float f) {
        this.q = f;
    }

    @Override // defpackage.p71
    public final Object r() {
        return null;
    }

    public final int w(long j) {
        long j2;
        pp0 pp0Var = (pp0) this.g;
        synchronized (pp0Var) {
            j2 = pp0Var.k;
        }
        long j3 = (long) (j2 * this.m);
        this.g.getClass();
        long j4 = (long) (j3 / this.q);
        if (!this.o.isEmpty()) {
            int i = 1;
            while (i < this.o.size() - 1 && ((j8) this.o.get(i)).a < j4) {
                i++;
            }
            j8 j8Var = (j8) this.o.get(i - 1);
            j8 j8Var2 = (j8) this.o.get(i);
            long j5 = j8Var.a;
            float f = (j4 - j5) / (j8Var2.a - j5);
            long j6 = j8Var.b;
            j4 = j6 + ((long) (f * (j8Var2.b - j6)));
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            if (j == Long.MIN_VALUE || !a(i3, j)) {
                if (this.d[i3].i <= j4) {
                    return i3;
                }
                i2 = i3;
            }
        }
        return i2;
    }
}
