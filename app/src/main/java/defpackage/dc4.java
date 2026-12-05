package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dc4 {
    public final int a;
    public final String b;
    public final String c;
    public final double d;

    public dc4(int i, String str, String str2, double d) {
        xv1.f(str, "title");
        xv1.f(str2, "type");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc4)) {
            return false;
        }
        dc4 dc4Var = (dc4) obj;
        return this.a == dc4Var.a && xv1.a(this.b, dc4Var.b) && xv1.a(this.c, dc4Var.c) && Double.compare(this.d, dc4Var.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Match(id=", ", title=", this.b, ", type=", this.a);
        sbH.append(this.c);
        sbH.append(", score=");
        sbH.append(this.d);
        sbH.append(")");
        return sbH.toString();
    }
}
