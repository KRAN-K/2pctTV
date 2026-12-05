package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ym3 {
    public final String a;
    public final String b;
    public final bf1 c;

    public ym3(String str, String str2, bf1 bf1Var) {
        xv1.f(str, "label");
        this.a = str;
        this.b = str2;
        this.c = bf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym3)) {
            return false;
        }
        ym3 ym3Var = (ym3) obj;
        return xv1.a(this.a, ym3Var.a) && xv1.a(this.b, ym3Var.b) && xv1.a(this.c, ym3Var.c);
    }

    public final int hashCode() {
        int iC = sc0.c(this.a.hashCode() * 31, 31, this.b);
        bf1 bf1Var = this.c;
        return iC + (bf1Var == null ? 0 : bf1Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Action(label=", this.a, ", url=", this.b, ", onClick=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
