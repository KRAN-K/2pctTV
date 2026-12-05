package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ko0 {
    public final String a;
    public final mc1 b;
    public final mc1 c;
    public final int d;
    public final int e;

    public ko0(String str, mc1 mc1Var, mc1 mc1Var2, int i, int i2) {
        r26.c(i == 0 || i2 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.a = str;
        mc1Var.getClass();
        this.b = mc1Var;
        mc1Var2.getClass();
        this.c = mc1Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ko0.class == obj.getClass()) {
            ko0 ko0Var = (ko0) obj;
            if (this.d == ko0Var.d && this.e == ko0Var.e && this.a.equals(ko0Var.a) && this.b.equals(ko0Var.b) && this.c.equals(ko0Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + sc0.c((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
