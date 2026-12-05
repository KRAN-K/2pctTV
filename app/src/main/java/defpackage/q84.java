package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q84 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public q84(String str, String str2, List list, List list2, String str3) {
        xv1.f(list, "columnNames");
        xv1.f(list2, "referenceColumnNames");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q84)) {
            return false;
        }
        q84 q84Var = (q84) obj;
        if (xv1.a(this.a, q84Var.a) && xv1.a(this.b, q84Var.b) && xv1.a(this.c, q84Var.c) && xv1.a(this.d, q84Var.d)) {
            return xv1.a(this.e, q84Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + cd2.i(this.d, sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.a + "', onDelete='" + this.b + " +', onUpdate='" + this.c + "', columnNames=" + this.d + ", referenceColumnNames=" + this.e + '}';
    }
}
