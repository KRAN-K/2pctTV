package defpackage;

import com.streamflixreborn.streamflix.utils.TMDb3;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mo2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final double g;
    public final long h;

    public mo2(double d, int i, long j, String str, String str2, String str3, String str4, String str5) {
        xv1.f(str, "type");
        xv1.f(str2, "title");
        xv1.f(str5, TMDb3.Params.Key.YEAR);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = d;
        this.h = j;
    }

    public static mo2 a(mo2 mo2Var, String str, String str2, String str3, double d, long j, int i) {
        int i2 = mo2Var.a;
        String str4 = mo2Var.b;
        if ((i & 4) != 0) {
            str = mo2Var.c;
        }
        String str5 = str;
        if ((i & 8) != 0) {
            str2 = mo2Var.d;
        }
        String str6 = str2;
        String str7 = mo2Var.e;
        String str8 = (i & 32) != 0 ? mo2Var.f : str3;
        double d2 = (i & 64) != 0 ? mo2Var.g : d;
        long j2 = (i & 128) != 0 ? mo2Var.h : j;
        xv1.f(str4, "type");
        xv1.f(str5, "title");
        xv1.f(str8, TMDb3.Params.Key.YEAR);
        return new mo2(d2, i2, j2, str4, str5, str6, str7, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo2)) {
            return false;
        }
        mo2 mo2Var = (mo2) obj;
        return this.a == mo2Var.a && xv1.a(this.b, mo2Var.b) && xv1.a(this.c, mo2Var.c) && xv1.a(this.d, mo2Var.d) && xv1.a(this.e, mo2Var.e) && xv1.a(this.f, mo2Var.f) && Double.compare(this.g, mo2Var.g) == 0 && this.h == mo2Var.h;
    }

    public final int hashCode() {
        int iC = sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return Long.hashCode(this.h) + t00.b(this.g, sc0.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Item(id=", ", type=", this.b, ", title=", this.a);
        sc0.u(sbH, this.c, ", posterPath=", this.d, ", backdropPath=");
        sc0.u(sbH, this.e, ", year=", this.f, ", vote=");
        sbH.append(this.g);
        sbH.append(", addedAt=");
        sbH.append(this.h);
        sbH.append(")");
        return sbH.toString();
    }

    public /* synthetic */ mo2(int i, String str, String str2, String str3, String str4, String str5, double d) {
        this(d, i, System.currentTimeMillis() / ((long) 1000), str, str2, str3, str4, str5);
    }
}
