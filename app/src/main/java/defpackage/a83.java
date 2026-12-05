package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a83 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    public a83(String str, String str2, String str3, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a83)) {
            return false;
        }
        a83 a83Var = (a83) obj;
        return xv1.a(this.a, a83Var.a) && xv1.a(this.b, a83Var.b) && xv1.a(this.c, a83Var.c) && xv1.a(this.d, a83Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Repo(url=", this.a, ", name=", this.b, ", version=");
        sbT.append(this.c);
        sbT.append(", scrapers=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
