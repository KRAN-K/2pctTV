package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n13 {
    public final String a;
    public final String b;
    public final String c;
    public final double d;
    public final Double e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;

    public /* synthetic */ n13(String str, String str2, String str3, double d, Double d2, boolean z, int i, int i2, int i3) {
        this(str, str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? 0.0d : d, (i3 & 16) != 0 ? null : d2, (i3 & 32) == 0, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? 0 : i, (i3 & 256) != 0 ? 0 : i2);
    }

    public static n13 a(n13 n13Var, String str, int i) {
        if ((i & 1) != 0) {
            str = n13Var.a;
        }
        String str2 = str;
        String str3 = n13Var.b;
        String str4 = n13Var.c;
        double d = n13Var.d;
        Double d2 = n13Var.e;
        boolean z = (i & 32) != 0 ? n13Var.f : true;
        boolean z2 = n13Var.g;
        int i2 = n13Var.h;
        int i3 = n13Var.i;
        n13Var.getClass();
        xv1.f(str2, "text");
        xv1.f(str3, "lang");
        return new n13(str2, str3, str4, d, d2, z, z2, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n13)) {
            return false;
        }
        n13 n13Var = (n13) obj;
        return xv1.a(this.a, n13Var.a) && xv1.a(this.b, n13Var.b) && xv1.a(this.c, n13Var.c) && Double.compare(this.d, n13Var.d) == 0 && xv1.a(this.e, n13Var.e) && this.f == n13Var.f && this.g == n13Var.g && this.h == n13Var.h && this.i == n13Var.i;
    }

    public final int hashCode() {
        int iC = sc0.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iB = t00.b(this.d, (iC + (str == null ? 0 : str.hashCode())) * 31, 31);
        Double d = this.e;
        return Integer.hashCode(this.i) + cd2.e(this.h, cd2.g(cd2.g((iB + (d != null ? d.hashCode() : 0)) * 31, 31, this.f), 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("SubtitleDoc(text=", this.a, ", lang=", this.b, ", translatedFrom=");
        sbT.append(this.c);
        sbT.append(", fps=");
        sbT.append(this.d);
        sbT.append(", fit=");
        sbT.append(this.e);
        sbT.append(", muxed=");
        sbT.append(this.f);
        sbT.append(", mainstream=");
        sbT.append(this.g);
        sbT.append(", poolSize=");
        sbT.append(this.h);
        sbT.append(", clusterSize=");
        sbT.append(this.i);
        sbT.append(")");
        return sbT.toString();
    }

    public n13(String str, String str2, String str3, double d, Double d2, boolean z, boolean z2, int i, int i2) {
        xv1.f(str, "text");
        xv1.f(str2, "lang");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = z;
        this.g = z2;
        this.h = i;
        this.i = i2;
    }
}
