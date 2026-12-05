package defpackage;

import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class r66 {
    public static d7 a(d7 d7Var, long j, long j2, long... jArr) {
        long j3;
        long jF = f(j, -1, d7Var);
        int i = d7Var.e;
        while (true) {
            j3 = Long.MIN_VALUE;
            if (i >= d7Var.b || d7Var.b(i).a == Long.MIN_VALUE || d7Var.b(i).a > jF) {
                break;
            }
            i++;
        }
        d7 d7VarK = d7Var.m(i, jF).l(i).g(i, jArr.length).h(jArr, i).k(i, j2);
        for (int i2 = 0; i2 < jArr.length && jArr[i2] == 0; i2++) {
            d7VarK = d7VarK.p(i, i2);
        }
        long j4 = (-lw4.c0(jArr)) + j2;
        int i3 = i + 1;
        while (i3 < d7VarK.b) {
            long j5 = d7VarK.b(i3).a;
            if (j5 != j3) {
                long j6 = j5 + j4;
                int i4 = i3 - d7VarK.e;
                c7[] c7VarArr = d7VarK.f;
                c7[] c7VarArr2 = (c7[]) lw4.S(c7VarArr.length, c7VarArr);
                c7 c7Var = c7VarArr[i4];
                c7VarArr2[i4] = new c7(j6, c7Var.b, c7Var.c, c7Var.f, c7Var.e, c7Var.g, c7Var.h, c7Var.i);
                d7VarK = new d7(d7VarK.a, c7VarArr2, d7VarK.c, d7VarK.d, d7VarK.e);
            }
            i3++;
            j4 = j4;
            j3 = Long.MIN_VALUE;
        }
        return d7VarK;
    }

    public static int b(d7 d7Var, int i) {
        int i2 = d7Var.b(i).b;
        if (i2 == -1) {
            return 0;
        }
        return i2;
    }

    public static ClipBoxApplication c() {
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        if (clipBoxApplication != null) {
            return clipBoxApplication;
        }
        xv1.q("instance");
        throw null;
    }

    public static long d(long j, aj2 aj2Var, d7 d7Var) {
        return aj2Var.b() ? e(aj2Var.b, aj2Var.c, j, d7Var) : f(j, aj2Var.e, d7Var);
    }

    public static long e(int i, int i2, long j, d7 d7Var) {
        int i3;
        c7 c7VarB = d7Var.b(i);
        long j2 = j - c7VarB.a;
        int i4 = d7Var.e;
        while (true) {
            i3 = 0;
            if (i4 >= i) {
                break;
            }
            c7 c7VarB2 = d7Var.b(i4);
            while (i3 < b(d7Var, i4)) {
                j2 -= c7VarB2.g[i3];
                i3++;
            }
            j2 += c7VarB2.h;
            i4++;
        }
        if (i2 < b(d7Var, i)) {
            while (i3 < i2) {
                j2 -= c7VarB.g[i3];
                i3++;
            }
        }
        return j2;
    }

    public static long f(long j, int i, d7 d7Var) {
        if (i == -1) {
            i = d7Var.b;
        }
        long j2 = 0;
        for (int i2 = d7Var.e; i2 < i; i2++) {
            c7 c7VarB = d7Var.b(i2);
            long j3 = c7VarB.a;
            if (j3 == Long.MIN_VALUE || j3 > j - j2) {
                break;
            }
            for (int i3 = 0; i3 < b(d7Var, i2); i3++) {
                j2 += c7VarB.g[i3];
            }
            long j4 = c7VarB.h;
            j2 -= j4;
            long j5 = c7VarB.a;
            long j6 = j - j2;
            if (j4 + j5 > j6) {
                return Math.max(j5, j6);
            }
        }
        return j - j2;
    }

    public static long g(long j, aj2 aj2Var, d7 d7Var) {
        return aj2Var.b() ? h(aj2Var.b, aj2Var.c, j, d7Var) : i(j, aj2Var.e, d7Var);
    }

    public static long h(int i, int i2, long j, d7 d7Var) {
        int i3;
        c7 c7VarB = d7Var.b(i);
        long j2 = j + c7VarB.a;
        int i4 = d7Var.e;
        while (true) {
            i3 = 0;
            if (i4 >= i) {
                break;
            }
            c7 c7VarB2 = d7Var.b(i4);
            while (i3 < b(d7Var, i4)) {
                j2 += c7VarB2.g[i3];
                i3++;
            }
            j2 -= c7VarB2.h;
            i4++;
        }
        if (i2 < b(d7Var, i)) {
            while (i3 < i2) {
                j2 += c7VarB.g[i3];
                i3++;
            }
        }
        return j2;
    }

    public static long i(long j, int i, d7 d7Var) {
        if (i == -1) {
            i = d7Var.b;
        }
        long j2 = 0;
        for (int i2 = d7Var.e; i2 < i; i2++) {
            c7 c7VarB = d7Var.b(i2);
            long j3 = c7VarB.a;
            if (j3 == Long.MIN_VALUE || j3 > j) {
                break;
            }
            long j4 = j3 + j2;
            for (int i3 = 0; i3 < b(d7Var, i2); i3++) {
                j2 += c7VarB.g[i3];
            }
            long j5 = c7VarB.h;
            j2 -= j5;
            if (c7VarB.a + j5 > j) {
                return Math.max(j4, j + j2);
            }
        }
        return j + j2;
    }
}
