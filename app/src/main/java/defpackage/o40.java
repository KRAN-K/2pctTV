package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o40 {
    public final String a;
    public final String b;
    public final p40 c;

    public /* synthetic */ o40(String str, String str2) {
        this(str, str2, p40.CAPTURE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o40)) {
            return false;
        }
        o40 o40Var = (o40) obj;
        return xv1.a(this.a, o40Var.a) && xv1.a(this.b, o40Var.b) && this.c == o40Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + sc0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Detection(label=", this.a, ", pkg=", this.b, ", kind=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }

    public o40(String str, String str2, p40 p40Var) {
        xv1.f(str, "label");
        xv1.f(str2, "pkg");
        this.a = str;
        this.b = str2;
        this.c = p40Var;
    }
}
