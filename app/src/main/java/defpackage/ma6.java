package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ma6 extends vj5 {
    public final int f;
    public final ka6 g;

    public ma6(int i, ka6 ka6Var) {
        this.f = i;
        this.g = ka6Var;
    }

    public final int d() {
        ka6 ka6Var = ka6.W;
        int i = this.f;
        ka6 ka6Var2 = this.g;
        if (ka6Var2 == ka6Var) {
            return i;
        }
        if (ka6Var2 == ka6.T) {
            return i + 5;
        }
        if (ka6Var2 == ka6.U) {
            return i + 5;
        }
        if (ka6Var2 == ka6.V) {
            return i + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ma6)) {
            return false;
        }
        ma6 ma6Var = (ma6) obj;
        return ma6Var.d() == d() && ma6Var.g == this.g;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f), this.g});
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + this.g.S + ", " + this.f + "-byte tags)";
    }
}
