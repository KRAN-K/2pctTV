package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class eo {
    public final String a;
    public final String b;
    public final int c;

    public eo(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo)) {
            return false;
        }
        eo eoVar = (eo) obj;
        return xv1.a(this.a, eoVar.a) && xv1.a(this.b, eoVar.b) && this.c == eoVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + sc0.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return sc0.h(t00.t("Pairing(code=", this.a, ", poll=", this.b, ", expiresInS="), this.c, ")");
    }
}
