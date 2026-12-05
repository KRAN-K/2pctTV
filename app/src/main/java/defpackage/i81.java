package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i81 {
    public final long a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final int g;
    public final float h;
    public final long i;

    public i81(long j, int i, String str, String str2, String str3, int i2, int i3, float f, long j2) {
        xv1.f(str, "codecs");
        xv1.f(str3, "uri");
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = i2;
        this.g = i3;
        this.h = f;
        this.i = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i81)) {
            return false;
        }
        i81 i81Var = (i81) obj;
        return this.a == i81Var.a && this.b == i81Var.b && xv1.a(this.c, i81Var.c) && xv1.a(this.d, i81Var.d) && xv1.a(this.e, i81Var.e) && this.f == i81Var.f && this.g == i81Var.g && Float.compare(this.h, i81Var.h) == 0 && this.i == i81Var.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + ((Float.hashCode(this.h) + cd2.e(this.g, cd2.e(this.f, sc0.c(sc0.c(sc0.c(cd2.e(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Variant(bandwidth=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.b);
        sc0.u(sb, ", codecs=", this.c, ", range=", this.d);
        sb.append(", uri=");
        sb.append(this.e);
        sb.append(", width=");
        sb.append(this.f);
        sb.append(", rawHeight=");
        sb.append(this.g);
        sb.append(", fps=");
        sb.append(this.h);
        sb.append(", avgBandwidth=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }
}
