package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y24 {
    public final double a;
    public final long b;
    public final int c;
    public final int d;

    public y24(double d, long j, int i, int i2) {
        this.a = d;
        this.b = j;
        this.c = i;
        this.d = i2;
    }

    public final double a() {
        int i = this.d;
        if (i == 0) {
            return 0.0d;
        }
        return ((double) this.c) / ((double) i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y24)) {
            return false;
        }
        y24 y24Var = (y24) obj;
        return Double.compare(this.a, y24Var.a) == 0 && this.b == y24Var.b && this.c == y24Var.c && this.d == y24Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + cd2.e(this.c, cd2.h(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Fit(scale=" + this.a + ", offsetMs=" + this.b + ", matched=" + this.c + ", total=" + this.d + ")";
    }
}
