package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vw0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;
    public final String h;

    public vw0(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7) {
        xv1.f(str, "name");
        xv1.f(str2, "address");
        xv1.f(str4, "manufacturer");
        xv1.f(str5, "ip");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = str5;
        this.g = str6;
        this.h = str7;
    }

    public static vw0 a(vw0 vw0Var, boolean z) {
        String str = vw0Var.a;
        String str2 = vw0Var.b;
        String str3 = vw0Var.c;
        String str4 = vw0Var.d;
        String str5 = vw0Var.f;
        String str6 = vw0Var.g;
        String str7 = vw0Var.h;
        xv1.f(str, "name");
        xv1.f(str2, "address");
        xv1.f(str4, "manufacturer");
        xv1.f(str5, "ip");
        return new vw0(str, str2, str3, str4, z, str5, str6, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vw0)) {
            return false;
        }
        vw0 vw0Var = (vw0) obj;
        return xv1.a(this.a, vw0Var.a) && xv1.a(this.b, vw0Var.b) && xv1.a(this.c, vw0Var.c) && xv1.a(this.d, vw0Var.d) && this.e == vw0Var.e && xv1.a(this.f, vw0Var.f) && xv1.a(this.g, vw0Var.g) && xv1.a(this.h, vw0Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + sc0.c(sc0.c(cd2.g(sc0.c(sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("DlnaDevice(name=", this.a, ", address=", this.b, ", controlUrl=");
        sc0.u(sbT, this.c, ", manufacturer=", this.d, ", isWebOs=");
        sbT.append(this.e);
        sbT.append(", ip=");
        sbT.append(this.f);
        sbT.append(", serviceType=");
        return u95.g(sbT, this.g, ", renderControlUrl=", this.h, ")");
    }
}
