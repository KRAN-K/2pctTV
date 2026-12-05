package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rs3 {
    public final int a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final int f;
    public final String g;
    public final int h;
    public final int i;
    public final boolean j;

    public rs3(int i, String str, String str2, boolean z, int i2, int i3, String str3, int i4, int i5, boolean z2) {
        xv1.f(str, "name");
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = str3;
        this.h = i4;
        this.i = i5;
        this.j = z2;
    }

    public static rs3 a(rs3 rs3Var, int i, String str, String str2, boolean z, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = rs3Var.a;
        }
        int i4 = i;
        if ((i3 & 2) != 0) {
            str = rs3Var.b;
        }
        String str3 = str;
        String str4 = (i3 & 4) != 0 ? rs3Var.c : str2;
        boolean z2 = (i3 & 8) != 0 ? rs3Var.d : z;
        int i5 = rs3Var.e;
        int i6 = (i3 & 32) != 0 ? rs3Var.f : i2;
        String str5 = rs3Var.g;
        int i7 = rs3Var.h;
        int i8 = rs3Var.i;
        boolean z3 = rs3Var.j;
        rs3Var.getClass();
        xv1.f(str3, "name");
        xv1.f(str4, "meta");
        return new rs3(i4, str3, str4, z2, i5, i6, str5, i7, i8, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs3)) {
            return false;
        }
        rs3 rs3Var = (rs3) obj;
        return this.a == rs3Var.a && xv1.a(this.b, rs3Var.b) && xv1.a(this.c, rs3Var.c) && this.d == rs3Var.d && this.e == rs3Var.e && this.f == rs3Var.f && xv1.a(this.g, rs3Var.g) && this.h == rs3Var.h && this.i == rs3Var.i && this.j == rs3Var.j;
    }

    public final int hashCode() {
        int iE = cd2.e(this.f, cd2.e(this.e, cd2.g(sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31);
        String str = this.g;
        return Boolean.hashCode(this.j) + cd2.e(this.i, cd2.e(this.h, (iE + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("ServerRow(number=", ", name=", this.b, ", meta=", this.a);
        sbH.append(this.c);
        sbH.append(", current=");
        sbH.append(this.d);
        sbH.append(", realIndex=");
        sc0.t(sbH, this.e, ", mirrorIndex=", this.f, ", badge=");
        sbH.append(this.g);
        sbH.append(", fastHit=");
        sbH.append(this.h);
        sbH.append(", pluginIndex=");
        sbH.append(this.i);
        sbH.append(", hdr=");
        sbH.append(this.j);
        sbH.append(")");
        return sbH.toString();
    }

    public /* synthetic */ rs3(int i, String str, String str2, boolean z, int i2, String str3, int i3, int i4, boolean z2, int i5) {
        this(i, str, str2, z, i2, -1, (i5 & 64) != 0 ? null : str3, (i5 & 128) != 0 ? -1 : i3, (i5 & 256) != 0 ? -1 : i4, (i5 & 512) != 0 ? false : z2);
    }
}
