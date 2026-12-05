package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n45 {
    public final long a;
    public final long b;
    public final String c;

    public n45(long j, long j2, String str) {
        xv1.f(str, "text");
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n45)) {
            return false;
        }
        n45 n45Var = (n45) obj;
        return this.a == n45Var.a && this.b == n45Var.b && xv1.a(this.c, n45Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + cd2.h(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = t00.r("Word(startMs=", this.a, ", endMs=");
        sbR.append(this.b);
        sbR.append(", text=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
