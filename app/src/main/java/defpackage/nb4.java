package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nb4 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public d7 g = d7.g;

    static {
        int i2 = lw4.a;
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
    }

    public final long a(int i2, int i3) {
        c7 c7VarB = this.g.b(i2);
        if (c7VarB.b != -1) {
            return c7VarB.g[i3];
        }
        return -9223372036854775807L;
    }

    public final long b(int i2) {
        return this.g.b(i2).a;
    }

    public final int c(int i2, int i3) {
        c7 c7VarB = this.g.b(i2);
        if (c7VarB.b != -1) {
            return c7VarB.f[i3];
        }
        return 0;
    }

    public final int d(int i2) {
        return this.g.b(i2).b(-1);
    }

    public final boolean e(int i2) {
        d7 d7Var = this.g;
        return i2 == d7Var.b - 1 && d7Var.e(i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nb4.class.equals(obj.getClass())) {
            nb4 nb4Var = (nb4) obj;
            if (lw4.a(this.a, nb4Var.a) && lw4.a(this.b, nb4Var.b) && this.c == nb4Var.c && this.d == nb4Var.d && this.e == nb4Var.e && this.f == nb4Var.f && lw4.a(this.g, nb4Var.g)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(int i2) {
        return this.g.b(i2).i;
    }

    public final void g(Object obj, Object obj2, int i2, long j2, long j3, d7 d7Var, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j2;
        this.e = j3;
        this.g = d7Var;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j2 = this.d;
        int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        return this.g.hashCode() + ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
