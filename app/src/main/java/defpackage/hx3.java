package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hx3 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public hx3(int i, int i2, String str, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx3)) {
            return false;
        }
        hx3 hx3Var = (hx3) obj;
        return xv1.a(this.a, hx3Var.a) && this.b == hx3Var.b && this.c == hx3Var.c && xv1.a(this.d, hx3Var.d) && xv1.a(this.e, hx3Var.e);
    }

    public final int hashCode() {
        int iC = sc0.c(cd2.e(this.c, cd2.e(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
        String str = this.e;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = sc0.m("Item(name=", this.a, ", iconRes=", ", color=", this.b);
        sbM.append(this.c);
        sbM.append(", defaultUrl=");
        sbM.append(this.d);
        sbM.append(", remoteConfigKey=");
        return sc0.i(sbM, this.e, ")");
    }
}
