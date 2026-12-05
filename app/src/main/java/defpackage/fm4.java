package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fm4 {
    public final String a;
    public final gm4 b;
    public final boolean c;
    public final List d;

    public /* synthetic */ fm4(String str, gm4 gm4Var, int i) {
        this(str, gm4Var, (i & 4) != 0, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm4)) {
            return false;
        }
        fm4 fm4Var = (fm4) obj;
        return xv1.a(this.a, fm4Var.a) && xv1.a(this.b, fm4Var.b) && this.c == fm4Var.c && xv1.a(this.d, fm4Var.d);
    }

    public final int hashCode() {
        int iG = cd2.g((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        List list = this.d;
        return iG + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "Entry(title=" + this.a + ", feed=" + this.b + ", seeAll=" + this.c + ", tiles=" + this.d + ")";
    }

    public fm4(String str, gm4 gm4Var, boolean z, List list) {
        xv1.f(str, "title");
        this.a = str;
        this.b = gm4Var;
        this.c = z;
        this.d = list;
    }
}
