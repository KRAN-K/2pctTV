package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cc4 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final f74 e;

    public cc4(int i, int i2, String str, String str2) {
        xv1.f(str, "title");
        xv1.f(str2, "type");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = di5.e(new a7(this, 19));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc4)) {
            return false;
        }
        cc4 cc4Var = (cc4) obj;
        return this.a == cc4Var.a && xv1.a(this.b, cc4Var.b) && xv1.a(this.c, cc4Var.c) && this.d == cc4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Entry(id=", ", title=", this.b, ", type=", this.a);
        sbH.append(this.c);
        sbH.append(", votes=");
        sbH.append(this.d);
        sbH.append(")");
        return sbH.toString();
    }
}
