package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z24 {
    public final long a;
    public final double b;
    public final double c;

    public z24(double d, double d2, long j) {
        this.a = j;
        this.b = d;
        this.c = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z24)) {
            return false;
        }
        z24 z24Var = (z24) obj;
        return this.a == z24Var.a && Double.compare(this.b, z24Var.b) == 0 && Double.compare(this.c, z24Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + t00.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = t00.r("Result(shiftMs=", this.a, ", matched=");
        sbR.append(this.b);
        sbR.append(", margin=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
