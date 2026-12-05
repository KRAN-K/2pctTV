package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k96 {
    public final Class a;
    public final ik6 b;

    public /* synthetic */ k96(Class cls, ik6 ik6Var) {
        this.a = cls;
        this.b = ik6Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k96)) {
            return false;
        }
        k96 k96Var = (k96) obj;
        return k96Var.a.equals(this.a) && k96Var.b.equals(this.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return sc0.f(this.a.getSimpleName(), ", object identifier: ", String.valueOf(this.b));
    }
}
