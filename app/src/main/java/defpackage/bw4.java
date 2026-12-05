package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bw4 {
    public final int a;
    public final String b;
    public final boolean c;
    public final List d;

    public bw4(int i, String str, boolean z, List list) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = list;
    }

    public static bw4 a(bw4 bw4Var, String str, boolean z, ArrayList arrayList, int i) {
        int i2 = bw4Var.a;
        if ((i & 2) != 0) {
            str = bw4Var.b;
        }
        if ((i & 4) != 0) {
            z = bw4Var.c;
        }
        List list = arrayList;
        if ((i & 8) != 0) {
            list = bw4Var.d;
        }
        return new bw4(i2, str, z, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw4)) {
            return false;
        }
        bw4 bw4Var = (bw4) obj;
        return this.a == bw4Var.a && xv1.a(this.b, bw4Var.b) && this.c == bw4Var.c && xv1.a(this.d, bw4Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + cd2.g(sc0.c(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbH = u95.h("UList(id=", ", name=", this.b, ", onHome=", this.a);
        sbH.append(this.c);
        sbH.append(", items=");
        sbH.append(this.d);
        sbH.append(")");
        return sbH.toString();
    }
}
