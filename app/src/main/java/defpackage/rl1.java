package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rl1 {
    public final int a;
    public final int b;
    public final String c;
    public final float d;

    public rl1(int i, int i2, String str, float f) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rl1)) {
            return false;
        }
        rl1 rl1Var = (rl1) obj;
        return this.a == rl1Var.a && this.b == rl1Var.b && xv1.a(this.c, rl1Var.c) && Float.compare(this.d, rl1Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + sc0.c(cd2.e(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbK = sc0.k(this.a, this.b, "Rung(w=", ", h=", ", codecs=");
        sbK.append(this.c);
        sbK.append(", fps=");
        sbK.append(this.d);
        sbK.append(")");
        return sbK.toString();
    }
}
