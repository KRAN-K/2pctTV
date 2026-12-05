package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i33 {
    public final lj4 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;

    public i33(lj4 lj4Var, int i, int i2, boolean z, int i3) {
        this.a = lj4Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i33)) {
            return false;
        }
        i33 i33Var = (i33) obj;
        return xv1.a(this.a, i33Var.a) && this.b == i33Var.b && this.c == i33Var.c && this.d == i33Var.d && this.e == i33Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + cd2.g(cd2.e(this.c, cd2.e(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("V(group=");
        sb.append(this.a);
        sb.append(", idx=");
        sb.append(this.b);
        sb.append(", h=");
        sb.append(this.c);
        sb.append(", hdr=");
        sb.append(this.d);
        sb.append(", bitrate=");
        return sc0.h(sb, this.e, ")");
    }
}
