package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class co {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public co(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co)) {
            return false;
        }
        co coVar = (co) obj;
        return xv1.a(this.a, coVar.a) && xv1.a(this.b, coVar.b) && this.c == coVar.c && xv1.a(this.d, coVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + cd2.e(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("PairStatus(status=", this.a, ", token=", this.b, ", userId=");
        sbT.append(this.c);
        sbT.append(", username=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
