package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m13 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final double g;
    public final int h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public final String m;
    public final int n;

    public /* synthetic */ m13(String str, String str2, String str3, String str4, String str5, String str6, double d, int i, String str7, String str8, int i2, String str9, int i3, int i4) {
        this(str, str2, str3, (i4 & 8) != 0 ? "" : str4, (i4 & 16) != 0 ? "" : str5, str6, (i4 & 64) != 0 ? 0.0d : d, (i4 & 128) != 0 ? 0 : i, (String) null, (i4 & 512) != 0 ? "" : str7, (i4 & 1024) != 0 ? "" : str8, (i4 & 2048) != 0 ? 0 : i2, (i4 & 4096) != 0 ? "" : str9, (i4 & 8192) != 0 ? 0 : i3);
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m13)) {
            return false;
        }
        m13 m13Var = (m13) obj;
        return xv1.a(this.a, m13Var.a) && xv1.a(this.b, m13Var.b) && xv1.a(this.c, m13Var.c) && xv1.a(this.d, m13Var.d) && xv1.a(this.e, m13Var.e) && xv1.a(this.f, m13Var.f) && Double.compare(this.g, m13Var.g) == 0 && this.h == m13Var.h && xv1.a(this.i, m13Var.i) && xv1.a(this.j, m13Var.j) && xv1.a(this.k, m13Var.k) && this.l == m13Var.l && xv1.a(this.m, m13Var.m) && this.n == m13Var.n;
    }

    public final int hashCode() {
        int iE = cd2.e(this.h, t00.b(this.g, sc0.c(sc0.c(sc0.c(sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31);
        String str = this.i;
        return Integer.hashCode(this.n) + sc0.c(cd2.e(this.l, sc0.c(sc0.c((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.j), 31, this.k), 31), 31, this.m);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("SubResult(label=", this.a, ", lang=", this.b, ", url=");
        sc0.u(sbT, this.c, ", season=", this.d, ", episode=");
        sc0.u(sbT, this.e, ", rawFilename=", this.f, ", fps=");
        sbT.append(this.g);
        sbT.append(", downloads=");
        sbT.append(this.h);
        sc0.u(sbT, ", translateTo=", this.i, ", releaseFormat=", this.j);
        sbT.append(", releaseGroup=");
        sbT.append(this.k);
        sbT.append(", fpsMilli=");
        sbT.append(this.l);
        sbT.append(", releaseName=");
        sbT.append(this.m);
        sbT.append(", addedYear=");
        sbT.append(this.n);
        sbT.append(")");
        return sbT.toString();
    }

    public m13(String str, String str2, String str3, String str4, String str5, String str6, double d, int i, String str7, String str8, String str9, int i2, String str10, int i3) {
        xv1.f(str, "label");
        xv1.f(str2, "lang");
        xv1.f(str3, "url");
        xv1.f(str4, "season");
        xv1.f(str5, "episode");
        xv1.f(str8, "releaseFormat");
        xv1.f(str9, "releaseGroup");
        xv1.f(str10, "releaseName");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = d;
        this.h = i;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = i2;
        this.m = str10;
        this.n = i3;
    }
}
