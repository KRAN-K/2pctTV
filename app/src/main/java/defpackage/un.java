package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class un {
    public final String a;
    public final int b;
    public final String c;

    public un(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof un)) {
            return false;
        }
        un unVar = (un) obj;
        return xv1.a(this.a, unVar.a) && this.b == unVar.b && xv1.a(this.c, unVar.c);
    }

    public final int hashCode() {
        int iE = cd2.e(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return sc0.i(sc0.m("AuthResponse(token=", this.a, ", userId=", ", recoveryCode=", this.b), this.c, ")");
    }
}
