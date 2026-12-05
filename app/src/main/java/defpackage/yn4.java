package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yn4 {
    public final String a;
    public final boolean b;
    public final String c;

    public yn4(String str, String str2, int i) {
        boolean z = (i & 2) == 0;
        str2 = (i & 4) != 0 ? "" : str2;
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn4)) {
            return false;
        }
        yn4 yn4Var = (yn4) obj;
        return xv1.a(this.a, yn4Var.a) && this.b == yn4Var.b && xv1.a(this.c, yn4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + cd2.g(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(hint=");
        sb.append(this.a);
        sb.append(", password=");
        sb.append(this.b);
        sb.append(", initial=");
        return sc0.i(sb, this.c, ")");
    }
}
