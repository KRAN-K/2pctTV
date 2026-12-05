package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yd1 extends j05 {
    public static final xd1 h = new xd1(0);
    public final boolean e;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public boolean f = false;
    public boolean g = false;

    public yd1(boolean z) {
        this.e = z;
    }

    @Override // defpackage.j05
    public final void b() {
        if (ud1.F(3)) {
            toString();
        }
        this.f = true;
    }

    public final void c(String str) {
        HashMap map = this.c;
        yd1 yd1Var = (yd1) map.get(str);
        if (yd1Var != null) {
            yd1Var.b();
            map.remove(str);
        }
        HashMap map2 = this.d;
        n05 n05Var = (n05) map2.get(str);
        if (n05Var != null) {
            n05Var.a();
            map2.remove(str);
        }
    }

    public final void d(ed1 ed1Var) {
        if (this.g) {
            ud1.F(2);
        } else {
            if (this.b.remove(ed1Var.V) == null || !ud1.F(2)) {
                return;
            }
            ed1Var.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yd1.class == obj.getClass()) {
            yd1 yd1Var = (yd1) obj;
            if (this.b.equals(yd1Var.b) && this.c.equals(yd1Var.c) && this.d.equals(yd1Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
