package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ey3 extends iy3 {
    public final long a;
    public final int b;
    public final double c;
    public final long d;
    public final String e;
    public final double f;
    public final long g;
    public final int h;
    public final long i;

    public ey3(long j, int i, double d, long j2, String str, double d2, long j3, int i2, long j4) {
        this.a = j;
        this.b = i;
        this.c = d;
        this.d = j2;
        this.e = str;
        this.f = d2;
        this.g = j3;
        this.h = i2;
        this.i = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey3)) {
            return false;
        }
        ey3 ey3Var = (ey3) obj;
        return this.a == ey3Var.a && this.b == ey3Var.b && Double.compare(this.c, ey3Var.c) == 0 && this.d == ey3Var.d && xv1.a(this.e, ey3Var.e) && Double.compare(this.f, ey3Var.f) == 0 && this.g == ey3Var.g && this.h == ey3Var.h && this.i == ey3Var.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + cd2.e(this.h, cd2.h(this.g, t00.b(this.f, sc0.c(cd2.h(this.d, t00.b(this.c, cd2.e(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31);
    }

    public final String toString() {
        return "Measured(deltaMs=" + this.a + ", anchors=" + this.b + ", madMs=" + this.c + ", windowCenterMs=" + this.d + ", language=" + this.e + ", scale=" + this.f + ", windowSpreadMs=" + this.g + ", windows=" + this.h + ", carriedMs=" + this.i + ")";
    }

    public /* synthetic */ ey3(long j, int i, double d, long j2, double d2, long j3, int i2) {
        this(j, i, d, j2, "", d2, j3, i2, 0L);
    }
}
