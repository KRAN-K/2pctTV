package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c60 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public c60(String str, String str2, String str3, int i) {
        str3 = (i & 4) != 0 ? null : str3;
        boolean z = (i & 8) == 0;
        xv1.f(str, "key");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c60)) {
            return false;
        }
        c60 c60Var = (c60) obj;
        return xv1.a(this.a, c60Var.a) && xv1.a(this.b, c60Var.b) && xv1.a(this.c, c60Var.c) && this.d == c60Var.d;
    }

    public final int hashCode() {
        int iC = sc0.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.d) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Shelf(key=", this.a, ", label=", this.b, ", genres=");
        sbT.append(this.c);
        sbT.append(", newest=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
