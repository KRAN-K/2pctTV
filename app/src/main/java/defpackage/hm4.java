package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hm4 {
    public final int a;
    public final String b;
    public final int c;
    public final String d;

    public hm4(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm4)) {
            return false;
        }
        hm4 hm4Var = (hm4) obj;
        return this.a == hm4Var.a && this.b.equals(hm4Var.b) && this.c == hm4Var.c && this.d.equals(hm4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + cd2.e(this.c, sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Tile(id=", ", name=", this.b, ", colour=", this.a);
        sbH.append(this.c);
        sbH.append(", kind=");
        sbH.append(this.d);
        sbH.append(")");
        return sbH.toString();
    }
}
