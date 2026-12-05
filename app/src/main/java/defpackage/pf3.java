package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pf3 {
    public static final /* synthetic */ int c = 0;
    public final rf3 a;
    public final rf3 b;

    public pf3(rf3 rf3Var, rf3 rf3Var2) {
        this.a = rf3Var;
        this.b = rf3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pf3.class != obj.getClass()) {
            return false;
        }
        pf3 pf3Var = (pf3) obj;
        if (this.a.equals(pf3Var.a)) {
            return this.b.equals(pf3Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        StringBuilder sbB = a24.b();
        sbB.append(this.a);
        sbB.append('=');
        sbB.append(this.b);
        return a24.i(sbB);
    }
}
