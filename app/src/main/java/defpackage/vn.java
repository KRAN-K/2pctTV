package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vn {
    public final String a;
    public final String b;
    public final double c;
    public final String d;
    public final String e;
    public final boolean f;
    public final boolean g;

    public vn(String str, String str2, double d, String str3, String str4, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vn)) {
            return false;
        }
        vn vnVar = (vn) obj;
        return this.a.equals(vnVar.a) && this.b.equals(vnVar.b) && Double.compare(this.c, vnVar.c) == 0 && xv1.a(this.d, vnVar.d) && xv1.a(this.e, vnVar.e) && this.f == vnVar.f && this.g == vnVar.g;
    }

    public final int hashCode() {
        int iB = t00.b(this.c, sc0.c(this.a.hashCode() * 31, 31, this.b), 31);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return Boolean.hashCode(this.g) + cd2.g((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Checkout(invoiceId=", this.a, ", checkoutLink=", this.b, ", amountUsd=");
        sbT.append(this.c);
        sbT.append(", onChainAddress=");
        sbT.append(this.d);
        sbT.append(", onChainAmountBtc=");
        sbT.append(this.e);
        sbT.append(", alreadyVip=");
        sbT.append(this.f);
        sbT.append(", paidButOff=");
        sbT.append(this.g);
        sbT.append(")");
        return sbT.toString();
    }
}
