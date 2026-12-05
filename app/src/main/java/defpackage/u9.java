package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u9 {
    public final long a;
    public final qb4 b;
    public final int c;
    public final aj2 d;
    public final long e;
    public final qb4 f;
    public final int g;
    public final aj2 h;
    public final long i;
    public final long j;

    public u9(long j, qb4 qb4Var, int i, aj2 aj2Var, long j2, qb4 qb4Var2, int i2, aj2 aj2Var2, long j3, long j4) {
        this.a = j;
        this.b = qb4Var;
        this.c = i;
        this.d = aj2Var;
        this.e = j2;
        this.f = qb4Var2;
        this.g = i2;
        this.h = aj2Var2;
        this.i = j3;
        this.j = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u9.class == obj.getClass()) {
            u9 u9Var = (u9) obj;
            if (this.a == u9Var.a && this.c == u9Var.c && this.e == u9Var.e && this.g == u9Var.g && this.i == u9Var.i && this.j == u9Var.j && b16.a(this.b, u9Var.b) && b16.a(this.d, u9Var.d) && b16.a(this.f, u9Var.f) && b16.a(this.h, u9Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
    }
}
