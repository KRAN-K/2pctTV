package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ho {
    public final String a;
    public final boolean b;
    public final int c;
    public final double d;
    public final double e;
    public final String f;

    public ho(String str, boolean z, int i, double d, double d2, String str2) {
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = d;
        this.e = d2;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ho)) {
            return false;
        }
        ho hoVar = (ho) obj;
        return xv1.a(this.a, hoVar.a) && this.b == hoVar.b && this.c == hoVar.c && Double.compare(this.d, hoVar.d) == 0 && Double.compare(this.e, hoVar.e) == 0 && xv1.a(this.f, hoVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        return this.f.hashCode() + t00.b(this.e, t00.b(this.d, cd2.e(this.c, cd2.g((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PremiumStatus(invoiceStatus=");
        sb.append(this.a);
        sb.append(", vip=");
        sb.append(this.b);
        sb.append(", vipPaid=");
        sb.append(this.c);
        sb.append(", creditUsd=");
        sb.append(this.d);
        sb.append(", pendingUsd=");
        sb.append(this.e);
        sb.append(", tier=");
        return sc0.i(sb, this.f, ")");
    }
}
