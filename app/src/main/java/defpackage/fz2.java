package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fz2 {
    public static final aj2 u = new aj2(new Object());
    public final qb4 a;
    public final aj2 b;
    public final long c;
    public final long d;
    public final int e;
    public final q61 f;
    public final boolean g;
    public final bj4 h;
    public final kj4 i;
    public final List j;
    public final aj2 k;
    public final boolean l;
    public final int m;
    public final int n;
    public final gz2 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public fz2(qb4 qb4Var, aj2 aj2Var, long j, long j2, int i, q61 q61Var, boolean z, bj4 bj4Var, kj4 kj4Var, List list, aj2 aj2Var2, boolean z2, int i2, int i3, gz2 gz2Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = qb4Var;
        this.b = aj2Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = q61Var;
        this.g = z;
        this.h = bj4Var;
        this.i = kj4Var;
        this.j = list;
        this.k = aj2Var2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = gz2Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static fz2 i(kj4 kj4Var) {
        qb4 qb4Var = qb4.EMPTY;
        bj4 bj4Var = bj4.d;
        dj3 dj3Var = dj3.V;
        gz2 gz2Var = gz2.d;
        aj2 aj2Var = u;
        return new fz2(qb4Var, aj2Var, -9223372036854775807L, 0L, 1, null, false, bj4Var, kj4Var, dj3Var, aj2Var, false, 1, 0, gz2Var, 0L, 0L, 0L, 0L, false);
    }

    public final fz2 a() {
        return new fz2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, j(), SystemClock.elapsedRealtime(), this.p);
    }

    public final fz2 b(aj2 aj2Var) {
        return new fz2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, aj2Var, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fz2 c(aj2 aj2Var, long j, long j2, long j3, long j4, bj4 bj4Var, kj4 kj4Var, List list) {
        return new fz2(this.a, aj2Var, j2, j3, this.e, this.f, this.g, bj4Var, kj4Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public final fz2 d(int i, int i2, boolean z) {
        return new fz2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fz2 e(q61 q61Var) {
        return new fz2(this.a, this.b, this.c, this.d, this.e, q61Var, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fz2 f(gz2 gz2Var) {
        return new fz2(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, gz2Var, this.q, this.r, this.s, this.t, this.p);
    }

    public final fz2 g(int i) {
        return new fz2(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final fz2 h(qb4 qb4Var) {
        return new fz2(qb4Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public final long j() {
        long j;
        long j2;
        if (!k()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return lw4.Q(lw4.e0(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public final boolean k() {
        return this.e == 3 && this.l && this.n == 0;
    }
}
