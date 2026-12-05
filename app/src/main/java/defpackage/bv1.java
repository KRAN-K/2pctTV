package defpackage;

import android.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bv1 {
    public static final bv1 e = new bv1(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public bv1(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static bv1 a(bv1 bv1Var, bv1 bv1Var2) {
        return b(Math.max(bv1Var.a, bv1Var2.a), Math.max(bv1Var.b, bv1Var2.b), Math.max(bv1Var.c, bv1Var2.c), Math.max(bv1Var.d, bv1Var2.d));
    }

    public static bv1 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new bv1(i, i2, i3, i4);
    }

    public static bv1 c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return av1.a(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bv1.class != obj.getClass()) {
            return false;
        }
        bv1 bv1Var = (bv1) obj;
        return this.d == bv1Var.d && this.a == bv1Var.a && this.c == bv1Var.c && this.b == bv1Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
