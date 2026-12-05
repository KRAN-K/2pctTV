package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oo {
    public final int a;
    public final String b;
    public final boolean c;
    public final long d;
    public final String e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final String j;

    public oo(int i, String str, boolean z, long j, String str2, int i2, boolean z2, boolean z3, String str3, String str4) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = j;
        this.e = str2;
        this.f = i2;
        this.g = z2;
        this.h = z3;
        this.i = str3;
        this.j = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo)) {
            return false;
        }
        oo ooVar = (oo) obj;
        return this.a == ooVar.a && xv1.a(this.b, ooVar.b) && this.c == ooVar.c && this.d == ooVar.d && xv1.a(this.e, ooVar.e) && this.f == ooVar.f && this.g == ooVar.g && this.h == ooVar.h && xv1.a(this.i, ooVar.i) && xv1.a(this.j, ooVar.j);
    }

    public final int hashCode() {
        int iH = cd2.h(this.d, cd2.g(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
        String str = this.e;
        return this.j.hashCode() + sc0.c(cd2.g(cd2.g(cd2.e(this.f, (iH + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("UserInfo(id=", ", username=", this.b, ", vip=", this.a);
        sbH.append(this.c);
        sbH.append(", createdAt=");
        sbH.append(this.d);
        sbH.append(", avatar=");
        sbH.append(this.e);
        sbH.append(", vipPaid=");
        sbH.append(this.f);
        sbH.append(", vipAdmin=");
        sbH.append(this.g);
        sbH.append(", deviceLimit=");
        sbH.append(this.h);
        sc0.u(sbH, ", tier=", this.i, ", displayName=", this.j);
        sbH.append(")");
        return sbH.toString();
    }
}
