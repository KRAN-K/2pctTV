package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ym1 {
    public final long a;
    public final long b;
    public final String c;

    public ym1(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym1)) {
            return false;
        }
        ym1 ym1Var = (ym1) obj;
        return this.a == ym1Var.a && this.b == ym1Var.b && xv1.a(this.c, ym1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + cd2.h(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = t00.r("RawCue(start=", this.a, ", end=");
        sbR.append(this.b);
        sbR.append(", text=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
