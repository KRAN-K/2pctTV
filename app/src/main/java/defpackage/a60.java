package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a60 {
    public final int a;
    public final boolean b;
    public final Integer c;
    public final String d;

    public a60(int i, boolean z, Integer num, String str) {
        this.a = i;
        this.b = z;
        this.c = num;
        this.d = str;
    }

    public final String a(zc zcVar) {
        xv1.f(zcVar, "ctx");
        Integer num = this.c;
        String string = num != null ? zcVar.getString(num.intValue()) : null;
        if (string != null) {
            return string;
        }
        me4 me4Var = me4.a;
        String str = (String) me4.G(this.b ? "tv" : "movie").get(Integer.valueOf(this.a));
        if (str != null) {
            String str2 = c24.J(str) ? null : str;
            if (str2 != null) {
                return str2;
            }
        }
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) obj;
        return this.a == a60Var.a && this.b == a60Var.b && xv1.a(this.c, a60Var.c) && this.d.equals(a60Var.d);
    }

    public final int hashCode() {
        int iG = cd2.g(Integer.hashCode(this.a) * 31, 31, this.b);
        Integer num = this.c;
        return this.d.hashCode() + ((iG + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "Genre(id=" + this.a + ", tv=" + this.b + ", titleRes=" + this.c + ", english=" + this.d + ")";
    }
}
