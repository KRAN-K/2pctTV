package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class io {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final long f;
    public final int g;

    public io(int i, String str, String str2, int i2, boolean z, long j, int i3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = z;
        this.f = j;
        this.g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof io)) {
            return false;
        }
        io ioVar = (io) obj;
        return this.a == ioVar.a && xv1.a(this.b, ioVar.b) && xv1.a(this.c, ioVar.c) && this.d == ioVar.d && this.e == ioVar.e && this.f == ioVar.f && this.g == ioVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + cd2.h(this.f, cd2.g(cd2.e(this.d, sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("ProfileInfo(id=", ", name=", this.b, ", avatar=", this.a);
        sbH.append(this.c);
        sbH.append(", ageLimit=");
        sbH.append(this.d);
        sbH.append(", main=");
        sbH.append(this.e);
        sbH.append(", libVer=");
        sbH.append(this.f);
        sbH.append(", lock=");
        sbH.append(this.g);
        sbH.append(")");
        return sbH.toString();
    }
}
