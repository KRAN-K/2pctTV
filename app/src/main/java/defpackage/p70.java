package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p70 {
    public static final p70 c = new p70(ic0.B0(new ArrayList()), null);
    public final Set a;
    public final k66 b;

    public p70(Set set, k66 k66Var) {
        this.a = set;
        this.b = k66Var;
    }

    public final void a(String str, bf1 bf1Var) {
        xv1.f(str, "hostname");
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p70)) {
            return false;
        }
        p70 p70Var = (p70) obj;
        return xv1.a(p70Var.a, this.a) && xv1.a(p70Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        k66 k66Var = this.b;
        return iHashCode + (k66Var != null ? k66Var.hashCode() : 0);
    }
}
