package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lp4 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;

    public lp4(int i, String str, int i2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lp4)) {
            return false;
        }
        lp4 lp4Var = (lp4) obj;
        return xv1.a(this.a, lp4Var.a) && this.b == lp4Var.b && this.c == lp4Var.c && this.d == lp4Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + cd2.e(this.c, cd2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = sc0.m("Item(id=", this.a, ", labelRes=", ", iconRes=", this.b);
        sbM.append(this.c);
        sbM.append(", contentDescriptionRes=");
        sbM.append(this.d);
        sbM.append(")");
        return sbM.toString();
    }
}
