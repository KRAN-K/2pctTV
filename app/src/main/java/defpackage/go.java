package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class go {
    public final boolean a;
    public final double b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final double f;
    public final double g;
    public final double h;
    public final List i;
    public final String j;
    public final Map k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final yn p;
    public final Map q;

    public go(boolean z, double d, boolean z2, int i, boolean z3, double d2, double d3, double d4, List list, String str, Map map, boolean z4, boolean z5, boolean z6, boolean z7, yn ynVar, Map map2) {
        xv1.f(list, "tiers");
        xv1.f(map, "dues");
        xv1.f(map2, "duesFull");
        this.a = z;
        this.b = d;
        this.c = z2;
        this.d = i;
        this.e = z3;
        this.f = d2;
        this.g = d3;
        this.h = d4;
        this.i = list;
        this.j = str;
        this.k = map;
        this.l = z4;
        this.m = z5;
        this.n = z6;
        this.o = z7;
        this.p = ynVar;
        this.q = map2;
    }

    public static go a(go goVar, boolean z, int i, double d, double d2, double d3, String str, int i2) {
        boolean z2 = goVar.a;
        double d4 = goVar.b;
        boolean z3 = goVar.e;
        double d5 = (i2 & 128) != 0 ? goVar.h : d3;
        List list = goVar.i;
        Map map = goVar.k;
        boolean z4 = goVar.l;
        boolean z5 = goVar.m;
        boolean z6 = goVar.n;
        boolean z7 = goVar.o;
        yn ynVar = goVar.p;
        Map map2 = goVar.q;
        goVar.getClass();
        xv1.f(list, "tiers");
        xv1.f(str, "tier");
        xv1.f(map, "dues");
        xv1.f(map2, "duesFull");
        return new go(z2, d4, z, i, z3, d, d2, d5, list, str, map, z4, z5, z6, z7, ynVar, map2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof go)) {
            return false;
        }
        go goVar = (go) obj;
        return this.a == goVar.a && Double.compare(this.b, goVar.b) == 0 && this.c == goVar.c && this.d == goVar.d && this.e == goVar.e && Double.compare(this.f, goVar.f) == 0 && Double.compare(this.g, goVar.g) == 0 && Double.compare(this.h, goVar.h) == 0 && xv1.a(this.i, goVar.i) && xv1.a(this.j, goVar.j) && xv1.a(this.k, goVar.k) && this.l == goVar.l && this.m == goVar.m && this.n == goVar.n && this.o == goVar.o && xv1.a(this.p, goVar.p) && xv1.a(this.q, goVar.q);
    }

    public final int hashCode() {
        int iG = cd2.g(cd2.g(cd2.g(cd2.g((this.k.hashCode() + sc0.c(cd2.i(this.i, t00.b(this.h, t00.b(this.g, t00.b(this.f, cd2.g(cd2.e(this.d, cd2.g(t00.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 31, this.e), 31), 31), 31), 31), 31, this.j)) * 31, 31, this.l), 31, this.m), 31, this.n), 31, this.o);
        yn ynVar = this.p;
        return this.q.hashCode() + ((iG + (ynVar == null ? 0 : ynVar.hashCode())) * 31);
    }

    public final String toString() {
        return "PremiumInfo(enabled=" + this.a + ", priceUsd=" + this.b + ", vip=" + this.c + ", vipPaid=" + this.d + ", vipAdmin=" + this.e + ", creditUsd=" + this.f + ", pendingUsd=" + this.g + ", dueUsd=" + this.h + ", tiers=" + this.i + ", tier=" + this.j + ", dues=" + this.k + ", lightning=" + this.l + ", onChain=" + this.m + ", vouchers=" + this.n + ", vouchersSelf=" + this.o + ", discount=" + this.p + ", duesFull=" + this.q + ")";
    }
}
