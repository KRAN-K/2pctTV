package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b83 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Set e;
    public final String f;
    public final List g;
    public final boolean h;

    public b83(String str, String str2, String str3, String str4, Set set, String str5, List list, boolean z) {
        xv1.f(str5, "file");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = set;
        this.f = str5;
        this.g = list;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b83)) {
            return false;
        }
        b83 b83Var = (b83) obj;
        return xv1.a(this.a, b83Var.a) && xv1.a(this.b, b83Var.b) && xv1.a(this.c, b83Var.c) && xv1.a(this.d, b83Var.d) && xv1.a(this.e, b83Var.e) && xv1.a(this.f, b83Var.f) && xv1.a(this.g, b83Var.g) && this.h == b83Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + cd2.i(this.g, sc0.c((this.e.hashCode() + sc0.c(sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31, 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Scraper(id=", this.a, ", name=", this.b, ", description=");
        sc0.u(sbT, this.c, ", version=", this.d, ", types=");
        sbT.append(this.e);
        sbT.append(", file=");
        sbT.append(this.f);
        sbT.append(", languages=");
        sbT.append(this.g);
        sbT.append(", on=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
