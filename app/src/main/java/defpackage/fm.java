package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fm extends hq2 {
    public final gq2 a;
    public final fq2 b;

    public fm(gq2 gq2Var, fq2 fq2Var) {
        this.a = gq2Var;
        this.b = fq2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hq2) {
            hq2 hq2Var = (hq2) obj;
            gq2 gq2Var = this.a;
            if (gq2Var != null ? gq2Var.equals(((fm) hq2Var).a) : ((fm) hq2Var).a == null) {
                fq2 fq2Var = this.b;
                if (fq2Var != null ? fq2Var.equals(((fm) hq2Var).b) : ((fm) hq2Var).b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        gq2 gq2Var = this.a;
        int iHashCode = ((gq2Var == null ? 0 : gq2Var.hashCode()) ^ 1000003) * 1000003;
        fq2 fq2Var = this.b;
        return (fq2Var != null ? fq2Var.hashCode() : 0) ^ iHashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
