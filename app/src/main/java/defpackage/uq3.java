package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uq3 {
    public final xq3 a;
    public final xq3 b;

    public uq3(xq3 xq3Var, xq3 xq3Var2) {
        this.a = xq3Var;
        this.b = xq3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && uq3.class == obj.getClass()) {
            uq3 uq3Var = (uq3) obj;
            if (this.a.equals(uq3Var.a) && this.b.equals(uq3Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        xq3 xq3Var = this.a;
        sb.append(xq3Var);
        xq3 xq3Var2 = this.b;
        if (xq3Var.equals(xq3Var2)) {
            str = "";
        } else {
            str = ", " + xq3Var2;
        }
        return sc0.i(sb, str, "]");
    }
}
