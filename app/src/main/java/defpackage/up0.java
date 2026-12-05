package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class up0 {
    public final p90 a;
    public final bk3 b;
    public final et c;
    public final km0 d;
    public final long e;
    public final long f;

    public up0(long j, bk3 bk3Var, et etVar, p90 p90Var, long j2, km0 km0Var) {
        this.e = j;
        this.b = bk3Var;
        this.c = etVar;
        this.f = j2;
        this.a = p90Var;
        this.d = km0Var;
    }

    public final up0 a(long j, bk3 bk3Var) throws rt {
        long jP;
        long jP2;
        km0 km0VarD = this.b.d();
        km0 km0VarD2 = bk3Var.d();
        if (km0VarD == null) {
            return new up0(j, bk3Var, this.c, this.a, this.f, km0VarD);
        }
        if (!km0VarD.u()) {
            return new up0(j, bk3Var, this.c, this.a, this.f, km0VarD2);
        }
        long jY = km0VarD.y(j);
        if (jY == 0) {
            return new up0(j, bk3Var, this.c, this.a, this.f, km0VarD2);
        }
        r26.h(km0VarD2);
        long jV = km0VarD.v();
        long jA = km0VarD.a(jV);
        long j2 = jY + jV;
        long j3 = j2 - 1;
        long jC = km0VarD.c(j3, j) + km0VarD.a(j3);
        long jV2 = km0VarD2.v();
        long jA2 = km0VarD2.a(jV2);
        long j4 = this.f;
        if (jC != jA2) {
            if (jC < jA2) {
                throw new rt();
            }
            if (jA2 < jA) {
                jP2 = j4 - (km0VarD2.p(jA, j) - jV);
            } else {
                jP = km0VarD.p(jA2, j) - jV2;
            }
            return new up0(j, bk3Var, this.c, this.a, jP2, km0VarD2);
        }
        jP = j2 - jV2;
        jP2 = jP + j4;
        return new up0(j, bk3Var, this.c, this.a, jP2, km0VarD2);
    }

    public final long b(long j) {
        km0 km0Var = this.d;
        r26.h(km0Var);
        return km0Var.g(this.e, j) + this.f;
    }

    public final long c(long j) {
        long jB = b(j);
        km0 km0Var = this.d;
        r26.h(km0Var);
        return (km0Var.B(this.e, j) + jB) - 1;
    }

    public final long d() {
        km0 km0Var = this.d;
        r26.h(km0Var);
        return km0Var.y(this.e);
    }

    public final long e(long j) {
        long jF = f(j);
        km0 km0Var = this.d;
        r26.h(km0Var);
        return km0Var.c(j - this.f, this.e) + jF;
    }

    public final long f(long j) {
        km0 km0Var = this.d;
        r26.h(km0Var);
        return km0Var.a(j - this.f);
    }

    public final boolean g(long j, long j2) {
        km0 km0Var = this.d;
        r26.h(km0Var);
        return km0Var.u() || j2 == -9223372036854775807L || e(j) <= j2;
    }
}
