package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j34 {
    public final double a;
    public final double b;
    public final double c;

    public j34(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j34)) {
            return false;
        }
        j34 j34Var = (j34) obj;
        return Double.compare(this.a, j34Var.a) == 0 && Double.compare(this.b, j34Var.b) == 0 && Double.compare(this.c, j34Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + t00.b(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Detection(fps=" + this.a + ", fit=" + this.b + ", runnerUp=" + this.c + ")";
    }
}
