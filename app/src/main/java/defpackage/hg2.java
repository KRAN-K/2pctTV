package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hg2 {
    public final st1 a;
    public final int b;
    public final long c;

    public hg2(List list, int i, long j) {
        this.a = st1.m(list);
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hg2)) {
            return false;
        }
        hg2 hg2Var = (hg2) obj;
        if (this.a.equals(hg2Var.a)) {
            Integer numValueOf = Integer.valueOf(this.b);
            Integer numValueOf2 = Integer.valueOf(hg2Var.b);
            int i = lw4.a;
            if (numValueOf.equals(numValueOf2) && Long.valueOf(this.c).equals(Long.valueOf(hg2Var.c))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return kj5.a(this.c) + (((this.a.hashCode() * 31) + this.b) * 31);
    }
}
