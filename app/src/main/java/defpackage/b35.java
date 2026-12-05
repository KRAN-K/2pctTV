package defpackage;

import com.streamflixreborn.streamflix.utils.TMDb3;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b35 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final double h;

    public b35(double d, int i, long j, String str, String str2, String str3, String str4, String str5) {
        xv1.f(str, "type");
        xv1.f(str2, "title");
        xv1.f(str5, TMDb3.Params.Key.YEAR);
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = j;
        this.h = d;
    }

    public static b35 a(b35 b35Var, String str, String str2, double d, int i) {
        int i2 = b35Var.a;
        String str3 = b35Var.b;
        String str4 = b35Var.c;
        if ((i & 8) != 0) {
            str = b35Var.d;
        }
        String str5 = str;
        if ((i & 16) != 0) {
            str2 = b35Var.e;
        }
        String str6 = str2;
        String str7 = b35Var.f;
        long j = b35Var.g;
        if ((i & 128) != 0) {
            d = b35Var.h;
        }
        xv1.f(str3, "type");
        xv1.f(str4, "title");
        xv1.f(str7, TMDb3.Params.Key.YEAR);
        return new b35(d, i2, j, str3, str4, str5, str6, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b35)) {
            return false;
        }
        b35 b35Var = (b35) obj;
        return this.a == b35Var.a && xv1.a(this.b, b35Var.b) && xv1.a(this.c, b35Var.c) && xv1.a(this.d, b35Var.d) && xv1.a(this.e, b35Var.e) && xv1.a(this.f, b35Var.f) && this.g == b35Var.g && Double.compare(this.h, b35Var.h) == 0;
    }

    public final int hashCode() {
        int iC = sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return Double.hashCode(this.h) + cd2.h(this.g, sc0.c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Item(id=", ", type=", this.b, ", title=", this.a);
        sc0.u(sbH, this.c, ", posterPath=", this.d, ", backdropPath=");
        sc0.u(sbH, this.e, ", year=", this.f, ", timestamp=");
        sbH.append(this.g);
        sbH.append(", vote=");
        sbH.append(this.h);
        sbH.append(")");
        return sbH.toString();
    }

    public /* synthetic */ b35(int i, String str, String str2, String str3, String str4, long j) {
        this(0.0d, i, j, str, str2, str3, null, str4);
    }
}
