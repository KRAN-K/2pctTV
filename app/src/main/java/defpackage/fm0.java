package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fm0 extends qb4 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;
    public final xl0 h;
    public final tc2 i;
    public final nc2 j;

    public fm0(long j, long j2, long j3, int i, long j4, long j5, long j6, xl0 xl0Var, tc2 tc2Var, nc2 nc2Var) {
        r26.g(xl0Var.d == (nc2Var != null));
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = xl0Var;
        this.i = tc2Var;
        this.j = nc2Var;
    }

    @Override // defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.d) >= 0 && iIntValue < getPeriodCount()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        r26.d(i, getPeriodCount());
        xl0 xl0Var = this.h;
        String str = z ? xl0Var.b(i).a : null;
        Integer numValueOf = z ? Integer.valueOf(this.d + i) : null;
        long jD = xl0Var.d(i);
        long jQ = lw4.Q(xl0Var.b(i).b - xl0Var.b(0).b) - this.e;
        nb4Var.getClass();
        nb4Var.g(str, numValueOf, 0, jD, jQ, d7.g, false);
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final int getPeriodCount() {
        return this.h.m.size();
    }

    @Override // defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        r26.d(i, getPeriodCount());
        return Integer.valueOf(this.d + i);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    @Override // defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        boolean z;
        long j2;
        boolean z2;
        long j3;
        km0 km0VarD;
        r26.d(i, 1);
        xl0 xl0Var = this.h;
        boolean z3 = xl0Var.d;
        long jA = this.g;
        if (z3 && xl0Var.e != -9223372036854775807L && xl0Var.b == -9223372036854775807L) {
            long j4 = 0;
            if (j > 0) {
                jA += j;
                if (jA > this.f) {
                    z = true;
                    jA = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                }
                Object obj = pb4.q;
                if (xl0Var.d || xl0Var.e == j2 || xl0Var.b != j2) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                pb4Var.b(obj, this.i, xl0Var, this.a, this.b, this.c, true, z2, this.j, jA, this.f, 0, getPeriodCount() - 1, this.e);
                return pb4Var;
            }
            long j5 = this.e + jA;
            long jD = xl0Var.d(0);
            int i2 = 0;
            while (i2 < xl0Var.m.size() - 1 && j5 >= jD) {
                j5 -= jD;
                i2++;
                jD = xl0Var.d(i2);
            }
            ay2 ay2VarB = xl0Var.b(i2);
            List list = ay2VarB.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    j3 = j4;
                    i3 = -1;
                    break;
                }
                j3 = j4;
                if (((g8) list.get(i3)).b == 2) {
                    break;
                }
                i3++;
                j4 = j3;
            }
            if (i3 != -1 && (km0VarD = ((bk3) ((g8) ay2VarB.c.get(i3)).c.get(0)).d()) != null && km0VarD.y(jD) != j3) {
                jA = (km0VarD.a(km0VarD.p(j5, jD)) + jA) - j5;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        Object obj2 = pb4.q;
        if (xl0Var.d) {
            z2 = false;
        } else {
            z2 = false;
        }
        pb4Var.b(obj2, this.i, xl0Var, this.a, this.b, this.c, true, z2, this.j, jA, this.f, 0, getPeriodCount() - 1, this.e);
        return pb4Var;
    }

    @Override // defpackage.qb4
    public final int getWindowCount() {
        return 1;
    }
}
