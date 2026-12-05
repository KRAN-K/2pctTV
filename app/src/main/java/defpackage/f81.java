package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f81 {
    public final double a;
    public final double b;
    public final long c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final int h;

    public f81(double d, double d2, long j, boolean z, int i, boolean z2, int i2, int i3) {
        boolean z3 = (i3 & 32) == 0;
        z2 = (i3 & 64) != 0 ? false : z2;
        i2 = (i3 & 128) != 0 ? 0 : i2;
        this.a = d;
        this.b = d2;
        this.c = j;
        this.d = z;
        this.e = i;
        this.f = z3;
        this.g = z2;
        this.h = i2;
    }

    public final boolean a() {
        double d = this.b;
        if (d > 0.0d) {
            return this.a >= d * ((double) 2);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f81)) {
            return false;
        }
        f81 f81Var = (f81) obj;
        return Double.compare(this.a, f81Var.a) == 0 && Double.compare(this.b, f81Var.b) == 0 && this.c == f81Var.c && this.d == f81Var.d && this.e == f81Var.e && this.f == f81Var.f && this.g == f81Var.g && this.h == f81Var.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + cd2.g(cd2.g(cd2.e(this.e, cd2.g(cd2.h(this.c, t00.b(this.b, Double.hashCode(this.a) * 31, 31), 31), 31, this.d), 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Delivery(mbps=");
        sb.append(this.a);
        sb.append(", needMbps=");
        sb.append(this.b);
        sb.append(", ttfbMs=");
        sb.append(this.c);
        sb.append(", hdr=");
        sb.append(this.d);
        sb.append(", rung=");
        sb.append(this.e);
        sb.append(", timedOut=");
        sb.append(this.f);
        sb.append(", noSound=");
        sb.append(this.g);
        sb.append(", top=");
        return sc0.h(sb, this.h, ")");
    }
}
