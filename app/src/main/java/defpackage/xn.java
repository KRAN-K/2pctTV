package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xn {
    public final int a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final boolean f;

    public xn(int i, String str, String str2, long j, long j2, boolean z) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn)) {
            return false;
        }
        xn xnVar = (xn) obj;
        return this.a == xnVar.a && xv1.a(this.b, xnVar.b) && xv1.a(this.c, xnVar.c) && this.d == xnVar.d && this.e == xnVar.e && this.f == xnVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + cd2.h(this.e, cd2.h(this.d, sc0.c(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("DeviceSession(id=", ", name=", this.b, ", platform=", this.a);
        sbH.append(this.c);
        sbH.append(", createdAt=");
        sbH.append(this.d);
        sbH.append(", lastSeen=");
        sbH.append(this.e);
        sbH.append(", current=");
        return t00.q(")", sbH, this.f);
    }
}
