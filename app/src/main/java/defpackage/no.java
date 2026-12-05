package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class no {
    public final String a;
    public final double b;
    public final int c;
    public final List d;
    public final int e;
    public final double f;
    public final int g;

    public no(String str, double d, int i, List list, int i2, double d2, int i3) {
        this.a = str;
        this.b = d;
        this.c = i;
        this.d = list;
        this.e = i2;
        this.f = d2;
        this.g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no)) {
            return false;
        }
        no noVar = (no) obj;
        return xv1.a(this.a, noVar.a) && Double.compare(this.b, noVar.b) == 0 && this.c == noVar.c && xv1.a(this.d, noVar.d) && this.e == noVar.e && Double.compare(this.f, noVar.f) == 0 && this.g == noVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + t00.b(this.f, cd2.e(this.e, cd2.i(this.d, cd2.e(this.c, t00.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "Tier(id=" + this.a + ", priceUsd=" + this.b + ", devices=" + this.c + ", benefits=" + this.d + ", profiles=" + this.e + ", listPriceUsd=" + this.f + ", discountPct=" + this.g + ")";
    }
}
