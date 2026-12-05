package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j13 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public j13(int i, int i2, int i3, int i4, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j13)) {
            return false;
        }
        j13 j13Var = (j13) obj;
        return this.a == j13Var.a && this.b == j13Var.b && this.c == j13Var.c && this.d == j13Var.d && this.e == j13Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + cd2.e(this.d, cd2.e(this.c, cd2.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbK = sc0.k(this.a, this.b, "OutroCompaction(padDp=", ", buttonDp=", ", ruleTopDp=");
        sc0.t(sbK, this.c, ", ruleBottomDp=", this.d, ", showLabel=");
        return t00.q(")", sbK, this.e);
    }
}
