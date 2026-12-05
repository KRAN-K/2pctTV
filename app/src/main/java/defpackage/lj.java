package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lj {
    public final long a;
    public final double b;
    public final long c;
    public final double d;

    public lj(long j, double d, long j2, double d2) {
        this.a = j;
        this.b = d;
        this.c = j2;
        this.d = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lj)) {
            return false;
        }
        lj ljVar = (lj) obj;
        return this.a == ljVar.a && Double.compare(this.b, ljVar.b) == 0 && this.c == ljVar.c && Double.compare(this.d, ljVar.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + cd2.h(this.c, t00.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = t00.r("Offset(deltaMs=", this.a, ", confidence=");
        sbR.append(this.b);
        sbR.append(", windowCenterMs=");
        sbR.append(this.c);
        sbR.append(", scale=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
