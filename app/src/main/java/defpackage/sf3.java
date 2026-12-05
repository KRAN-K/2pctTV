package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sf3 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public sf3(long j, long j2, String str) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final sf3 a(sf3 sf3Var, String str) {
        sf3 sf3Var2;
        long j;
        String strF = wb6.f(str, this.c);
        if (sf3Var != null) {
            long j2 = sf3Var.b;
            if (strF.equals(wb6.f(str, sf3Var.c))) {
                long j3 = this.b;
                if (j3 != -1) {
                    j = j2;
                    long j4 = this.a;
                    sf3Var2 = null;
                    if (j4 + j3 == sf3Var.a) {
                        return new sf3(j4, j != -1 ? j3 + j : -1L, strF);
                    }
                } else {
                    sf3Var2 = null;
                    j = j2;
                }
                if (j == -1) {
                    return sf3Var2;
                }
                long j5 = sf3Var.a;
                if (j5 + j == this.a) {
                    return new sf3(j5, j3 != -1 ? j + j3 : -1L, strF);
                }
                return sf3Var2;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sf3.class == obj.getClass()) {
            sf3 sf3Var = (sf3) obj;
            if (this.a == sf3Var.a && this.b == sf3Var.b && this.c.equals(sf3Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        }
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return cd2.t(sb, this.b, ")");
    }
}
