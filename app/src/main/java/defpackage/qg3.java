package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qg3 {
    public final int a;
    public final String b;
    public final double c;

    public qg3(int i, String str, double d) {
        xv1.f(str, "type");
        this.a = i;
        this.b = str;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg3)) {
            return false;
        }
        qg3 qg3Var = (qg3) obj;
        return this.a == qg3Var.a && xv1.a(this.b, qg3Var.b) && Double.compare(this.c, qg3Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + sc0.c(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Seed(id=", ", type=", this.b, ", weight=", this.a);
        sbH.append(this.c);
        sbH.append(")");
        return sbH.toString();
    }
}
