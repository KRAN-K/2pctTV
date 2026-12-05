package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xb3 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final int f;

    public xb3(int i, int i2, int i3, String str, String str2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = z;
        this.f = i3;
    }

    public final boolean a() {
        return this.d >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb3)) {
            return false;
        }
        xb3 xb3Var = (xb3) obj;
        return this.a == xb3Var.a && xv1.a(this.b, xb3Var.b) && xv1.a(this.c, xb3Var.c) && this.d == xb3Var.d && this.e == xb3Var.e && this.f == xb3Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + cd2.g(cd2.e(this.d, sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("Profile(id=", ", name=", this.b, ", avatar=", this.a);
        sbH.append(this.c);
        sbH.append(", ageLimit=");
        sbH.append(this.d);
        sbH.append(", main=");
        sbH.append(this.e);
        sbH.append(", lock=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
