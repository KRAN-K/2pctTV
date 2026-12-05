package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iv4 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public iv4(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv4)) {
            return false;
        }
        iv4 iv4Var = (iv4) obj;
        return this.a == iv4Var.a && xv1.a(this.b, iv4Var.b) && xv1.a(this.c, iv4Var.c) && xv1.a(this.d, iv4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return u95.g(u95.h("UpdateInfo(versionCode=", ", label=", this.b, ", apkUrl=", this.a), this.c, ", notes=", this.d, ")");
    }
}
