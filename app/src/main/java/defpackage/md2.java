package defpackage;

import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class md2 {
    public final ap0 c;
    public final o74 d;
    public final l7 e;
    public long f;
    public int g;
    public boolean h;
    public kd2 i;
    public kd2 j;
    public kd2 k;
    public int l;
    public Object m;
    public long n;
    public final nb4 a = new nb4();
    public final pb4 b = new pb4();
    public ArrayList o = new ArrayList();

    public md2(ap0 ap0Var, o74 o74Var, l7 l7Var) {
        this.c = ap0Var;
        this.d = o74Var;
        this.e = l7Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a A[LOOP:0: B:3:0x0017->B:28:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[EDGE_INSN: B:40:0x0075->B:29:0x0075 BREAK  A[LOOP:0: B:3:0x0017->B:28:0x006a], SYNTHETIC] */
    public static aj2 m(qb4 qb4Var, Object obj, long j, long j2, pb4 pb4Var, nb4 nb4Var) {
        qb4Var.getPeriodByUid(obj, nb4Var);
        qb4Var.getWindow(nb4Var.c, pb4Var);
        int indexOfPeriod = qb4Var.getIndexOfPeriod(obj);
        Object obj2 = obj;
        while (true) {
            int i = nb4Var.g.b;
            if (i == 0) {
                break;
            }
            if ((i == 1 && nb4Var.e(0)) || !nb4Var.f(nb4Var.g.e)) {
                break;
            }
            long j3 = 0;
            if (nb4Var.g.d(0L, nb4Var.d) != -1) {
                break;
            }
            if (nb4Var.d == 0) {
                if (indexOfPeriod <= pb4Var.o) {
                    break;
                    break;
                }
                qb4Var.getPeriod(indexOfPeriod, nb4Var, true);
                obj2 = nb4Var.b;
                obj2.getClass();
                indexOfPeriod++;
            } else {
                int i2 = i - (nb4Var.e(i + (-1)) ? 2 : 1);
                for (int i3 = 0; i3 <= i2; i3++) {
                    j3 += nb4Var.g.b(i3).h;
                }
                if (nb4Var.d > j3) {
                    break;
                }
                if (indexOfPeriod <= pb4Var.o) {
                    break;
                }
                qb4Var.getPeriod(indexOfPeriod, nb4Var, true);
                obj2 = nb4Var.b;
                obj2.getClass();
                indexOfPeriod++;
            }
        }
        qb4Var.getPeriodByUid(obj2, nb4Var);
        int iD = nb4Var.g.d(j, nb4Var.d);
        return iD == -1 ? new aj2(obj2, j2, nb4Var.g.c(j, nb4Var.d)) : new aj2(obj2, iD, nb4Var.d(iD), j2, -1);
    }

    public final kd2 a() {
        kd2 kd2Var = this.i;
        if (kd2Var == null) {
            return null;
        }
        if (kd2Var == this.j) {
            this.j = kd2Var.l;
        }
        kd2Var.g();
        int i = this.l - 1;
        this.l = i;
        if (i == 0) {
            this.k = null;
            kd2 kd2Var2 = this.i;
            this.m = kd2Var2.b;
            this.n = kd2Var2.f.a.d;
        }
        this.i = this.i.l;
        k();
        return this.i;
    }

    public final void b() {
        if (this.l == 0) {
            return;
        }
        kd2 kd2Var = this.i;
        r26.h(kd2Var);
        this.m = kd2Var.b;
        this.n = kd2Var.f.a.d;
        while (kd2Var != null) {
            kd2Var.g();
            kd2Var = kd2Var.l;
        }
        this.i = null;
        this.k = null;
        this.j = null;
        this.l = 0;
        k();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00de  */
    public final ld2 c(qb4 qb4Var, kd2 kd2Var, long j) {
        Object obj;
        long j2;
        long j3;
        long j4;
        ld2 ld2Var = kd2Var.f;
        aj2 aj2Var = ld2Var.a;
        aj2 aj2Var2 = ld2Var.a;
        long j5 = ld2Var.c;
        int nextPeriodIndex = qb4Var.getNextPeriodIndex(qb4Var.getIndexOfPeriod(aj2Var.a), this.a, this.b, this.g, this.h);
        if (nextPeriodIndex == -1) {
            return null;
        }
        nb4 nb4Var = this.a;
        boolean z = true;
        int i = qb4Var.getPeriod(nextPeriodIndex, nb4Var, true).c;
        Object obj2 = nb4Var.b;
        obj2.getClass();
        long j6 = aj2Var2.d;
        long j7 = 0;
        if (qb4Var.getWindow(i, this.b).n == nextPeriodIndex) {
            Pair<Object, Long> periodPositionUs = qb4Var.getPeriodPositionUs(this.b, this.a, i, -9223372036854775807L, Math.max(0L, j));
            if (periodPositionUs == null) {
                return null;
            }
            Object obj3 = periodPositionUs.first;
            long jLongValue = ((Long) periodPositionUs.second).longValue();
            kd2 kd2Var2 = kd2Var.l;
            if (kd2Var2 == null || !kd2Var2.b.equals(obj3)) {
                long jO = o(obj3);
                if (jO == -1) {
                    jO = this.f;
                    this.f = 1 + jO;
                }
                j6 = jO;
            } else {
                j6 = kd2Var2.f.a.d;
            }
            obj = obj3;
            j2 = jLongValue;
            j7 = -9223372036854775807L;
        } else {
            obj = obj2;
            j2 = 0;
        }
        aj2 aj2VarM = m(qb4Var, obj, j2, j6, this.b, this.a);
        if (j7 == -9223372036854775807L || j5 == -9223372036854775807L) {
            j3 = j2;
            j4 = j7;
        } else {
            int i2 = qb4Var.getPeriodByUid(aj2Var2.a, nb4Var).g.b;
            int i3 = nb4Var.g.e;
            if (i2 <= 0 || !nb4Var.f(i3) || (i2 <= 1 && nb4Var.b(i3) == Long.MIN_VALUE)) {
                z = false;
            }
            if (aj2VarM.b() && z) {
                j3 = j2;
                j4 = j5;
            } else {
                if (z) {
                    j3 = j5;
                } else {
                    j3 = j2;
                }
                j4 = j7;
            }
        }
        return e(qb4Var, aj2VarM, j4, j3);
    }

    public final ld2 d(qb4 qb4Var, kd2 kd2Var, long j) {
        qb4 qb4Var2;
        ld2 ld2Var = kd2Var.f;
        long j2 = (kd2Var.o + ld2Var.e) - j;
        if (ld2Var.g) {
            return c(qb4Var, kd2Var, j2);
        }
        aj2 aj2Var = ld2Var.a;
        Object obj = aj2Var.a;
        int i = aj2Var.e;
        nb4 nb4Var = this.a;
        qb4Var.getPeriodByUid(obj, nb4Var);
        if (!aj2Var.b()) {
            if (i != -1 && nb4Var.e(i)) {
                return c(qb4Var, kd2Var, j2);
            }
            int iD = nb4Var.d(i);
            boolean z = nb4Var.f(i) && nb4Var.c(i, iD) == 3;
            if (iD != nb4Var.g.b(i).b && !z) {
                return f(qb4Var, aj2Var.a, aj2Var.e, iD, ld2Var.e, aj2Var.d);
            }
            qb4Var.getPeriodByUid(obj, nb4Var);
            long jB = nb4Var.b(i);
            return g(qb4Var, aj2Var.a, jB == Long.MIN_VALUE ? nb4Var.d : nb4Var.g.b(i).h + jB, ld2Var.e, aj2Var.d);
        }
        int i2 = aj2Var.b;
        int i3 = nb4Var.g.b(i2).b;
        if (i3 == -1) {
            return null;
        }
        int iB = nb4Var.g.b(i2).b(aj2Var.c);
        if (iB < i3) {
            return f(qb4Var, aj2Var.a, i2, iB, ld2Var.c, aj2Var.d);
        }
        long jLongValue = ld2Var.c;
        if (jLongValue == -9223372036854775807L) {
            Pair<Object, Long> periodPositionUs = qb4Var.getPeriodPositionUs(this.b, nb4Var, nb4Var.c, -9223372036854775807L, Math.max(0L, j2));
            qb4Var2 = qb4Var;
            if (periodPositionUs == null) {
                return null;
            }
            jLongValue = ((Long) periodPositionUs.second).longValue();
        } else {
            qb4Var2 = qb4Var;
        }
        int i4 = aj2Var.b;
        qb4Var2.getPeriodByUid(obj, nb4Var);
        long jB2 = nb4Var.b(i4);
        return g(qb4Var, aj2Var.a, Math.max(jB2 == Long.MIN_VALUE ? nb4Var.d : nb4Var.g.b(i4).h + jB2, jLongValue), ld2Var.c, aj2Var.d);
    }

    public final ld2 e(qb4 qb4Var, aj2 aj2Var, long j, long j2) {
        qb4Var.getPeriodByUid(aj2Var.a, this.a);
        return aj2Var.b() ? f(qb4Var, aj2Var.a, aj2Var.b, aj2Var.c, j, aj2Var.d) : g(qb4Var, aj2Var.a, j2, j, aj2Var.d);
    }

    public final ld2 f(qb4 qb4Var, Object obj, int i, int i2, long j, long j2) {
        aj2 aj2Var = new aj2(obj, i, i2, j2, -1);
        nb4 nb4Var = this.a;
        long jA = qb4Var.getPeriodByUid(obj, nb4Var).a(i, i2);
        long jMax = i2 == nb4Var.d(i) ? nb4Var.g.c : 0L;
        boolean zF = nb4Var.f(i);
        if (jA != -9223372036854775807L && jMax >= jA) {
            jMax = Math.max(0L, jA - 1);
        }
        return new ld2(aj2Var, jMax, j, -9223372036854775807L, jA, zF, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    public final ld2 g(qb4 qb4Var, Object obj, long j, long j2, long j3) {
        boolean z;
        boolean z2;
        long j4;
        long jB;
        long j5;
        long jMax = j;
        nb4 nb4Var = this.a;
        qb4Var.getPeriodByUid(obj, nb4Var);
        int iC = nb4Var.g.c(jMax, nb4Var.d);
        boolean z3 = iC != -1 && nb4Var.e(iC);
        if (iC == -1) {
            d7 d7Var = nb4Var.g;
            if (d7Var.b <= 0 || !nb4Var.f(d7Var.e)) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else if (nb4Var.f(iC) && nb4Var.b(iC) == nb4Var.d) {
            c7 c7VarB = nb4Var.g.b(iC);
            int i = c7VarB.b;
            if (i == -1) {
                z = true;
                break;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = false;
                    break;
                }
                int i3 = c7VarB.f[i2];
                if (i3 == 0 || i3 == 1) {
                    z = true;
                    break;
                }
                i2++;
            }
            if (z) {
                z2 = false;
            } else {
                z2 = true;
                iC = -1;
            }
        } else {
            z2 = false;
        }
        aj2 aj2Var = new aj2(obj, j3, iC);
        boolean z4 = !aj2Var.b() && iC == -1;
        boolean zJ = j(qb4Var, aj2Var);
        boolean zI = i(qb4Var, aj2Var, z4);
        boolean z5 = (iC == -1 || !nb4Var.f(iC) || z3) ? false : true;
        if (iC == -1 || z3) {
            if (z2) {
                jB = nb4Var.d;
            } else {
                j4 = -9223372036854775807L;
            }
            if (j4 != -9223372036854775807L || j4 == Long.MIN_VALUE) {
                j5 = nb4Var.d;
            } else {
                j5 = j4;
            }
            if (j5 != -9223372036854775807L && jMax >= j5) {
                jMax = Math.max(0L, j5 - ((long) ((zI && z2) ? 0 : 1)));
            }
            return new ld2(aj2Var, jMax, j2, j4, j5, z5, z4, zJ, zI);
        }
        jB = nb4Var.b(iC);
        j4 = jB;
        if (j4 != -9223372036854775807L) {
            j5 = nb4Var.d;
        } else {
            j5 = nb4Var.d;
        }
        if (j5 != -9223372036854775807L) {
            jMax = Math.max(0L, j5 - ((long) ((zI && z2) ? 0 : 1)));
        }
        return new ld2(aj2Var, jMax, j2, j4, j5, z5, z4, zJ, zI);
    }

    public final ld2 h(qb4 qb4Var, ld2 ld2Var) {
        long jA;
        boolean zF;
        aj2 aj2Var = ld2Var.a;
        boolean zB = aj2Var.b();
        int i = aj2Var.e;
        boolean z = !zB && i == -1;
        int i2 = aj2Var.b;
        boolean zJ = j(qb4Var, aj2Var);
        boolean zI = i(qb4Var, aj2Var, z);
        Object obj = aj2Var.a;
        nb4 nb4Var = this.a;
        qb4Var.getPeriodByUid(obj, nb4Var);
        long jB = (aj2Var.b() || i == -1) ? -9223372036854775807L : nb4Var.b(i);
        if (aj2Var.b()) {
            jA = nb4Var.a(i2, aj2Var.c);
        } else {
            jA = (jB == -9223372036854775807L || jB == Long.MIN_VALUE) ? nb4Var.d : jB;
        }
        if (aj2Var.b()) {
            zF = nb4Var.f(i2);
        } else {
            zF = i != -1 && nb4Var.f(i);
        }
        return new ld2(aj2Var, ld2Var.b, ld2Var.c, jB, jA, zF, z, zJ, zI);
    }

    public final boolean i(qb4 qb4Var, aj2 aj2Var, boolean z) {
        int indexOfPeriod = qb4Var.getIndexOfPeriod(aj2Var.a);
        if (qb4Var.getWindow(qb4Var.getPeriod(indexOfPeriod, this.a).c, this.b).i) {
            return false;
        }
        return qb4Var.isLastPeriod(indexOfPeriod, this.a, this.b, this.g, this.h) && z;
    }

    public final boolean j(qb4 qb4Var, aj2 aj2Var) {
        boolean z = !aj2Var.b() && aj2Var.e == -1;
        Object obj = aj2Var.a;
        if (z) {
            if (qb4Var.getWindow(qb4Var.getPeriodByUid(obj, this.a).c, this.b).o == qb4Var.getIndexOfPeriod(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        pt1 pt1VarL = st1.l();
        for (kd2 kd2Var = this.i; kd2Var != null; kd2Var = kd2Var.l) {
            pt1VarL.a(kd2Var.f.a);
        }
        kd2 kd2Var2 = this.j;
        this.d.c(new q7(this, pt1VarL, kd2Var2 == null ? null : kd2Var2.f.a, 17));
    }

    public final boolean l(kd2 kd2Var) {
        r26.h(kd2Var);
        boolean z = false;
        if (kd2Var.equals(this.k)) {
            return false;
        }
        this.k = kd2Var;
        while (true) {
            kd2Var = kd2Var.l;
            if (kd2Var == null) {
                break;
            }
            if (kd2Var == this.j) {
                this.j = this.i;
                z = true;
            }
            kd2Var.g();
            this.l--;
        }
        kd2 kd2Var2 = this.k;
        kd2Var2.getClass();
        if (kd2Var2.l != null) {
            kd2Var2.b();
            kd2Var2.l = null;
            kd2Var2.c();
        }
        k();
        return z;
    }

    public final aj2 n(qb4 qb4Var, Object obj, long j) {
        long jO;
        int indexOfPeriod;
        Object obj2 = obj;
        nb4 nb4Var = this.a;
        int i = qb4Var.getPeriodByUid(obj2, nb4Var).c;
        Object obj3 = this.m;
        if (obj3 == null || (indexOfPeriod = qb4Var.getIndexOfPeriod(obj3)) == -1 || qb4Var.getPeriod(indexOfPeriod, nb4Var).c != i) {
            kd2 kd2Var = this.i;
            while (true) {
                if (kd2Var == null) {
                    kd2 kd2Var2 = this.i;
                    while (true) {
                        if (kd2Var2 == null) {
                            jO = o(obj2);
                            if (jO != -1) {
                                break;
                            }
                            jO = this.f;
                            this.f = 1 + jO;
                            if (this.i != null) {
                                break;
                            }
                            this.m = obj2;
                            this.n = jO;
                            break;
                        }
                        int indexOfPeriod2 = qb4Var.getIndexOfPeriod(kd2Var2.b);
                        if (indexOfPeriod2 != -1 && qb4Var.getPeriod(indexOfPeriod2, nb4Var).c == i) {
                            jO = kd2Var2.f.a.d;
                            break;
                        }
                        kd2Var2 = kd2Var2.l;
                    }
                } else {
                    if (kd2Var.b.equals(obj2)) {
                        jO = kd2Var.f.a.d;
                        break;
                    }
                    kd2Var = kd2Var.l;
                }
            }
        } else {
            jO = this.n;
        }
        long j2 = jO;
        qb4Var.getPeriodByUid(obj2, nb4Var);
        int i2 = nb4Var.c;
        pb4 pb4Var = this.b;
        qb4Var.getWindow(i2, pb4Var);
        boolean z = false;
        for (int indexOfPeriod3 = qb4Var.getIndexOfPeriod(obj); indexOfPeriod3 >= pb4Var.n; indexOfPeriod3--) {
            qb4Var.getPeriod(indexOfPeriod3, nb4Var, true);
            d7 d7Var = nb4Var.g;
            boolean z2 = d7Var.b > 0;
            z |= z2;
            long j3 = nb4Var.d;
            if (d7Var.d(j3, j3) != -1) {
                obj2 = nb4Var.b;
                obj2.getClass();
            }
            if (z && (!z2 || nb4Var.d != 0)) {
                break;
            }
        }
        return m(qb4Var, obj2, j, j2, this.b, this.a);
    }

    public final long o(Object obj) {
        for (int i = 0; i < this.o.size(); i++) {
            kd2 kd2Var = (kd2) this.o.get(i);
            if (kd2Var.b.equals(obj)) {
                return kd2Var.f.a.d;
            }
        }
        return -1L;
    }

    public final boolean p(qb4 qb4Var) {
        qb4 qb4Var2;
        kd2 kd2Var;
        kd2 kd2Var2 = this.i;
        if (kd2Var2 == null) {
            return true;
        }
        int indexOfPeriod = qb4Var.getIndexOfPeriod(kd2Var2.b);
        while (true) {
            qb4Var2 = qb4Var;
            indexOfPeriod = qb4Var2.getNextPeriodIndex(indexOfPeriod, this.a, this.b, this.g, this.h);
            while (true) {
                kd2Var2.getClass();
                kd2Var = kd2Var2.l;
                if (kd2Var == null || kd2Var2.f.g) {
                    break;
                }
                kd2Var2 = kd2Var;
            }
            if (indexOfPeriod == -1 || kd2Var == null || qb4Var2.getIndexOfPeriod(kd2Var.b) != indexOfPeriod) {
                break;
            }
            kd2Var2 = kd2Var;
            qb4Var = qb4Var2;
        }
        boolean zL = l(kd2Var2);
        kd2Var2.f = h(qb4Var2, kd2Var2.f);
        return !zL;
    }

    public final boolean q(qb4 qb4Var, long j, long j2) {
        boolean zL;
        ld2 ld2VarH;
        kd2 kd2Var = this.i;
        kd2 kd2Var2 = null;
        while (kd2Var != null) {
            ld2 ld2Var = kd2Var.f;
            if (kd2Var2 != null) {
                ld2 ld2VarD = d(qb4Var, kd2Var2, j);
                if (ld2VarD == null) {
                    zL = l(kd2Var2);
                } else if (ld2Var.b == ld2VarD.b && ld2Var.a.equals(ld2VarD.a)) {
                    ld2VarH = ld2VarD;
                } else {
                    zL = l(kd2Var2);
                }
                return !zL;
            }
            ld2VarH = h(qb4Var, ld2Var);
            long j3 = ld2VarH.e;
            kd2Var.f = ld2VarH.a(ld2Var.c);
            long j4 = ld2Var.e;
            if (j4 == -9223372036854775807L || j4 == j3) {
                kd2Var2 = kd2Var;
                kd2Var = kd2Var.l;
            } else {
                kd2Var.i();
                boolean z = kd2Var == this.j && !kd2Var.f.f && (j2 == Long.MIN_VALUE || j2 >= ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : kd2Var.o + j3));
                if (l(kd2Var) || z) {
                    return false;
                }
            }
        }
        return true;
    }
}
