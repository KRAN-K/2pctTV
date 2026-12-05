package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xm1 {
    public final String a;
    public final String b;
    public final String c;

    public xm1(String str, String str2, String str3) {
        xv1.f(str3, "uri");
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm1)) {
            return false;
        }
        xm1 xm1Var = (xm1) obj;
        return xv1.a(this.a, xm1Var.a) && xv1.a(this.b, xm1Var.b) && xv1.a(this.c, xm1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + sc0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return sc0.i(t00.t("Track(lang=", this.a, ", name=", this.b, ", uri="), this.c, ")");
    }
}
