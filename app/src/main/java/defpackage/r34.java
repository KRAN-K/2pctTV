package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r34 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final int f;
    public final int g;

    public r34(String str, String str2, String str3, String str4, Integer num, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = i;
        this.g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r34)) {
            return false;
        }
        r34 r34Var = (r34) obj;
        return xv1.a(this.a, r34Var.a) && xv1.a(this.b, r34Var.b) && xv1.a(this.c, r34Var.c) && xv1.a(this.d, r34Var.d) && xv1.a(this.e, r34Var.e) && this.f == r34Var.f && this.g == r34Var.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.e;
        return Integer.hashCode(this.g) + cd2.e(this.f, (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Meta(fileName=", this.a, ", releaseName=", this.b, ", releaseGroup=");
        sc0.u(sbT, this.c, ", releaseFormat=", this.d, ", fpsMilli=");
        sbT.append(this.e);
        sbT.append(", downloads=");
        sbT.append(this.f);
        sbT.append(", addedYear=");
        return sc0.h(sbT, this.g, ")");
    }
}
