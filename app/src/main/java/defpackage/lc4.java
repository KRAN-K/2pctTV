package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lc4 {
    public final boolean a;
    public final String b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public lc4(boolean z, String str, Integer num, String str2, String str3, String str4, int i) {
        str = (i & 2) != 0 ? "" : str;
        num = (i & 4) != 0 ? null : num;
        if ((i & 8) != 0) {
            me4 me4Var = me4.a;
            str2 = me4.M();
        }
        str3 = (i & 16) != 0 ? "popularity.desc" : str3;
        String str5 = (i & 32) != 0 ? null : TranslateLanguage.JAPANESE;
        str4 = (i & 64) != 0 ? null : str4;
        xv1.f(str, "filter");
        xv1.f(str2, "lang");
        this.a = z;
        this.b = str;
        this.c = num;
        this.d = str2;
        this.e = str3;
        this.f = str5;
        this.g = str4;
    }

    public final boolean a() {
        String str = this.b;
        return k24.u(str, "&with_networks=", false) || k24.u(str, "&with_companies=", false) || k24.u(str, "&with_watch_providers=", false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lc4)) {
            return false;
        }
        lc4 lc4Var = (lc4) obj;
        return this.a == lc4Var.a && xv1.a(this.b, lc4Var.b) && xv1.a(this.c, lc4Var.c) && xv1.a(this.d, lc4Var.d) && xv1.a(this.e, lc4Var.e) && xv1.a(this.f, lc4Var.f) && xv1.a(this.g, lc4Var.g);
    }

    public final int hashCode() {
        int iC = sc0.c(Boolean.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        int iC2 = sc0.c(sc0.c((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogSpec(tv=");
        sb.append(this.a);
        sb.append(", filter=");
        sb.append(this.b);
        sb.append(", genre=");
        sb.append(this.c);
        sb.append(", lang=");
        sb.append(this.d);
        sb.append(", sort=");
        sc0.u(sb, this.e, ", origLang=", this.f, ", since=");
        return sc0.i(sb, this.g, ")");
    }
}
