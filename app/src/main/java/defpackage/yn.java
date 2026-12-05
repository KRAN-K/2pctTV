package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yn {
    public final String a;
    public final long b;
    public final int c;
    public final int d;

    public yn(int i, int i2, long j, String str) {
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yn)) {
            return false;
        }
        yn ynVar = (yn) obj;
        return xv1.a(this.a, ynVar.a) && this.b == ynVar.b && this.c == ynVar.c && this.d == ynVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + cd2.e(this.c, cd2.h(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "Discount(text=" + this.a + ", endsAt=" + this.b + ", vipPct=" + this.c + ", foundersPct=" + this.d + ")";
    }
}
