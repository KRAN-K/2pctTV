package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g14 {
    public final Set a;
    public final Double b;
    public final List c;

    public g14(Set set, Double d, List list) {
        xv1.f(list, "badges");
        this.a = set;
        this.b = d;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g14)) {
            return false;
        }
        g14 g14Var = (g14) obj;
        return xv1.a(this.a, g14Var.a) && xv1.a(this.b, g14Var.b) && xv1.a(this.c, g14Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        return this.c.hashCode() + ((iHashCode + (d == null ? 0 : d.hashCode())) * 31);
    }

    public final String toString() {
        return "Info(languages=" + this.a + ", durationSec=" + this.b + ", badges=" + this.c + ")";
    }

    public /* synthetic */ g14(Double d) {
        this(n21.R, d, j21.R);
    }
}
