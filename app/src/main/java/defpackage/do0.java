package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class do0 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;

    public do0(String str, int i, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof do0)) {
            return false;
        }
        do0 do0Var = (do0) obj;
        return xv1.a(this.a, do0Var.a) && xv1.a(this.b, do0Var.b) && this.c == do0Var.c && this.d == do0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + cd2.g(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Decoder(name=", this.a, ", mime=", this.b, ", hardware=");
        sbT.append(this.c);
        sbT.append(", maxHeight=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
