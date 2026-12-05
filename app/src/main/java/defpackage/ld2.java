package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ld2 {
    public final aj2 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public ld2(aj2 aj2Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        r26.c(!z4 || z2);
        r26.c(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        r26.c(z5);
        this.a = aj2Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final ld2 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new ld2(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final ld2 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new ld2(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ld2.class == obj.getClass()) {
            ld2 ld2Var = (ld2) obj;
            if (this.b == ld2Var.b && this.c == ld2Var.c && this.d == ld2Var.d && this.e == ld2Var.e && this.f == ld2Var.f && this.g == ld2Var.g && this.h == ld2Var.h && this.i == ld2Var.i && lw4.a(this.a, ld2Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
